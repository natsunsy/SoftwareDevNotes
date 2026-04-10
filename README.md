# Guía de Desarrollo Web Full-Stack (To-Do App)

Esta guía documenta el proceso para construir una aplicación web moderna orientada a la gestión de tareas (To-Do App). Se adopta una arquitectura de microservicios, separando por completo el proyecto Backend del proyecto Frontend en repositorios distintos.

El documento está estructurado de manera progresiva bajo la filosofía **Just-in-Time**. Toda biblioteca o herramienta externa se descargará y configurará **únicamente en el instante específico** en el que se necesite emplear. Adicionalmente, el Backend presentará una evolución incremental (avanzando desde un monolito crudo hacia una arquitectura distribuida) para evidenciar las ventajas del escalamiento de software.

## Índice
1. Control de Versiones y Modelo GitFlow
2. Fase 1: Desarrollo del Backend (Evolución Incremental)
3. Fase 2: Despliegue del Backend
4. Fase 3: Desarrollo del Frontend y Mitigación de CORS
5. Fase 4: Despliegue del Frontend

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
git remote add origin https://github.com/<TU_USUARIO>/todo-backend.git
```

3. Cree un archivo README.md.
4. Proteja su perfil asegurando no subir los secretos de variables utilizando su propio `.gitignore`:

```text
node_modules/
.env
```
5. Agregue los cambios y cree una nueva rama para features en desarrollo.

```bash
git add .
git commit -m "docs: Agregar README"
git checkout -b develop
```

El computador demanda herramientas para ejecutar código de servidor JavaScript. Instalar el gestor estricto **Volta** para descargar **Node.js** y **pnpm**.
- **En Windows**: Descargar el archivo desde [volta.sh](https://docs.volta.sh/).
- **En Linux**: Ejecutar `curl https://get.volta.sh | bash`.

Cerrar y abrir nuevamente la terminal para leer las variables. Posicionados en `todo-backend/`, inicializar el proyecto y descargar los núcleos:
```bash
volta install node
volta install pnpm

# Inicializar un proyecto npm/pnpm vacío
pnpm init

# Siguiendo GitFlow, creamos una rama para nuestra primera característica (el API CRUD)
git checkout -b feature/api-crud
```

### 2.2 Backend Nivel 1: Servidor Nativo (Sin Framework ni Base de Datos)
Para comprender la dificultad de construir APIs desde cero, crearemos un CRUD completo (Listar, Obtener, Crear, Actualizar y Eliminar) utilizando exclusivamente el módulo `http` nativo de Node.js, almacenando los datos de forma local en la memoria y sin configurar acceso CORS temporalmente.

Crear en la raíz el archivo `server.js`:
```javascript
const http = require('http');

let todos = []; 
let idCounter = 1;

const server = http.createServer((req, res) => {
    // Solo permitiremos respuestas en formato JSON.
    // Omitimos intencionalmente las cabeceras CORS para experimentar el problema más adelante.
    res.setHeader('Content-Type', 'application/json');

    // GET /api/todos (Listar todas las tareas)
    if (req.url === '/api/todos' && req.method === 'GET') {
        res.writeHead(200);
        res.end(JSON.stringify(todos));
    } 
    // POST /api/todos (Crear una nueva tarea)
    else if (req.url === '/api/todos' && req.method === 'POST') {
        let body = '';
        req.on('data', chunk => { body += chunk.toString(); });
        req.on('end', () => {
            const data = JSON.parse(body);
            const newTodo = {
                id: idCounter++,
                title: data.title,
                description: data.description || '',
                date: data.date || '',
                completed: false
            };
            todos.push(newTodo);
            res.writeHead(201);
            res.end(JSON.stringify(newTodo));
        });
    }
    // PUT /api/todos/:id (Actualizar tarea existente usando expresión regular para capturar el ID)
    else if (req.url.match(/\/api\/todos\/([0-9]+)/) && req.method === 'PUT') {
        const id = parseInt(req.url.split('/')[3]);
        let body = '';
        req.on('data', chunk => { body += chunk.toString(); });
        req.on('end', () => {
            const index = todos.findIndex(t => t.id === id);
            if (index !== -1) {
                const data = JSON.parse(body);
                // Actualizamos la tarea combinando la información antigua con la nueva
                todos[index] = { ...todos[index], ...data, id: id };
                res.writeHead(200);
                res.end(JSON.stringify(todos[index]));
            } else {
                res.writeHead(404);
                res.end(JSON.stringify({ error: 'Tarea no encontrada' }));
            }
        });
    }
    // DELETE /api/todos/:id (Eliminar tarea)
    else if (req.url.match(/\/api\/todos\/([0-9]+)/) && req.method === 'DELETE') {
        const id = parseInt(req.url.split('/')[3]);
        const index = todos.findIndex(t => t.id === id);
        if (index !== -1) {
            todos.splice(index, 1);
            res.writeHead(204);
            res.end();
        } else {
            res.writeHead(404);
            res.end(JSON.stringify({ error: 'Tarea no encontrada' }));
        }
    }
    // Ruta no encontrada
    else { 
        res.writeHead(404); 
        res.end(JSON.stringify({ error: 'Ruta no encontrada' })); 
    }
});

server.listen(3000, () => {
    console.log('Servidor nativo ejecutándose en http://localhost:3000');
});
```

