# Guía de Desarrollo Web Full-Stack (To-Do App)

Esta guía documenta el proceso para construir una aplicación web moderna orientada a la gestión de tareas (To-Do App). Se adopta una arquitectura de microservicios, separando por completo el proyecto Backend del proyecto Frontend en repositorios distintos.

El documento está estructurado de manera progresiva bajo la filosofía **Just-in-Time**. Toda biblioteca o herramienta externa se descargará y configurará **únicamente en el instante específico** en el que se necesite emplear. Adicionalmente, el Backend presentará una evolución incremental (avanzando desde un monolito crudo hacia una arquitectura distribuida) para evidenciar las ventajas del escalamiento de software.

## Índice
1. Control de Versiones y Modelo GitFlow
2. Fase 1: Desarrollo del Backend (Evolución Incremental)
3. Fase 2: Desarrollo Frontend (UI Maestro-Detalle) y Mitigación de CORS
4. Fase 3: Despliegue a Producción (Render)

---

## 1. Control de Versiones y Modelo GitFlow

Para garantizar que el código se registre cronológicamente y facilitar la colaboración, se debe emplear **GitHub** y aplicar un flujo de trabajo central denominado **GitFlow**.

> [!TIP]
> Se recomienda ir a [GitHub](https://github.com/) y registrar su cuenta utilizando el **correo institucional** para ganar accesos a los beneficios de Github Student Pack.

### 1.1 Arquitectura de Ramas (GitFlow)
GitFlow orienta el trabajo aislando de manera metódica los módulos en progreso del código funcional.

```mermaid
gitGraph
    commit id: "Inicial"
    branch develop
    checkout develop
    commit id: "Estructura"
    branch feature/nueva-ruta
    checkout feature/nueva-ruta
    commit id: "Lógica implementada"
    checkout develop
    merge feature/nueva-ruta
    checkout main
    merge develop tag: "Release"
```

- `main`: Es la rama principal. Solo debe contener código totalmente funcional u operativo.
- `develop`: Rama secundaria donde fluirá o convergerá todo el avance validado.
- `feature/*`: Múltiples ramas temporales creadas para aislar un avance específico. Terminada la labor, se unen de retorno a `develop`.

### 1.2 Instalación de la Terminal Local y Git
Para accionar los comandos base, se requiere una consola.
- **En Windows**: Instalar **Windows Terminal** desde la Microsoft Store, o ejecutar en el PowerShell predeterminado: `winget install Microsoft.WindowsTerminal`. Con la terminal habilitada, descargar e instalar **Git** (presionando 'Siguiente' en el wizard estándar) desde [git-scm.com](https://git-scm.com/).
- **En Linux (Ubuntu)**: Utilizar la aplicación nativa *Terminal*. Por lo general, **Git** ya viene instalado por defecto. Puede revisarlo ejecutando el comando `git --version`. De no contar con ello, proceda con su instalación ejecutando:
  ```bash
  sudo apt update
  sudo apt install git
  ```

#### Configuración Local de Git
Antes de empezar a trabajar, debe configurar su identidad local de Git. Para que todo su historial quede asociado correctamente a la cuenta de **GitHub** que creó previamente, introduzca de forma obligatoria el mismo nombre de usuario y el mismo correo electrónico registrados. Ejecute en su terminal:

```bash
git config --global user.name "Su Nombre de Usuario en GitHub"
git config --global user.email "su_correo_de_github@ejemplo.com"
```

---

## 2. Fase 1: Desarrollo del Backend (Evolución Incremental)

### 2.1 Repositorio y Entorno (Volta, Node.js y pnpm)
1. Ir a GitHub, presionar **New Repository**. Nombre: `todo-backend`. Fíjelo público, sin añadir README o archivos adicionales.
2. Abrir la Terminal e instanciar el entorno local:

```bash
mkdir todo-backend
cd todo-backend
git init
git branch -M main
git remote add origin https://github.com/<TU_USUARIO>/todo-backend.git
git checkout -b develop
```

El computador demanda herramientas para ejecutar código de servidor JavaScript. Instalar el gestor estricto **Volta** para descargar **Node.js** y **pnpm**.
- **En Windows**: Descargar el archivo desde [volta.sh](https://docs.volta.sh/).
- **En Linux**: Ejecutar `curl https://get.volta.sh | bash`.

Cerrar y abrir nuevamente la terminal para leer las variables. Posicionados en `todo-backend/`, descargar los núcleos ejecutando:
```bash
volta install node
volta install pnpm

# Inicializar un proyecto npm/pnpm vacío
pnpm init
```

### 2.2 Backend Nivel 1: Servidor Nativo (Sin Arquitectura)
Para comprender qué problemas soluciona un framework, es indispensable construir inicialmente un núcleo monolítico utilizando exclusivamente el módulo puro `http` del ecosistema Node.js.

Crear en la raíz el archivo `server.js`:
```javascript
const http = require('http');

let todos = []; 
let idCounter = 1;

const server = http.createServer((req, res) => {
    // Declaración inyectable CORS y preflights base
    res.setHeader('Access-Control-Allow-Origin', '*');
    res.setHeader('Access-Control-Allow-Methods', 'GET, POST, PUT, DELETE, OPTIONS');
    res.setHeader('Access-Control-Allow-Headers', 'Content-Type');

    if (req.method === 'OPTIONS') { res.writeHead(204); return res.end(); }

    if (req.url === '/api/todos' && req.method === 'GET') {
        res.writeHead(200, { 'Content-Type': 'application/json' });
        res.end(JSON.stringify(todos));
    } 
    else if (req.url === '/api/todos' && req.method === 'POST') {
        let body = '';
        req.on('data', chunk => { body += chunk.toString(); });
        req.on('end', () => {
            const data = JSON.parse(body);
            data.id = idCounter++;
            todos.push(data);
            res.writeHead(201, { 'Content-Type': 'application/json' });
            res.end(JSON.stringify(data));
        });
    }
    else { res.writeHead(404); res.end('Ruta no encontrada'); }
});

server.listen(3000, () => {
    console.log('Instancia monolítica activa en http://localhost:3000');
});
```

### 2.3 Postman: Validación de Endpoints
Arrancar el servidor mediante comando local `node server.js`. Ya que no se ha programado el visual web (Frontend), se validará con un emulador ciego: Installer temporalmente [Postman](https://www.postman.com/downloads/).

1. Abrir Postman y seleccionar un método **`POST`** dirigido a `http://localhost:3000/api/todos`.
2. En la pestaña `Body` y formato `raw`/`JSON`, remitir: `{"title": "Validar código nativo monolítico"}`. Seleccionar `Send`.
3. Cambiar a método **`GET`** sobre la misma ruta; Postman retornará los registros guardados en la memoria volátil Arrays.

### 2.4 Backend Nivel 2: Refactorización a Framework (Fastify)
> [!NOTE]
> **Incremento 1:** El código previo padece de "Spaghetti Code". Al anidar rutas y lógicas dentro de un único condicional global que empaqueta datos analizando *Buffers*, su escalamiento resultará complejo. Migraremos a un Web Framework para resolver eficientemente el enrutamiento.

Bajar la ejecución actual (`Ctrl + C`). Instalar en terminal el enrutador **Fastify**:
```bash
pnpm add fastify
```

Sobrescribir enteramente `server.js` empleando Fastify (y abstenerse todavía de implementar CORS para ilustrar integraciones posteriores):
```javascript
const Fastify = require('fastify');
const fastify = Fastify({ logger: true });

let todos = [];
let idCounter = 1;

fastify.get('/api/todos', async (request, reply) => todos);

// El framework soluciona automáticamente transacciones de JSON en lugar de operar sobre data chunk o Buffers
fastify.post('/api/todos', async (request, reply) => {
    const data = request.body; 
    data.id = idCounter++;
    todos.push(data);
    reply.code(201).send(data);
});

const start = async () => {
    try { await fastify.listen({ port: 3000, host: '0.0.0.0' }); } 
    catch (err) { fastify.log.error(err); process.exit(1); }
};
start();
```

### 2.5 Backend Nivel 3: Persistencia Cloud y Arquitectura Service-Repository
> [!NOTE]
> **Incremento 2:** Fastify resolvió las rutas, pero fallan dos rubros: los apuntes se evaporan cuando se apaga la consola (memoria local) y la lógica de base de datos sigue combinada con la definición de la red. Transitaremos a N-Capas (Service-Repository) con MongoDB.

1. Registrar perfil en [MongoDB Atlas](https://www.mongodb.com/cloud/atlas/register) disponiendo originando instancia "M0 Cluster".
2. Dictaminar usuario (sin símbolos especiales) desde *Database Access*.
3. Habilitar la directiva IP global en *Network Access* introduciendo `0.0.0.0/0`.
4. Mediante apartado *Database* / *Connect* / *Drivers* Node, recoja la referencia *URI* resultante de enlaces.

Dirigiéndose a base terminal (`todo-backend/`), descargar **mongoose** (conexión base DB) y **dotenv** (cifrador entorno variable):
```bash
pnpm add mongoose dotenv
```

Proteger y designar referenciados ocultando URI construyendo el fichero ciego `.env` en directorio primario:
```env
# Reemplazar usuario y contraseña. Eliminar caracteres < > paramétricos.
MONGO_URI=mongodb+srv://<usuario>:<contraseña>@cluster0.abcde.mongodb.net/todoapp?retryWrites=true&w=majority
```

Desplegar las carpetas distribuyendo la complejidad arquitectónica:
```bash
mkdir src src/models src/repositories src/services src/controllers src/routes
```

**`src/models/todo.model.js`** *(Schema Mongoose)*
```javascript
const mongoose = require('mongoose');
const TodoSchema = new mongoose.Schema({
    title: { type: String, required: true },
    description: { type: String, default: '' },
    completed: { type: Boolean, default: false },
    time: { type: String, default: '' }
}, { timestamps: true });
module.exports = mongoose.model('Todo', TodoSchema);
```

**`src/repositories/todo.repository.js`** *(Interacción Base de Datos Ciega)*
```javascript
const Todo = require('../models/todo.model');
class TodoRepository {
    async findAll() { return await Todo.find(); }
    async findById(id) { return await Todo.findById(id); }
    async create(data) { return await Todo.create(data); }
    async update(id, data) { return await Todo.findByIdAndUpdate(id, data, { new: true }); }
    async delete(id) { return await Todo.findByIdAndDelete(id); }
}
module.exports = new TodoRepository();
```

**`src/services/todo.service.js`** *(Validaciones y Lógicas Estructurales)*
```javascript
const todoRepository = require('../repositories/todo.repository');
class TodoService {
    async getAllTodos() { return await todoRepository.findAll(); }
    async getTodoById(id) { return await todoRepository.findById(id); }
    async createTodo(data) { 
        if(!data.title) throw new Error("Parámetro Title requerido inexcusablemente");
        return await todoRepository.create(data); 
    }
    async updateTodo(id, data) { return await todoRepository.update(id, data); }
    async deleteTodo(id) { return await todoRepository.delete(id); }
}
module.exports = new TodoService();
```

**`src/controllers/todo.controller.js`** *(Recibe peticiones Fastify y emite devoluciones originarias al HTTP)*
```javascript
const todoService = require('../services/todo.service');
class TodoController {
    async getAll(req, reply) { reply.send(await todoService.getAllTodos()); }
    async getById(req, reply) { reply.send(await todoService.getTodoById(req.params.id)); }
    async create(req, reply) { reply.code(201).send(await todoService.createTodo(req.body)); }
    async update(req, reply) { reply.send(await todoService.updateTodo(req.params.id, req.body)); }
    async delete(req, reply) { reply.send(await todoService.deleteTodo(req.params.id)); }
}
module.exports = new TodoController();
```

**`src/routes/todo.routes.js`** *(Mapeos referenciando la API general a los recursos paramétricos)*
```javascript
const todoController = require('../controllers/todo.controller');
module.exports = async function (fastify, opts) {
    fastify.get('/', todoController.getAll);
    fastify.get('/:id', todoController.getById);
    fastify.post('/', todoController.create);
    fastify.put('/:id', todoController.update);
    fastify.delete('/:id', todoController.delete);
}
```

Refactorizar y asimilar bases limpias en inicializador estricto **`server.js`** (seguimos omitiendo intencionalmente el origen CORS de red explícito):
```javascript
require('dotenv').config();
const Fastify = require('fastify');
const mongoose = require('mongoose');

const fastify = Fastify({ logger: true });

mongoose.connect(process.env.MONGO_URI)
  .then(() => console.log('Cluster Operativo: MongoDB Database Atlas Interconectada.'))
  .catch(err => console.error('Origen falla DB:', err));

fastify.register(require('./src/routes/todo.routes'), { prefix: '/api/todos' });

const start = async () => {
    try { await fastify.listen({ port: process.env.PORT || 3000, host: '0.0.0.0' }); } 
    catch (err) { fastify.log.error(err); process.exit(1); }
};
start();
```

Sancionar los códigos integrales omitiendo las cargas densas mediante exclusor `.gitignore`:
```text
node_modules/
.env
```

Mergeando base formal general remitiéndolo operativamente a las métricas del repositorio backend de GitHub:
```bash
git add .
git commit -m "feat: backend escalable evolucionado base de modelo N-Capas relacional"
git push origin develop
git checkout main
git merge develop
git push origin main
```

---

## 3. Fase 2: Desarrollo Frontend (UI Maestro-Detalle) y Mitigación de CORS

Operaremos originando y encapsulando las mallas resolutivas en un depósito absolutamente desligado. 

### 3.1 Repositorio Separado del Frontend Web
1. Generar limitando desde la interfaz original su originando base de red en GitHub formato nuevo repositorios bajo dominio referencial: `todo-frontend`.
2. Posicionar terminal bloque base exterior de `todo-backend`. Construyendo originariamente de carpetas base formativo aislando de versión a comandos:

```bash
mkdir todo-frontend
cd todo-frontend
git init
git branch -M main
git remote add origin https://github.com/<TU_USUARIO>/todo-frontend.git
git checkout -b develop
```

### 3.2 UI Maestro-Detalle Vanilla Base
Tendrá interfaz asimétrica, mostrando a lado base Listado rápido central a Detallados base originario operándolos asíncronamente con directivos `fetch`.

Esbozar **`todo-frontend/index.html`**:
```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>To-Do Panel Maestro</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="app-layout">
        <aside class="sidebar">
            <div class="sidebar-header">
                <h2>Directorio Integrados</h2>
                <button onclick="createNewItem()" class="btn-primary">+</button>
            </div>
            <ul id="taskList"></ul>
        </aside>
        <main class="main-panel">
            <div id="detailView" class="hidden">
                <input type="hidden" id="taskId">
                <input type="text" id="taskTitle" placeholder="Titular base limitando tarea..." class="title-input">
                <textarea id="taskDesc" placeholder="Especificaciones extra directrices..."></textarea>
                <div class="meta-inputs">
                    <label>Hora pautada: <input type="time" id="taskTime"></label>
                    <label>Estatus local: <input type="checkbox" id="taskCompleted"> Cerrado</label>
                </div>
                <div class="actions">
                    <button onclick="saveTask()" class="btn-success">Guardar Ajustes Data</button>
                    <button onclick="deleteCurrentTask()" class="btn-danger">Destituir</button>
                </div>
            </div>
            <div id="emptyView">
                <p>Presione indicador izquierdo o accione de componente resolutivos cruzando para nuevas asimiladoras operantes formativas tareas originarias.</p>
            </div>
        </main>
    </div>
    <script src="app.js"></script>
</body>
</html>
```

Ensamblar grilla formativos en **`todo-frontend/style.css`**:
```css
* { box-sizing: border-box; margin: 0; padding: 0; }
body { font-family: sans-serif; background-color: #1e1e2e; color: #cdd6f4; height: 100vh; display: flex; }
.app-layout { display: flex; width: 100%; height: 100%; }
.sidebar { width: 300px; background: #181825; border-right: 1px solid #313244; display: flex; flex-direction: column; }
.sidebar-header { padding: 20px; display: flex; justify-content: space-between; border-bottom: 1px solid #313244; }
#taskList { list-style: none; overflow-y: auto; flex: 1; }
#taskList li { padding: 15px; cursor: pointer; border-bottom: 1px solid #313244; display: flex; gap: 10px; }
#taskList li:hover { background: #313244; }
#taskList li.completed span { text-decoration: line-through; color: #6c7086; }
.main-panel { flex: 1; background: #1e1e2e; padding: 40px; display: flex; }
.hidden { display: none !important; }
#emptyView { display: flex; width: 100%; justify-content: center; align-items: center; }
#detailView { display: flex; flex-direction: column; gap: 20px; width: 100%; max-width: 800px; }
.title-input { font-size: 24px; background: transparent; color: white; border: none; border-bottom: 2px solid #585b70; padding: 5px; }
textarea { height: 150px; background: #181825; color: #fff; padding: 15px; resize: none; }
button { padding: 8px 15px; border: none; border-radius: 5px; cursor: pointer; }
.btn-primary { background: #89b4fa; } .btn-success { background: #a6e3a1; } .btn-danger { background: #f38ba8; }
```

Acoplar lógicas de asincronía puramente frontal directrices conectivas a puertos remotos locales en **`todo-frontend/app.js`**:
```javascript
const API_URL = 'http://localhost:3000/api/todos';

let currentTodos = [];
let focusId = null;

async function loadTasks() {
    try {
        const res = await fetch(API_URL);
        currentTodos = await res.json();
        renderSidebar();
    } catch (err) { console.error("Interrupción: Backend local en red se encuentra inaccesible, cruzado o limitativo apagado base general."); }
}

function renderSidebar() {
    const list = document.getElementById('taskList');
    list.innerHTML = '';
    currentTodos.forEach(task => {
        const li = document.createElement('li');
        const id = task._id || task.id;
        if (task.completed) li.classList.add('completed');
        li.innerHTML = `<input type="checkbox" ${task.completed ? 'checked' : ''} onchange="toggleStatus('${id}', this.checked)">
                        <span>${task.title || 'S/A'}</span>`;
        li.addEventListener('click', (e) => { if(e.target.tagName !== 'INPUT') loadDetail(id); });
        list.appendChild(li);
    });
}

function loadDetail(id) {
    const task = currentTodos.find(t => (t._id || t.id) == id);
    if (!task) return;
    focusId = id;
    document.getElementById('taskId').value = id;
    document.getElementById('taskTitle').value = task.title;
    document.getElementById('taskDesc').value = task.description || '';
    document.getElementById('taskTime').value = task.time || '';
    document.getElementById('taskCompleted').checked = task.completed;
    document.getElementById('emptyView').classList.add('hidden');
    document.getElementById('detailView').classList.remove('hidden');
}

function createNewItem() {
    focusId = null;
    document.getElementById('taskId').value = '';
    document.getElementById('taskTitle').value = '';
    document.getElementById('taskDesc').value = '';
    document.getElementById('taskTime').value = '';
    document.getElementById('taskCompleted').checked = false;
    document.getElementById('emptyView').classList.add('hidden');
    document.getElementById('detailView').classList.remove('hidden');
}

async function saveTask() {
    const payload = {
        title: document.getElementById('taskTitle').value,
        description: document.getElementById('taskDesc').value,
        time: document.getElementById('taskTime').value,
        completed: document.getElementById('taskCompleted').checked
    };
    const method = focusId ? 'PUT' : 'POST';
    const endpoint = focusId ? `${API_URL}/${focusId}` : API_URL;
    await fetch(endpoint, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) });
    await loadTasks();
}

async function toggleStatus(id, state) {
    const task = currentTodos.find(t => (t._id || t.id) == id);
    await fetch(`${API_URL}/${id}`, { method: 'PUT', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ ...task, completed: state }) });
    if (focusId == id) document.getElementById('taskCompleted').checked = state;
    loadTasks();
}

async function deleteCurrentTask() {
    if (!focusId) return;
    await fetch(`${API_URL}/${focusId}`, { method: 'DELETE' });
    document.getElementById('emptyView').classList.remove('hidden');
    document.getElementById('detailView').classList.add('hidden');
    focusId = null;
    loadTasks();
}
loadTasks();
```

### 3.3 Problema de Pruebas Cruzadas Locales (Diagnóstico e Intervención CORS)
Para renderizar y experimentar el frontend local originario generará limitando temporal en terminal cruzando la aplicación estática nativa:
```bash
pnpm dlx serve
```
El usuario operará referenciando su explorador Chrome de base originando sobre las direcciones locales indicadas en la consola formativa (ej. `http://localhost:5000`).
> [!WARNING]
> Resultante Falla Crítica de **CORS**: Notará una página web visual abierta con una interfaz completa operante, más nunca extrae tareas procedentes operando sobre MongoDB Atlas. Replicando accesos en menú base opciones teclado (`F12`) acudiendo sobre la **Console** verificará que las solicitudes están vetadas (Protocolo de base Cross-Origin Resource Sharing). El local frontend desde puerto originante operando a variables originarias cruzadas del backend estricto sin permiso le bloqueó.

**Solución aplicable al Backend**:
Debe revertir a terminal directrices retornando transitorio orientando al proyecto de base asimilada origen en `todo-backend`. Detener local transitorio con `Ctrl + C`. A consecuencia de base fallida local, incorpore dependencias directrices formal base: `@fastify/cors`:
```bash
pnpm add @fastify/cors
```

Acuda abriéndole opciones asimiladoras en archivo central `todo-backend/server.js`:

```javascript
require('dotenv').config();
const Fastify = require('fastify');
const mongoose = require('mongoose');

// Anexo Originario: Agregado cors de Fastify originario resolutivo
const cors = require('@fastify/cors');
const fastify = Fastify({ logger: true });

// Dictaminar permeabilidad cruzando fronteras paramétricas a resolutorios originario web integrando accesos (CORS originando a all `*` global base)
fastify.register(cors, { origin: '*' });

mongoose.connect(process.env.MONGO_URI)
//  ...resto intactas implementaciones a base asimilada.
```

Reinicialice el logístico local asimilando el `node server.js` al Backend general. Al regresar actualizando paramétrico limitativo navegadores, resultará **extirpado de forma efectiva los coros operando visualizando listados plenos maestro y editando orígenes reales** procedentes al sistema cruzado.

Terminado limitante de reparaciones someta y mande variables enviándolas originariamente resueltas sobre orígenes:
```bash
git add .
git commit -m "fix: originación y configurada de permisos CORS habilitando acceso frontend local frontal directo resolvido"
git push origin develop
git checkout main
git merge develop
git push origin main
```

Cierre procediendo a documentar base de flujos terminados en la limitante front end separada devolviendo y cerrando consola en orientaciones Git a `todo-frontend`:
```bash
cd ../todo-frontend
git add .
git commit -m "feat: interfaz maestro detalle asimilada operante resolviendo operaciones transversales"
git push origin develop
git checkout main
git merge develop
git push origin main
```

---

## 4. Fase 3: Despliegue a Producción (Render)

Habiendo validado interactuando de forma frontal y posterior por cruzados formales al nivel de Main paramétrico final, proceder publicar a nubes de Render.

### 4.1 Despliegue del Web Service (Servidor Backend Base)
1. Efectúese por la terminal base autentificación corporativa empleando formativos GitHub integrando al alojador logístico: [Render.com](https://render.com).
2. Seleccionar opción de constructores formativo tipo **Web Service**.
3. Seleccionando de directrices integradoras su repositorio externo GitHub base `todo-backend`.
4. Defina estrictamente orientando el parámetro limitante a `Build Command` bajo texto formativo exactos a: `pnpm install`
5. Estableciendo como orden generativa o encendido de servicio base (`Start Command` originario formativo): `node server.js`
6. Originando en cuadro de configuraciones o bloque `Environment Variables` inyectando originario resolutivo al string que reemplaza archivo excluyendo dot enviroment aportando origen campo nombrándole `MONGO_URI` aportándole el texto general completo al Mongo Atlas de su enlace URI formato base Nube operante.
7. Pulsar base al activador de terminal web publicador originaria forma **Create**. Adquiera de espera origen entregable la formalización DNS referida a nivel URL (ej: `https://todo-backend-abc.onrender.com`).

### 4.2 Static Site Deployment (Cliente Frontend Público General)
1. Efectúese parametrizaciones reajustando un código originario dentro a ficheros del frontend eliminándole limitativas base cerradas locales reemplazándolo al recién arrojado URL. En la referida `todo-frontend/app.js`:
```javascript
// La resolución paramétrica u originaria base se inhiben y extraen: const API_URL = 'http://localhost:3000/api/todos';
const API_URL = 'https://todo-backend-abc.onrender.com/api/todos'; // Cloud pública final originando resoluciones web paramétricas universales
```
2. Realice un confirmante commit rápido y originando mandando variables (`git add .`, referenciado de `git commit -m "chore: apunte URL produccion"`, y remitir `git push origin main`)
3. Regresar sobre la Dashboard cruzando y construyendo desplegadas general base publicadoras de opciones en formativo originarios de: **Static Site**.
4. Interconectar al orientados formato referiendo en general a lista repositorio única excluyente `todo-frontend`.
5. Estructurar formativamente la originaria asimilada por `Publish Directory` excluyéndolo configurándola referiendo con origen exclusión originado en un punto: ".". (Le exige sólo leer variables formativas en el html base asimilado).
6. Origine su cierre a formato constructor presionando botón referencial general completando a nubes asimilando sus flujos de Full Stack determinista. Tarea cumplimentada.