### 2.3 Postman y cURL: Validación del Servidor Nativo
Abra la terminal e inicie servidor mediante el comando `node server.js`. Ya que no tenemos frontend, probaremos los endpoints manualmente. Puede descargar [Postman](https://www.postman.com/downloads/) o usar su terminal con `curl` (es recomendable usar comandos cURL, ya que al copiarlos puede importarlos automáticamente en Postman pegándolos en la opción `Import > Raw text`).

1. **Crear una tarea (POST)**:
   ```bash
   curl -X POST http://localhost:3000/api/todos \
   -H "Content-Type: application/json" \
   -d '{"title": "Mi primera tarea", "description": "Completar la guía", "date": "2024-12-31"}'
   ```
2. **Listar tareas (GET)**:
   ```bash
   curl -X GET http://localhost:3000/api/todos
   ```
3. **Actualizar tarea (PUT)** (Asumiendo que recibe el ID autogenerado "1"):
   ```bash
   curl -X PUT http://localhost:3000/api/todos/1 \
   -H "Content-Type: application/json" \
   -d '{"completed": true}'
   ```
4. **Eliminar tarea (DELETE)**:
   ```bash
   curl -X DELETE http://localhost:3000/api/todos/1
   ```

Tras completar sus pruebas cURL/Postman, asegure este primer incremento constructivo en Git:
```bash
git add .
git commit -m "feat: crud inicial en servidor http nativo usando memoria local"
```

### 2.4 Backend Nivel 2: Refactorización a Framework (Fastify)
> [!NOTE]
> **El problema del Nivel 1:** El código nativo nos obliga a hacer validaciones manuales de rutas complejas mediante expresiones regulares (`match`) y procesar la información JSON en partes que van siendo concatenadas a la memoria. Para simplificar radicalmente el CRUD y mejorar la legibilidad, utilizaremos un entorno web más amigable como **Fastify**.

Detenga el servidor (`Ctrl + C`) en la terminal e instale el framework:
```bash
pnpm add fastify
```

Sobreescriba completamente su `server.js`. Note lo fácil que se vuelven las operaciones del CRUD:
```javascript
const Fastify = require('fastify');
const fastify = Fastify({ logger: true });

let todos = [];
let idCounter = 1;

// GET: Listar
fastify.get('/api/todos', async (request, reply) => todos);

// POST: Crear
fastify.post('/api/todos', async (request, reply) => {
    const { title, description, date } = request.body;
    const newTodo = {
        id: idCounter++,
        title,
        description: description || '',
        date: date || '',
        completed: false
    };
    todos.push(newTodo);
    reply.code(201).send(newTodo);
});

// PUT: Actualizar
fastify.put('/api/todos/:id', async (request, reply) => {
    const id = parseInt(request.params.id);
    const index = todos.findIndex(t => t.id === id);
    if (index === -1) {
        return reply.code(404).send({ error: 'Tarea no encontrada' });
    }
    todos[index] = { ...todos[index], ...request.body, id };
    return todos[index];
});

// DELETE: Eliminar
fastify.delete('/api/todos/:id', async (request, reply) => {
    const id = parseInt(request.params.id);
    const index = todos.findIndex(t => t.id === id);
    if (index === -1) {
        return reply.code(404).send({ error: 'Tarea no encontrada' });
    }
    todos.splice(index, 1);
    reply.code(204).send();
});

const start = async () => {
    try { await fastify.listen({ port: 3000, host: '0.0.0.0' }); } 
    catch (err) { fastify.log.error(err); process.exit(1); }
};
start();
```

Guarde la validación de este nivel intermedio refactorizado en su bitácora de Git:
```bash
git add .
git commit -m "refactor: migración completa de http nativo hacia Fastify"
```

### 2.5 Backend Nivel 3: Patrón Service-Repository y MongoDB
> [!NOTE]
> **El problema del Nivel 2:** Fastify organizó nuestras rutas, pero la lógica de las tareas sigue amontonada en el enrutamiento. Y mucho más grave: al reiniciar el servidor, se pierden todas las tareas porque viven temporalmente en la RAM. Implementaremos una base de datos real (MongoDB) y organizaremos el código en el patrón limpio (Service-Repository).

1. Registre una cuenta en [MongoDB Atlas](https://www.mongodb.com/cloud/atlas/register) y cree un cluster gratuito.
2. Cree un usuario y password dentro del portal desde *Security > Security Quickstart*.
3. Permita conexiones públicas introduciendo `0.0.0.0/0` *localhost*.
4. En la sección *Connect* -> *Drivers* de Node.js, copie su código y conexión completa (URI).

En la terminal del backend, instale `mongoose` (para interactuar con MongoDB) y `dotenv` (para cifrar la ruta de la contraseña):
```bash
pnpm add mongoose dotenv
```

Cree y oculte el archivo nuevo `.env` en la raíz para guardar sus enlaces:
```env
# Reemplace el usuario y contraseña por los suyos
MONGO_URI=mongodb+srv://<usuario>:<contraseña>@cluster0.abcde.mongodb.net/todoapp?retryWrites=true&w=majority
```

Establezca los contenedores para organizar nuestro patrón en capas:
```bash
mkdir src src/models src/repositories src/services src/controllers src/routes
```

**`src/models/todo.model.js`** *(Estructura de la base de datos)*
```javascript
const mongoose = require('mongoose');

const TodoSchema = new mongoose.Schema({
    title: { type: String, required: true },
    description: { type: String, default: '' },
    date: { type: String, default: '' },
    completed: { type: Boolean, default: false }
}, { timestamps: true });

module.exports = mongoose.model('Todo', TodoSchema);
```

**`src/repositories/todo.repository.js`** *(Consultas directas a la base de datos)*
```javascript
const Todo = require('../models/todo.model');

class TodoRepository {
    async findAll() { return await Todo.find(); }
    async create(data) { return await Todo.create(data); }
    async update(id, data) { return await Todo.findByIdAndUpdate(id, data, { new: true }); }
    async delete(id) { return await Todo.findByIdAndDelete(id); }
}
module.exports = new TodoRepository();
```

**`src/services/todo.service.js`** *(Lógica de control)*
```javascript
const todoRepository = require('../repositories/todo.repository');

class TodoService {
    async getAllTodos() { return await todoRepository.findAll(); }
    async createTodo(data) { 
        if(!data.title) throw new Error("El título de la tarea es obligatorio");
        return await todoRepository.create(data); 
    }
    async updateTodo(id, data) { return await todoRepository.update(id, data); }
    async deleteTodo(id) { return await todoRepository.delete(id); }
}
module.exports = new TodoService();
```

**`src/controllers/todo.controller.js`** *(Conexión y respuestas del internet)*
```javascript
const todoService = require('../services/todo.service');

class TodoController {
    async getAll(req, reply) { reply.send(await todoService.getAllTodos()); }
    async create(req, reply) { reply.code(201).send(await todoService.createTodo(req.body)); }
    async update(req, reply) { reply.send(await todoService.updateTodo(req.params.id, req.body)); }
    async delete(req, reply) {
        await todoService.deleteTodo(req.params.id);
        reply.code(204).send();
    }
}
module.exports = new TodoController();
```

**`src/routes/todo.routes.js`** *(Rutas web finales mapeadas al patrón)*
```javascript
const todoController = require('../controllers/todo.controller');

module.exports = async function (fastify, opts) {
    fastify.get('/', todoController.getAll);
    fastify.post('/', todoController.create);
    fastify.put('/:id', todoController.update);
    fastify.delete('/:id', todoController.delete);
}
```

Refactorice su **`server.js`** final para integrar todas las capas con MongoDB:
```javascript
require('dotenv').config();
const Fastify = require('fastify');
const mongoose = require('mongoose');

const fastify = Fastify({ logger: true });

// Conexión a Base de Datos de MongoDB
mongoose.connect(process.env.MONGO_URI)
  .then(() => console.log('Conexión exitosa a MongoDB Atlas'))
  .catch(err => console.error('Error al conectar a BD:', err));

// Registramos el archivo de rutas externalizado
fastify.register(require('./src/routes/todo.routes'), { prefix: '/api/todos' });

const start = async () => {
    try { await fastify.listen({ port: process.env.PORT || 3000, host: '0.0.0.0' }); } 
    catch (err) { fastify.log.error(err); process.exit(1); }
};
start();
```

Proteja su perfil asegurando no subir los secretos de variables utilizando su propio `.gitignore`:
```text
node_modules/
.env
```

Siguiendo nuestro modelo **GitFlow**, agregaremos los cambios a nuestra rama de funcionalidad, luego la integraremos a *develop* y generaremos nuestro primer pase a la rama *main* (simulando un release) para la producción de este primer subsistema:

```bash
# 1. Guardar cambios en la rama de funcionalidad actual
git add .
git commit -m "feat: arquitectura service-repository y mongodb"

# 2. Integrar la feature a la rama base (develop)
git checkout develop
git merge feature/api-crud

# 3. Empujar develop a internet (opcional pero recomendado)
git push origin develop

# 4. Generar el lanzamiento a main para su paso a Producción (Render)
git checkout main
git merge develop
git push origin main
```

---

## 3. Fase 2: Despliegue del Backend (Render)

Habilitaremos el acceso público a la API para que pueda ser consumida desde cualquier red externa, no solo de forma local.

1. Ingrese a [Render.com](https://render.com) e inicie sesión usando GitHub.
2. Cree un nuevo recurso llamado **Web Service**.
3. Seleccione la lista que expone su repositorio de código `todo-backend`.
4. Llene y cambie el valor en el bloque de `Build Command` asegurándolo hacia: `pnpm install`
5. Llene y cambie el `Start Command` hacia la ejecución de su servidor: `node server.js`
6. Baje en la configuración y busque el aparatado avanzado de variables nombradas **Environment Variables**. Agregue de forma correcta su variable `MONGO_URI` y pegue la misma ruta estricta que utiliza en su fichero dot local.
7. Aplique el botón de generar red **Create Web Service**. Espere los progresos en pantalla y recoja al culminar la página segura general donde su backend responderá (ej: `https://todo-backend-abc.onrender.com`).

---

## 4. Fase 3: Desarrollo del Frontend y Mitigación de CORS

### 4.1 Repositorio Separado del Frontend
1. Entrando nuevamente localizados en su navegador normal entre a GitHub, presione **New Repository** llamándolo `todo-frontend`.
2. Diríjase de forma local al directorio padre y cree y prepare la terminal correspondiente.

```bash
mkdir todo-frontend
cd todo-frontend
git init
git branch -M main
git remote add origin https://github.com/<TU_USUARIO>/todo-frontend.git
git checkout -b develop
git checkout -b feature/interfaz-maestro-detalle
```

### 4.2 Interfaz Maestro-Detalle y Lógica de Interacción
Crearemos un diseño con dos paneles; el menú lateral (Maestro) servirá como lista base y el contenedor principal grande derecho (Detalle) nos visualizará y cambiará información si clickeamos la tarea correspondiente.

**`index.html`**:
```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>To-Do App Frontend</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: sans-serif; display: flex; height: 100vh; background: #fafafa;}
        .sidebar { width: 300px; background: #eee; padding: 20px; overflow-y: auto; border-right: 1px solid #ccc; }
        .detail-view { flex: 1; padding: 40px; display: none; flex-direction: column; gap: 15px; }
        .hidden { display: none !important; }
        .task-item { padding: 10px; cursor: pointer; border-bottom: 1px solid #ddd; }
        .task-item:hover { background: #ddd; }
        .task-item.completed span { text-decoration: line-through; color: gray; }
        input[type="text"], input[type="date"], textarea { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; }
        button { padding: 10px; cursor: pointer; border: none; color: white; background: #007bff; border-radius: 4px; }
        .btn-danger { background: #dc3545; }
    </style>
</head>
<body>
    <div class="sidebar">
        <h2 style="margin-bottom: 15px;">Mis Tareas <button onclick="createNewTask()" style="float: right;">+</button></h2>
        <div id="taskList"></div>
    </div>
    <div class="detail-view" id="detailPanel">
        <input type="hidden" id="taskId">
        <label>Título: <input type="text" id="taskTitle"></label>
        <label>Descripción: <textarea id="taskDesc"></textarea></label>
        <label>Fecha Límite: <input type="date" id="taskDate"></label>
        <label style="display: flex; align-items: center; gap: 10px; cursor: pointer;">
            <input type="checkbox" id="taskCompleted"> Tarea Completada
        </label>
        <div style="margin-top: 20px;">
            <button onclick="saveTask()">Guardar Cambios</button>
            <button class="btn-danger" onclick="deleteTask()">Eliminar</button>
        </div>
    </div>
    <div style="flex:1; display:flex; align-items:center; justify-content:center; color: #666;" id="emptyMessage">
        Selecciona una tarea de la lista lateral o crea una nueva.
    </div>

    <script src="app.js"></script>
</body>
</html>
```

**`app.js`**:
```javascript
// Aún no lo enlazaremos en la nube, experimentaremos una falla común apuntando erróneamente de forma externa
const API_URL = 'https://todo-backend-abc.onrender.com/api/todos';

let currentTodos = [];
let selectedId = null;

async function loadTasks() {
    try {
        const response = await fetch(API_URL);
        currentTodos = await response.json();
        renderTaskList();
    } catch (error) {
        console.error("Fallo general conectando con el backend externo:", error);
    }
}

function renderTaskList() {
    const container = document.getElementById('taskList');
    container.innerHTML = '';
    
    currentTodos.forEach(task => {
        const id = task._id; // MongoDB usa _id
        const div = document.createElement('div');
        div.className = `task-item ${task.completed ? 'completed' : ''}`;
        div.innerHTML = `
            <input type="checkbox" ${task.completed ? 'checked' : ''} onclick="toggleStatus(event, '${id}')">
            <span>${task.title}</span>
        `;
        div.onclick = () => showDetail(id);
        container.appendChild(div);
    });
}

function showDetail(id) {
    const task = currentTodos.find(t => t._id === id);
    if(!task) return;

    selectedId = id;
    document.getElementById('taskId').value = id;
    document.getElementById('taskTitle').value = task.title;
    document.getElementById('taskDesc').value = task.description || '';
    document.getElementById('taskDate').value = task.date || '';
    document.getElementById('taskCompleted').checked = task.completed;

    document.getElementById('emptyMessage').classList.add('hidden');
    document.getElementById('detailPanel').style.display = 'flex';
}

function createNewTask() {
    selectedId = null;
    document.getElementById('taskId').value = '';
    document.getElementById('taskTitle').value = '';
    document.getElementById('taskDesc').value = '';
    document.getElementById('taskDate').value = '';
    document.getElementById('taskCompleted').checked = false;

    document.getElementById('emptyMessage').classList.add('hidden');
    document.getElementById('detailPanel').style.display = 'flex';
}

async function saveTask() {
    const data = {
        title: document.getElementById('taskTitle').value,
        description: document.getElementById('taskDesc').value,
        date: document.getElementById('taskDate').value,
        completed: document.getElementById('taskCompleted').checked,
    };

    const method = selectedId ? 'PUT' : 'POST';
    const url = selectedId ? `${API_URL}/${selectedId}` : API_URL;

    await fetch(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });
    
    loadTasks();
}

async function toggleStatus(event, id) {
    event.stopPropagation();
    const task = currentTodos.find(t => t._id === id);
    await fetch(`${API_URL}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ ...task, completed: !task.completed })
    });
    loadTasks();
}

async function deleteTask() {
    if(!selectedId) return;
    await fetch(`${API_URL}/${selectedId}`, { method: 'DELETE' });
    
    document.getElementById('emptyMessage').classList.remove('hidden');
    document.getElementById('detailPanel').style.display = 'none';
    loadTasks();
}

loadTasks();
```

### 4.3 Visualización del Bloqueo CORS y su Explicación Práctica
Si abrimos nuestra página de forma estática pura levantando el servicio de carpetas visual general:
```bash
npx serve
```
Y visualizando desde `http://localhost:3000` (o el puerto emitido por serve).

> [!WARNING]
> **El problema del CORS**: Al abrir su página notará algo raro... se encuentra vacía pero su terminal le dice que funciona directo. Si aprieta **F12** y revisa la pestaña **Console**, verá en rojo un gigantesco error indicando la violación general del **CORS Policy**. 
> Esto significa que su página abierta en Localhost le ha exigido de forma cruzada información hacia el servidor en línea alojado por [Render.com], y el servidor no posee un identificador de permiso aceptando ser consultado de forma universal.

**La corrección universal en API del Backend usando un Hotfix**:
Para reparar este fallo crítico en vivo, abra la carpeta de su backend e inicie la estrategia de subsanación urgente en GitFlow (**hotfix**). Como nuestro error está impidiendo a producción funcionar, la regla establece que la rama `hotfix` debe emerger desde `main`.

```bash
cd ../todo-backend
# Crear rama de arreglo urgente desde main
git checkout main
git checkout -b hotfix/reparar-cors
```

Allí instale la librería propia del framework para lidiar con el error limitante de originadores:
```bash
pnpm add @fastify/cors
```

Edite su `todo-backend/server.js` agregando el componente y el registro global:
```javascript
const Fastify = require('fastify');
const cors = require('@fastify/cors'); // Se incluye la dependencia
const mongoose = require('mongoose');

const fastify = Fastify({ logger: true });

// Validamos el registro para evitar la violación en el frontend
fastify.register(cors, { origin: '*', methods: '*' });

// Mismo Código de conexión Mongo que ya existía ...
```

Consolide su arreglo crítico e intégrelo utilizando pautas tanto hacia `main` (para corregir producción) como a `develop` (para que la rama de desarrollo diaria adopte estas directivas):
```bash
git add .
git commit -m "hotfix: resolución de políticas CORS para consumo público universal"

# Mergear a main para despliegues inminentes
git checkout main
git merge hotfix/reparar-cors
git push origin main

# Mergear a develop para igualar los avances reparatorios
git checkout develop
git merge hotfix/reparar-cors
git push origin develop
```

Render detectará su subida a `main` y en segundos re-desplegará automáticamente solucionando el bloqueo HTTP. Regrese a su ventana local en Frontend, recargue y maravíllese comprobando cómo por fin cruza los datos.

Con el Backend funcionando íntegro, regrese a la terminal en Frontend y suba sus interfaces a los repositorios, respetando el cierre natural del GitFlow:
```bash
cd ../todo-frontend
git add .
git commit -m "feat: interfaz maestro detalle asimétrica concluida"

# Integrar feature consolidada a develop
git checkout develop
git merge feature/interfaz-maestro-detalle

# Crear publicación a main
git checkout main
git merge develop
git push origin main
```

---

## 5. Fase 4: Despliegue del Frontend (Aplicación Concluida)
Finalizaremos nuestra labor brindándole acceso estático gratuito a la web de su visual frontal.

### 5.1 Enlace a la Nube (Producción)
Antes de enviar el Frontend a Render, debemos indicarle que deje de apuntar al backend de pruebas de cruzadas erróneas y comience a conectarse definitivamente a la API pública que construimos en la Fase 2.

1. Abra su archivo `todo-frontend/app.js` y reemplace el valor de la constante `API_URL` con el enlace originado por el backend de Render.
```javascript
// Reemplazamos la ruta estática temporal fallida por la definitiva
const API_URL = 'https://todo-backend-abc.onrender.com/api/todos'; // URL de nuestra API pública en la nube
```
2. Guarde el archivo y aplique la adaptación a su rama principal para ser ingerido por Render:
```bash
git add .
git commit -m "chore: apuntar la API_URL a producción"
git push origin main
```

### 5.2 Publicación como Static Site
1. Regrese dentro de Render hacia el Dashboard superior.
2. Agregue un nuevo servicio seleccionando el concepto de **Static Site**.
3. Seleccione el recurso público de su proyecto `todo-frontend`.
4. Encuentre el campo configurativo llamado explícitamente `Publish Directory` y cambie el valor asignándole únicamente un punto `.` a la caja de texto. (Esto indica que lea su fichero `index.html` directamente de la raíz.)
5. Active el paso publicador presionando **Create Static Site**.

Felicitaciones, luego de las fases, tiene alojado públicamente de un lado su componente front web y de otro lado su persistencia lógica asimilada operando y leyendo de MongoDB sin intermitencias.
