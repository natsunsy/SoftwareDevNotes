# Guía de laboratorio - Todo App con React, Chakra UI, Firebase y backend multiusuario

## Objetivo general

Migrar el frontend legado `todo-frontend/` hacia un nuevo proyecto `todo-frontend-react/` con React, Vite, TypeScript y Chakra UI. Luego, agregar autenticación con Firebase y actualizar `todo-backend/` para que cada usuario gestione únicamente sus propias tareas.

## Requisitos previos

- Node.js instalado.
- Volta instalado.
- `pnpm` disponible en terminal.
- Laboratorio anterior completo en `todo-frontend/` y `todo-backend/`.

## Estructura de trabajo

- `todo-frontend/`: frontend legado en HTML + JavaScript.
- `todo-frontend-react/`: nuevo frontend que construiremos durante este laboratorio.
- `todo-backend/`: backend existente que luego adaptaremos para autenticación y multiusuario.

## Etapa 1 - Crear base del nuevo frontend

### Objetivo

Crear un proyecto nuevo con React + Vite + TypeScript + Chakra UI dentro de `todo-frontend-react/`, dejarlo funcionando y mostrar una primera pantalla base del laboratorio.

### Resultado esperado

Al finalizar esta etapa, el estudiante debe poder ejecutar el nuevo frontend y ver una pantalla inicial con el título del laboratorio y tarjetas que resumen el roadmap del proyecto.

### Antes de empezar esta etapa: ¿qué estamos aprendiendo?

En el laboratorio anterior trabajaste con HTML y JavaScript directo. Eso funciona para proyectos pequeños, pero a medida que una interfaz crece aparecen problemas:

- La lógica termina mezclada con el HTML.
- Actualizar varias partes de la pantalla se vuelve tedioso.
- Reutilizar bloques visuales cuesta más.
- Mantener el estado de la interfaz se vuelve confuso.

Aquí es donde entra **React**.

**React** es una librería para construir interfaces a partir de piezas pequeñas y reutilizables llamadas **componentes**. En lugar de manipular el DOM manualmente, describimos la UI como una composición de componentes.

En esta misma etapa también usamos:

- **Vite**: herramienta que crea y sirve el proyecto frontend con recarga rápida.
- **Chakra UI**: librería de componentes visuales ya listos, como `Button`, `Input`, `Card` y `Stack`.

### Paso 1 - Crear proyecto con Vite

Ubícate en la carpeta raíz del laboratorio:

```bash
cd "/Users/rosa/Desktop/Lab 3"
```

Crea el proyecto con Vite usando React + TypeScript:

```bash
pnpm create vite@latest todo-frontend-react --template react-ts
```

Cuando Vite pregunte si quieres instalar dependencias de inmediato, puedes responder `No` para hacerlo manualmente en el siguiente paso.

### Paso 2 - Instalar dependencias

Entra al proyecto e instala dependencias base:

```bash
cd todo-frontend-react
pnpm install
```

Ahora instala Chakra UI y sus dependencias:

```bash
pnpm add @chakra-ui/react @emotion/react @emotion/styled framer-motion
```

### Paso 3 - Configurar Chakra Provider

Actualiza `src/main.tsx` para envolver la aplicación con `ChakraProvider`:

Antes de ver el código, conviene tener clara esta idea:

- React renderiza nuestra app.
- Chakra UI necesita un proveedor global.
- Ese proveedor habilita estilos, tokens y comportamiento de sus componentes.

Por esa razón, `ChakraProvider` se coloca cerca de la raíz de la aplicación.

```tsx
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { ChakraProvider, defaultSystem } from '@chakra-ui/react'
import './index.css'
import App from './App.tsx'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <ChakraProvider value={defaultSystem}>
      <App />
    </ChakraProvider>
  </StrictMode>,
)
```

### Paso 4 - Crear pantalla base del laboratorio

Reemplaza el contenido de `src/App.tsx` por una interfaz inicial usando componentes de Chakra UI:

#### ¿Qué es un componente?

Un componente es una pieza de interfaz con una responsabilidad concreta.

En este primer ejemplo, `App` es todavía un componente grande, pero ya nos deja ver idea central de React: la pantalla se construye combinando bloques (`Badge`, `Heading`, `Text`, `Card`, `Stack`) en lugar de escribir HTML suelto y luego buscarlo desde JavaScript.

Más adelante partiremos este componente en piezas más pequeñas.

```tsx
import {
  Badge,
  Box,
  Button,
  Card,
  Flex,
  Heading,
  SimpleGrid,
  Stack,
  Text,
} from '@chakra-ui/react'

const checkpoints = [
  {
    title: 'Frontend nuevo listo',
    description: 'Proyecto creado con React, Vite, TypeScript y Chakra UI.',
    status: 'Completado',
  },
  {
    title: 'CRUD en React',
    description: 'Migrar interfaz legacy para consumir el backend actual.',
    status: 'Siguiente etapa',
  },
  {
    title: 'Autenticación',
    description: 'Agregar sign in, sign up y sesión con Firebase.',
    status: 'Pendiente',
  },
]

function App() {
  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="7xl" mx="auto" px={{ base: 6, md: 10 }} py={{ base: 10, md: 16 }}>
        <Stack gap={10}>
          <Stack gap={5} maxW="3xl">
            <Badge
              alignSelf="flex-start"
              colorPalette="purple"
              variant="solid"
              px="3"
              py="1"
              rounded="full"
            >
              Laboratorio 3
            </Badge>

            <Stack gap={3}>
              <Heading size="6xl" lineHeight="1.1">
                Todo App con React, Chakra UI y Firebase
              </Heading>
              <Text fontSize={{ base: 'lg', md: 'xl' }} color="gray.300">
                Base inicial para migrar frontend legacy a stack moderno con TypeScript y preparar
                integración con autenticación.
              </Text>
            </Stack>

            <Flex wrap="wrap" gap={3}>
              <Badge colorPalette="green" variant="solid" px="3" py="1" rounded="full">
                React 19
              </Badge>
              <Badge colorPalette="cyan" variant="solid" px="3" py="1" rounded="full">
                Vite 8
              </Badge>
              <Badge colorPalette="purple" variant="solid" px="3" py="1" rounded="full">
                TypeScript
              </Badge>
              <Badge colorPalette="pink" variant="solid" px="3" py="1" rounded="full">
                Chakra UI 3
              </Badge>
            </Flex>
          </Stack>

          <SimpleGrid columns={{ base: 1, lg: 3 }} gap={6}>
            {checkpoints.map((checkpoint) => (
              <Card.Root
                key={checkpoint.title}
                bg="gray.900"
                borderColor="gray.700"
                borderWidth="1px"
                boxShadow="lg"
              >
                <Card.Body gap={4} color="white">
                  <Badge
                    alignSelf="flex-start"
                    colorPalette={
                      checkpoint.status === 'Completado'
                        ? 'green'
                        : checkpoint.status === 'Siguiente etapa'
                          ? 'blue'
                          : 'gray'
                    }
                    variant="solid"
                  >
                    {checkpoint.status}
                  </Badge>
                  <Stack gap={2}>
                    <Heading size="md" color="white">
                      {checkpoint.title}
                    </Heading>
                    <Text color="gray.100">{checkpoint.description}</Text>
                  </Stack>
                </Card.Body>
              </Card.Root>
            ))}
          </SimpleGrid>

          <Card.Root bg="purple.900" borderColor="purple.500" borderWidth="1px" boxShadow="xl">
            <Card.Body gap={4} color="white">
              <Heading size="lg" color="white">
                Estado visible de etapa 1
              </Heading>
              <Text color="white">
Si ves esta pantalla, significa que la base del nuevo frontend ya quedó lista y
que el laboratorio puede avanzar a la migración del CRUD.
              </Text>
              <Button alignSelf="flex-start" colorPalette="purple" size="lg" variant="solid">
                Continuar con etapa 2
              </Button>
            </Card.Body>
          </Card.Root>
        </Stack>
      </Box>
    </Box>
  )
}

export default App
```

### Paso 5 - Ajustar estilos globales mínimos

Usa un `src/index.css` pequeño para reset base:

```css
:root {
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
  line-height: 1.5;
  font-weight: 400;
  color: #f7fafc;
  background: #0f172a;
  font-synthesis: none;
  text-rendering: optimizeLegibility;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

* {
  box-sizing: border-box;
}

html,
body,
#root {
  margin: 0;
  min-height: 100%;
}

body {
  min-width: 320px;
}
```

### Paso 6 - Ejecutar proyecto

Levanta servidor de desarrollo:

```bash
pnpm dev
```

### Qué deberías ver

Una pantalla oscura con:

- Un badge que diga `Laboratorio 3`.
- Un título grande con React, Chakra UI y Firebase.
- Tarjetas con el roadmap de etapas del laboratorio.
- Texto legible en alto contraste dentro de cada card.
- Un bloque inferior que indique que la etapa 1 quedó completada.

### Resultado visual de la etapa

La siguiente imagen muestra el resultado esperado de la etapa 1 una vez aplicados los ajustes de contraste:

![Captura de la etapa 1 del frontend React](images/1.png)

### Checkpoint de la etapa

Si esta pantalla ya carga correctamente, la base del nuevo frontend quedó lista y podemos avanzar a migrar el CRUD del proyecto legacy.

## Etapa 2 - Migrar el CRUD de tareas a React

### Objetivo

Recrear en `todo-frontend-react/` la experiencia del frontend legacy usando React + TypeScript + Chakra UI, pero consumiendo el backend actual sin autenticación.

### Resultado esperado

Al finalizar esta etapa, el estudiante podrá:

- Listar tareas desde `todo-backend`.
- Crear nuevas tareas.
- Editar una tarea existente.
- Cambiar su estado de completado.
- Eliminar tareas.
- Ver errores de conexión si el backend no está disponible.

### Paso 1 - Levantar el backend actual

En otra terminal, entra al backend:

```bash
cd "/Users/rosa/Desktop/Lab 3/todo-backend"
```

Inicia el servidor con el flujo actual del laboratorio:

```bash
node server.js
```

El backend expone el CRUD en:

```text
http://localhost:3000/api/todos
```

### Paso 2 - Definir la URL base del frontend

Dentro de `todo-frontend-react/` crea un archivo `.env.local` a partir de `.env.example`:

```bash
cp .env.example .env.local
```

Contenido:

```bash
VITE_API_URL=http://localhost:3000/api/todos
```

> El frontend también tiene ese valor como fallback, pero dejar `.env.local` ayuda a que el alumno vea con claridad dónde vive la configuración.

### Paso 3 - Crear tipos TypeScript para las tareas

Crea `src/types/todo.ts`:

```ts
export interface Todo {
  _id: string
  title: string
  description: string
  date: string
  completed: boolean
  createdAt?: string
  updatedAt?: string
}

export interface TodoPayload {
  title: string
  description: string
  date: string
  completed: boolean
}
```

### Paso 4 - Crear cliente API para el CRUD

Crea `src/lib/todo-api.ts`:

```ts
import type { Todo, TodoPayload } from '../types/todo'

const API_URL =
  import.meta.env.VITE_API_URL?.trim() || 'http://localhost:3000/api/todos'

async function request<T>(input: string, init?: RequestInit): Promise<T> {
  const hasBody = init?.body !== undefined && init?.body !== null
  const response = await fetch(input, {
    headers: {
      ...(hasBody ? { 'Content-Type': 'application/json' } : {}),
      ...(init?.headers ?? {}),
    },
    ...init,
  })

  if (!response.ok) {
    let message = `Backend respondió con estado ${response.status}`

    try {
      const errorData = (await response.json()) as { message?: string }
      if (errorData.message) {
        message = errorData.message
      }
    } catch {
      // Si no viene JSON, mantenemos mensaje genérico.
    }

    throw new Error(message)
  }

  if (response.status === 204) {
    return undefined as T
  }

  return (await response.json()) as T
}

export async function getTodos(): Promise<Todo[]> {
  return request<Todo[]>(API_URL)
}

export async function createTodo(payload: TodoPayload): Promise<Todo> {
  return request<Todo>(API_URL, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateTodo(id: string, payload: TodoPayload): Promise<Todo> {
  return request<Todo>(`${API_URL}/${id}`, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteTodo(id: string): Promise<void> {
  return request<void>(`${API_URL}/${id}`, {
    method: 'DELETE',
  })
}

export { API_URL }
```

> Observa detalle importante: `Content-Type: application/json` solo debe enviarse cuando realmente existe `body`. Si lo envías en un `DELETE` vacío, Fastify puede responder con `FST_ERR_CTP_EMPTY_JSON_BODY`.

### Paso 5 - Modularizar la pantalla del CRUD

En lugar de dejar toda la lógica en `App.tsx`, divide la etapa 2 en módulos más
pequeños. Esta estructura resulta mucho más natural para React y, además, es
mucho más fácil de explicar en clase:

#### ¿Por qué modularizamos aquí?

Cuando una pantalla crece, meter todo en un solo archivo vuelve difícil:

- Leer el código.
- Entender qué parte hace qué.
- Explicar el flujo a otra persona.
- Reutilizar piezas.

Por eso React suele trabajarse con:

- **Componentes** para la interfaz.
- **Hooks** para la lógica y el estado.
- **Servicios** para hablar con APIs.
- **Tipos** para describir datos.

```text
src/
├── App.tsx
├── hooks/
│   └── use-todo-manager.ts
├── lib/
│   └── todo-api.ts
├── types/
│   └── todo.ts
└── components/
    └── todos/
        ├── todo-stage-header.tsx
        ├── todo-api-status.tsx
        ├── todo-list-panel.tsx
        └── todo-form-panel.tsx
```

### Paso 6 - Crear el hook que concentra el estado y las acciones

Crea `src/hooks/use-todo-manager.ts`. Este hook concentra:

- Carga inicial de tareas.
- Selección de tarea activa.
- Estado del formulario.
- Operaciones de crear, editar, completar y eliminar.
- Manejo de errores y estados de carga.

#### ¿Qué es un hook?

Un hook es una función especial de React que nos permite usar capacidades del framework.

Los hooks más comunes en esta guía son:

- `useState`: guarda valores que cambian, por ejemplo formulario, errores o lista de tareas.
- `useEffect`: ejecuta lógica al montar el componente o cuando algo cambia.
- `useMemo`: calcula un valor derivado sin recalcularlo en cada render.
- `useCallback`: mantiene estable una función entre renders.

#### ¿Qué es un hook personalizado?

Además de los hooks que React trae, nosotros podemos crear los nuestros. `useTodoManager` es justamente eso: un hook personalizado.

#### ¿Por qué usar un hook aquí?

Porque el CRUD tiene mucha lógica que no pertenece a una sola parte visual:

- Cargar datos.
- Guardar cambios.
- Eliminar registros.
- Mantener tarea seleccionada.
- Sincronizar formulario con backend.

Si dejamos todo eso dentro de `App.tsx`, el componente crece demasiado.

Con un hook:

- La lógica queda reunida en un solo lugar.
- La UI queda más limpia.
- Explicar el flujo a los alumnos es mucho más fácil.

```ts
import { useCallback, useEffect, useMemo, useState } from 'react'
import { API_URL, createTodo, deleteTodo, getTodos, updateTodo } from '../lib/todo-api'
import type { Todo, TodoPayload } from '../types/todo'

export const emptyTodoForm: TodoPayload = {
  title: '',
  description: '',
  date: '',
  completed: false,
}

export function useTodoManager() {
  const [todos, setTodos] = useState<Todo[]>([])
  const [selectedId, setSelectedId] = useState<string | null>(null)
  const [form, setForm] = useState<TodoPayload>(emptyTodoForm)
  const [loading, setLoading] = useState(true)
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const selectedTodo = useMemo(
    () => todos.find((todo) => todo._id === selectedId) ?? null,
    [selectedId, todos],
  )

  const loadTodos = useCallback(async () => {
    try {
      setLoading(true)
      setError(null)
      const data = await getTodos()
      setTodos(data)
      if (!selectedId) return

      const currentTodo = data.find((todo) => todo._id === selectedId)
      if (!currentTodo) {
        setSelectedId(null)
        setForm(emptyTodoForm)
        return
      }

      setForm({
        title: currentTodo.title,
        description: currentTodo.description ?? '',
        date: currentTodo.date ?? '',
        completed: currentTodo.completed,
      })
    } catch (loadError) {
      setError(
        loadError instanceof Error
          ? `${loadError.message}. Verifica que todo-backend esté corriendo en ${API_URL}.`
          : 'No se pudo conectar con el backend.',
      )
    } finally {
      setLoading(false)
    }
  }, [selectedId])

  useEffect(() => {
    void Promise.resolve().then(loadTodos)
  }, [loadTodos])

  function handleSelect(todo: Todo) {
    setSelectedId(todo._id)
    setForm({
      title: todo.title,
      description: todo.description ?? '',
      date: todo.date ?? '',
      completed: todo.completed,
    })
  }

  function handleNewTodo() {
    setSelectedId(null)
    setForm(emptyTodoForm)
    setError(null)
  }

  function updateField<Key extends keyof TodoPayload>(key: Key, value: TodoPayload[Key]) {
    setForm((current) => ({
      ...current,
      [key]: value,
    }))
  }

  async function handleSave() {
    if (!form.title.trim()) {
      setError('El título es obligatorio.')
      return
    }

    try {
      setSaving(true)
      setError(null)

      if (selectedId) {
        const updatedTodo = await updateTodo(selectedId, form)
        setTodos((current) =>
          current.map((todo) => (todo._id === updatedTodo._id ? updatedTodo : todo)),
        )
        handleSelect(updatedTodo)
        return
      }

      const createdTodo = await createTodo(form)
      setTodos((current) => [...current, createdTodo])
      handleSelect(createdTodo)
    } finally {
      setSaving(false)
    }
  }

  async function handleToggle(todo: Todo) {
    const updatedTodo = await updateTodo(todo._id, {
      title: todo.title,
      description: todo.description ?? '',
      date: todo.date ?? '',
      completed: !todo.completed,
    })

    setTodos((current) =>
      current.map((item) => (item._id === updatedTodo._id ? updatedTodo : item)),
    )

    if (selectedId === updatedTodo._id) {
      handleSelect(updatedTodo)
    }
  }

  async function handleDelete() {
    if (!selectedId) return

    await deleteTodo(selectedId)
    setTodos((current) => current.filter((todo) => todo._id !== selectedId))
    setSelectedId(null)
    setForm(emptyTodoForm)
  }

  return {
    apiUrl: API_URL,
    todos,
    selectedTodo,
    selectedId,
    form,
    loading,
    saving,
    error,
    loadTodos,
    handleSelect,
    handleNewTodo,
    updateField,
    handleSave,
    handleToggle,
    handleDelete,
  }
}
```

### Paso 7 - Crear componentes de interfaz

Ahora divide la UI en componentes con responsabilidad única:

- `todo-stage-header.tsx`: encabezado de la etapa
- `todo-api-status.tsx`: estado de conexión con backend
- `todo-list-panel.tsx`: listado lateral de tareas
- `todo-form-panel.tsx`: formulario de detalle/edición
- `todo-crud-workspace.tsx`: contenedor que reúne panel de estado, lista y formulario

Con esta separación, cada archivo es pequeño, más fácil de explicar y de mantener.

#### ¿Qué gana el alumno con esta separación?

Cada componente responde una pregunta distinta:

- `todo-stage-header.tsx`: ¿qué contexto tiene esta pantalla?
- `todo-api-status.tsx`: ¿a qué backend estamos conectados y hay error o no?
- `todo-list-panel.tsx`: ¿qué tareas existen y cuál está seleccionada?
- `todo-form-panel.tsx`: ¿cómo creo o edito una tarea?

Esta forma de pensar ayuda a diseñar interfaces complejas sin perder control.

#### ¿Qué son las props?

Las **props** son los datos que un componente padre le pasa a un componente hijo.

Por ejemplo, `TodoFormPanel` recibe:

- La tarea seleccionada.
- Los valores del formulario.
- La función para guardar.
- La función para limpiar.
- La función para eliminar.

Eso permite que el componente sea reutilizable y no dependa de variables globales.

Ahora sí, creemos los archivos principales de esta etapa.

#### `src/components/todos/todo-stage-header.tsx`

```tsx
import { Badge, Heading, Stack, Text } from '@chakra-ui/react'

export function TodoStageHeader() {
  return (
    <Stack gap={4}>
      <Badge
        alignSelf="flex-start"
        colorPalette="green"
        variant="solid"
        px="3"
        py="1"
        rounded="full"
      >
        Etapa 2 - CRUD base en React
      </Badge>

      <Stack gap={3} maxW="4xl">
        <Heading size="5xl" lineHeight="1.1">
          Migracion del frontend legacy al nuevo stack
        </Heading>
        <Text fontSize={{ base: 'lg', md: 'xl' }} color="gray.300">
          Esta version ya consume backend actual de tareas, pero todavia no usa
          autenticacion. El objetivo aqui es dejar el CRUD estable antes de
          agregar Firebase.
        </Text>
      </Stack>
    </Stack>
  )
}
```

#### `src/components/todos/todo-api-status.tsx`

```tsx
import { Box, Button, Card, Flex, Heading, Stack, Text } from '@chakra-ui/react'

interface TodoApiStatusProps {
  apiUrl: string
  error: string | null
  onReload: () => void
}

export function TodoApiStatus({
  apiUrl,
  error,
  onReload,
}: TodoApiStatusProps) {
  return (
    <Card.Root bg="gray.900" borderColor="gray.700" borderWidth="1px">
      <Card.Body gap={3}>
        <Flex justify="space-between" align={{ base: 'start', md: 'center' }} gap={4} wrap="wrap">
          <Stack gap={1}>
            <Heading size="md" color="white">
              Conexion actual al backend
            </Heading>
            <Text color="gray.300">
              Endpoint activo: <Box as="span" color="green.300">{apiUrl}</Box>
            </Text>
          </Stack>

          <Button variant="outline" colorPalette="green" onClick={onReload}>
            Recargar tareas
          </Button>
        </Flex>

        {error ? (
          <Box rounded="lg" borderWidth="1px" borderColor="red.500" bg="red.950" px="4" py="3">
            <Text color="red.100">{error}</Text>
          </Box>
        ) : null}
      </Card.Body>
    </Card.Root>
  )
}
```

#### `src/components/todos/todo-list-panel.tsx`

```tsx
import type { ChangeEvent, MouseEvent } from 'react'
import {
  Badge,
  Box,
  Button,
  Card,
  chakra,
  Flex,
  Heading,
  Spinner,
  Stack,
  Text,
} from '@chakra-ui/react'
import type { Todo } from '../../types/todo'

function formatDate(date: string) {
  if (!date) return 'Sin fecha'

  return new Intl.DateTimeFormat('es-PE', {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
  }).format(new Date(`${date}T00:00:00`))
}

interface TodoListPanelProps {
  todos: Todo[]
  selectedId: string | null
  loading: boolean
  onSelect: (todo: Todo) => void
  onToggle: (todo: Todo) => Promise<void>
  onNewTodo: () => void
}

export function TodoListPanel({
  todos,
  selectedId,
  loading,
  onSelect,
  onToggle,
  onNewTodo,
}: TodoListPanelProps) {
  return (
    <Card.Root bg="gray.900" borderColor="gray.700" borderWidth="1px" minH="32rem">
      <Card.Body gap={5}>
        <Flex justify="space-between" align="center" gap={3}>
          <Stack gap={0}>
            <Heading size="lg" color="white">
              Mis tareas
            </Heading>
            <Text color="gray.400">{todos.length} registradas en backend</Text>
          </Stack>

          <Button colorPalette="purple" onClick={onNewTodo}>
            Nueva tarea
          </Button>
        </Flex>

        {loading ? (
          <Flex minH="14rem" align="center" justify="center">
            <Spinner size="lg" color="green.300" />
          </Flex>
        ) : todos.length === 0 ? (
          <Box rounded="xl" borderWidth="1px" borderStyle="dashed" borderColor="gray.600" px="5" py="8">
            <Text color="gray.300">
              Aun no hay tareas. Crea una nueva para probar el flujo completo
              del CRUD en React.
            </Text>
          </Box>
        ) : (
          <Stack gap={3}>
            {todos.map((todo) => {
              const isSelected = todo._id === selectedId

              return (
                <chakra.button
                  key={todo._id}
                  type="button"
                  textAlign="left"
                  rounded="xl"
                  borderWidth="1px"
                  borderColor={isSelected ? 'purple.400' : 'gray.700'}
                  bg={isSelected ? 'purple.950' : 'gray.800'}
                  px="4"
                  py="4"
                  transition="0.2s ease"
                  onClick={() => onSelect(todo)}
                >
                  <Flex justify="space-between" align="start" gap={4}>
                    <Stack gap={2} flex="1">
                      <Flex wrap="wrap" gap={2}>
                        <Badge colorPalette={todo.completed ? 'green' : 'orange'} variant="solid">
                          {todo.completed ? 'Completada' : 'Pendiente'}
                        </Badge>
                        <Badge colorPalette="gray" variant="subtle">
                          {formatDate(todo.date)}
                        </Badge>
                      </Flex>

                      <Heading size="sm" color="white">
                        {todo.title}
                      </Heading>
                      <Text color="gray.300" lineClamp={2}>
                        {todo.description || 'Sin descripcion'}
                      </Text>
                    </Stack>

                    <chakra.input
                      type="checkbox"
                      mt="1"
                      checked={todo.completed}
                      onChange={(event: ChangeEvent<HTMLInputElement>) => {
                        event.stopPropagation()
                        void onToggle(todo)
                      }}
                      onClick={(event: MouseEvent<HTMLInputElement>) =>
                        event.stopPropagation()
                      }
                    />
                  </Flex>
                </chakra.button>
              )
            })}
          </Stack>
        )}
      </Card.Body>
    </Card.Root>
  )
}
```

#### `src/components/todos/todo-form-panel.tsx`

```tsx
import type { ChangeEvent } from 'react'
import {
  Button,
  Card,
  chakra,
  Flex,
  Heading,
  Input,
  SimpleGrid,
  Stack,
  Text,
  Textarea,
} from '@chakra-ui/react'
import type { Todo, TodoPayload } from '../../types/todo'

interface TodoFormPanelProps {
  form: TodoPayload
  saving: boolean
  selectedTodo: Todo | null
  onFieldChange: <Key extends keyof TodoPayload>(
    key: Key,
    value: TodoPayload[Key],
  ) => void
  onSave: () => Promise<void>
  onReset: () => void
  onDelete: () => Promise<void>
}

export function TodoFormPanel({
  form,
  saving,
  selectedTodo,
  onFieldChange,
  onSave,
  onReset,
  onDelete,
}: TodoFormPanelProps) {
  return (
    <Card.Root
      gridColumn={{ base: 'auto', xl: 'span 2' }}
      bg="gray.900"
      borderColor="gray.700"
      borderWidth="1px"
      minH="32rem"
    >
      <Card.Body gap={6}>
        <Stack gap={2}>
          <Heading size="lg" color="white">
            {selectedTodo ? 'Detalle de la tarea' : 'Nueva tarea'}
          </Heading>
          <Text color="gray.300">
            {selectedTodo
              ? 'Edita titulo, descripcion, fecha y estado.'
              : 'Completa el formulario para crear una nueva tarea en el backend actual.'}
          </Text>
        </Stack>

        <SimpleGrid columns={{ base: 1, md: 2 }} gap={5}>
          <Stack gap={2}>
            <Text color="gray.200" fontWeight="medium">
              Titulo
            </Text>
            <Input
              value={form.title}
              onChange={(event) => onFieldChange('title', event.target.value)}
              placeholder="Ejemplo: Terminar laboratorio"
              bg="gray.800"
              borderColor="gray.600"
              color="white"
              _placeholder={{ color: 'gray.500' }}
            />
          </Stack>

          <Stack gap={2}>
            <Text color="gray.200" fontWeight="medium">
              Fecha limite
            </Text>
            <Input
              type="date"
              value={form.date}
              onChange={(event) => onFieldChange('date', event.target.value)}
              bg="gray.800"
              borderColor="gray.600"
              color="white"
              css={{ colorScheme: 'dark' }}
            />
          </Stack>
        </SimpleGrid>

        <Stack gap={2}>
          <Text color="gray.200" fontWeight="medium">
            Descripcion
          </Text>
          <Textarea
            value={form.description}
            onChange={(event) => onFieldChange('description', event.target.value)}
            placeholder="Describe la tarea"
            minH="12rem"
            resize="vertical"
            bg="gray.800"
            borderColor="gray.600"
            color="white"
            _placeholder={{ color: 'gray.500' }}
          />
        </Stack>

        <Flex align="center" gap={3}>
          <chakra.input
            type="checkbox"
            checked={form.completed}
            onChange={(event: ChangeEvent<HTMLInputElement>) =>
              onFieldChange('completed', event.target.checked)
            }
          />
          <Text color="gray.200">Tarea completada</Text>
        </Flex>

        <Flex gap={3} wrap="wrap">
          <Button colorPalette="purple" onClick={() => void onSave()} loading={saving}>
            {selectedTodo ? 'Guardar cambios' : 'Crear tarea'}
          </Button>
          <Button
            variant="outline"
            color="white"
            borderColor="gray.500"
            _hover={{ bg: 'whiteAlpha.100', borderColor: 'gray.300' }}
            onClick={onReset}
          >
            Limpiar formulario
          </Button>
          <Button
            colorPalette="red"
            variant="subtle"
            onClick={() => void onDelete()}
            disabled={!selectedTodo}
            loading={saving && Boolean(selectedTodo)}
          >
            Eliminar
          </Button>
        </Flex>
      </Card.Body>
    </Card.Root>
  )
}
```

#### `src/components/todos/todo-crud-workspace.tsx`

```tsx
import { SimpleGrid } from '@chakra-ui/react'
import type { Todo, TodoPayload } from '../../types/todo'
import { TodoApiStatus } from './todo-api-status'
import { TodoFormPanel } from './todo-form-panel'
import { TodoListPanel } from './todo-list-panel'

interface TodoCrudWorkspaceProps {
  apiUrl: string
  todos: Todo[]
  selectedId: string | null
  selectedTodo: Todo | null
  form: TodoPayload
  loading: boolean
  saving: boolean
  error: string | null
  onReload: () => void
  onSelect: (todo: Todo) => void
  onToggle: (todo: Todo) => Promise<void>
  onNewTodo: () => void
  onFieldChange: <Key extends keyof TodoPayload>(
    key: Key,
    value: TodoPayload[Key],
  ) => void
  onSave: () => Promise<void>
  onDelete: () => Promise<void>
}

export function TodoCrudWorkspace({
  apiUrl,
  todos,
  selectedId,
  selectedTodo,
  form,
  loading,
  saving,
  error,
  onReload,
  onSelect,
  onToggle,
  onNewTodo,
  onFieldChange,
  onSave,
  onDelete,
}: TodoCrudWorkspaceProps) {
  return (
    <>
      <TodoApiStatus apiUrl={apiUrl} error={error} onReload={onReload} />

      <SimpleGrid columns={{ base: 1, xl: 3 }} gap={6} alignItems="start">
        <TodoListPanel
          todos={todos}
          selectedId={selectedId}
          loading={loading}
          onSelect={onSelect}
          onToggle={onToggle}
          onNewTodo={onNewTodo}
        />

        <TodoFormPanel
          form={form}
          saving={saving}
          selectedTodo={selectedTodo}
          onFieldChange={onFieldChange}
          onSave={onSave}
          onReset={onNewTodo}
          onDelete={onDelete}
        />
      </SimpleGrid>
    </>
  )
}
```

### Paso 8 - Dejar `App.tsx` como orquestador

Una vez modularizado, `src/App.tsx` queda muy corto:

```tsx
import { Box, Stack } from '@chakra-ui/react'
import { TodoCrudWorkspace } from './components/todos/todo-crud-workspace'
import { TodoStageHeader } from './components/todos/todo-stage-header'
import { useTodoManager } from './hooks/use-todo-manager'

function App() {
  const todoManager = useTodoManager()

  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="7xl" mx="auto" px={{ base: 5, md: 8 }} py={{ base: 8, md: 10 }}>
        <Stack gap={8}>
          <TodoStageHeader />

          <TodoCrudWorkspace
            apiUrl={todoManager.apiUrl}
            todos={todoManager.todos}
            selectedId={todoManager.selectedId}
            selectedTodo={todoManager.selectedTodo}
            form={todoManager.form}
            loading={todoManager.loading}
            saving={todoManager.saving}
            error={todoManager.error}
            onReload={() => void todoManager.loadTodos()}
            onSelect={todoManager.handleSelect}
            onToggle={todoManager.handleToggle}
            onNewTodo={todoManager.handleNewTodo}
            onFieldChange={todoManager.updateField}
            onSave={todoManager.handleSave}
            onDelete={todoManager.handleDelete}
          />
        </Stack>
      </Box>
    </Box>
  )
}

export default App
```

#### ¿Qué hace ahora `App.tsx`?

Muy poco, y eso es una buena señal.

En este punto, `App.tsx` ahora:

1. obtiene estado y acciones desde `useTodoManager`,
2. entrega ese estado a `TodoCrudWorkspace`,
3. organiza la pantalla general.

Eso significa que `App.tsx` dejó de ser “el archivo donde vive todo” y pasó a
ser un coordinador de piezas más pequeñas.

#### ¿Qué es el estado en este punto?

El **estado** son los datos que cambian mientras la app está viva.

En nuestro CRUD, el estado incluye:

- Lista de tareas cargadas desde backend.
- Tarea actualmente seleccionada.
- Datos escritos en el formulario.
- Mensaje de error.
- Estado de carga.
- Estado de guardado.

Cuando ese estado cambia, React vuelve a dibujar la interfaz con los datos nuevos.

### Paso 9 - Ejecutar el frontend

Desde `todo-frontend-react/`:

```bash
pnpm dev
```

### Qué deberías ver

Una interfaz nueva en React con:

- Un encabezado que indique que estamos en la etapa 2.
- Una tarjeta con la URL actual del backend.
- Una columna izquierda con la lista de tareas.
- Una columna derecha con el formulario para crear o editar.
- Un mensaje de error visible si el backend no responde.

### Resultado visual de la etapa

En esta etapa la app ya reemplaza al frontend legacy para el CRUD básico, pero todavía no tiene autenticación ni filtrado por usuario.

![Captura de la etapa 2 del CRUD en React](images/2.png)

### Checkpoint de la etapa

Si puedes listar, crear, editar, completar y eliminar tareas desde `todo-frontend-react/`, la migración base del CRUD quedó lista y podemos pasar a autenticación con Firebase.

## Etapa 3 - Crear pantallas de Sign In y Sign Up con Firebase

### Objetivo

Agregar autenticación por correo y contraseña usando Firebase Authentication, sin romper el CRUD de la etapa anterior.

### Resultado esperado

Al finalizar esta etapa, el estudiante podrá:

- Crear una cuenta en Firebase desde el frontend.
- Iniciar sesión con una cuenta existente.
- Cerrar sesión.
- Ver el estado actual de autenticación en la interfaz.
- Mantener visible el CRUD actual mientras todavía no protegemos rutas.

### Antes de empezar esta etapa: ¿qué es Firebase Authentication?

**Firebase** es una plataforma de Google que ofrece varios servicios listos para aplicaciones web y móviles.

En esta guía usaremos **Firebase Authentication**, que resuelve una parte difícil del desarrollo: registro, inicio de sesión y manejo básico de usuarios.

Eso nos evita construir desde cero:

- Almacenamiento de credenciales.
- Flujo de registro.
- Inicio de sesión por correo y contraseña.
- Manejo del usuario autenticado en el frontend.

En esta etapa, Firebase vive solo en el frontend. Más adelante haremos que el
backend también reconozca a ese usuario.

### Paso 1 - Instalar SDK de Firebase

Desde `todo-frontend-react/`:

```bash
pnpm add firebase
```

### Paso 2 - Crear proyecto en Firebase Console

Abre [https://console.firebase.google.com/](https://console.firebase.google.com/) y sigue este flujo:

1. Haz clic en **Create a project**.
2. Asigna un nombre al proyecto.
3. Continúa con la configuración inicial.
4. Cuando el proyecto esté listo, entra al panel principal.

La creación del proyecto debería verse así:

![Crear proyecto en Firebase](images/3.png)

En el paso de Google Analytics puedes dejar la opción desactivada si no la necesitas para este laboratorio:

![Pantalla de Google Analytics al crear proyecto](images/4.png)

Cuando Firebase termina de crear el proyecto, llegarás al dashboard principal:

![Dashboard inicial del proyecto Firebase](images/5.png)

### Paso 3 - Habilitar Authentication por correo y contraseña

Dentro del proyecto Firebase:

1. Ve a **Build > Authentication**.
2. Haz clic en **Get started**.
3. En la pestaña **Sign-in method**, habilita **Email/Password**.
4. Guarda los cambios.

Primero entrarás a la portada del módulo Authentication:

![Pantalla inicial de Authentication en Firebase](images/6.png)

Luego verás la lista de métodos disponibles:

![Lista de métodos de acceso en Firebase Authentication](images/7.png)

Al abrir el proveedor **Correo electrónico/contraseña**, habilita la opción principal y guarda:

![Habilitar correo y contraseña en Firebase Authentication](images/12.png)

Cuando el proveedor quede activo, Firebase lo mostrará como habilitado:

![Proveedor Email Password habilitado en Firebase](images/13.png)

### Paso 4 - Registrar la aplicación web

Todavía dentro de Firebase:

1. Ve a la configuración del proyecto.
2. Busca la sección **Your apps**.
3. Registra una aplicación web.
4. Copia la configuración entregada por Firebase.

La sección correcta dentro de configuración del proyecto se ve así:

![Configuración del proyecto y sección Your apps](images/8.png)

Cuando registres la aplicación web, Firebase mostrará un formulario como este:

![Registro de aplicación web en Firebase](images/9.png)

Vas a necesitar estos valores:

- `apiKey`
- `authDomain`
- `projectId`
- `storageBucket`
- `messagingSenderId`
- `appId`

### Paso 5 - Configurar variables de entorno

Actualiza `.env.example` con la estructura base:

```bash
VITE_API_URL=http://localhost:3000/api/todos
VITE_FIREBASE_API_KEY=
VITE_FIREBASE_AUTH_DOMAIN=
VITE_FIREBASE_PROJECT_ID=
VITE_FIREBASE_STORAGE_BUCKET=
VITE_FIREBASE_MESSAGING_SENDER_ID=
VITE_FIREBASE_APP_ID=
```

Luego crea `.env.local` y completa los valores reales:

```bash
cp .env.example .env.local
```

Si ejecutas la app antes de completar estas variables, el frontend mostrará un aviso de configuración pendiente en lugar del formulario de autenticación:

![Pantalla de la app cuando aún faltan variables de Firebase](images/11.png)

### Paso 6 - Crear inicialización de Firebase

#### ¿Qué hace este archivo?

Este archivo:

- Lee variables de entorno.
- Construye configuración de Firebase.
- Inicializa aplicación si la configuración existe.
- Expone `firebaseAuth` para que el resto del frontend pueda usar autenticación.

Crea `src/lib/firebase.ts`:

```ts
import { getApp, getApps, initializeApp } from 'firebase/app'
import { getAuth } from 'firebase/auth'

const firebaseConfig = {
  apiKey: import.meta.env.VITE_FIREBASE_API_KEY?.trim() || '',
  authDomain: import.meta.env.VITE_FIREBASE_AUTH_DOMAIN?.trim() || '',
  projectId: import.meta.env.VITE_FIREBASE_PROJECT_ID?.trim() || '',
  storageBucket: import.meta.env.VITE_FIREBASE_STORAGE_BUCKET?.trim() || '',
  messagingSenderId:
    import.meta.env.VITE_FIREBASE_MESSAGING_SENDER_ID?.trim() || '',
  appId: import.meta.env.VITE_FIREBASE_APP_ID?.trim() || '',
}

const isFirebaseConfigured = Object.values(firebaseConfig).every(Boolean)

const firebaseApp = isFirebaseConfigured
  ? getApps().length
    ? getApp()
    : initializeApp(firebaseConfig)
  : null

const firebaseAuth = firebaseApp ? getAuth(firebaseApp) : null

export { firebaseAuth, firebaseConfig, isFirebaseConfigured }
```

Firebase también te mostrará en consola el bloque de configuración y el SDK sugerido:

![Bloque de configuración del SDK web de Firebase](images/10.png)

### Paso 7 - Crear hook de autenticación

#### ¿Por qué usar un hook aquí?

La autenticación tiene estado propio:

- Modo actual (`sign-in` o `sign-up`).
- Correo y contraseña.
- Usuario autenticado.
- Error actual.
- Estado de envío.

Todo eso no pertenece a un botón ni a un input aislado. Por esa razón, lo
agrupamos en un hook personalizado.

#### ¿Qué hace `onAuthStateChanged`?

Firebase nos avisa cuando el usuario inicia sesión, cierra sesión o recupera una sesión previa. `onAuthStateChanged` escucha esos cambios y nos permite reflejarlos en la interfaz.

Crea `src/hooks/use-firebase-auth.ts`:

```ts
import { useEffect, useState } from 'react'
import type { User } from 'firebase/auth'
import {
  createUserWithEmailAndPassword,
  onAuthStateChanged,
  signInWithEmailAndPassword,
  signOut,
} from 'firebase/auth'
import { firebaseAuth, isFirebaseConfigured } from '../lib/firebase'

type AuthMode = 'sign-in' | 'sign-up'

function mapAuthError(error: unknown) {
  if (!(error instanceof Error)) {
    return 'Ocurrio un error inesperado al autenticar usuario.'
  }

  const code = error.message

  if (code.includes('auth/invalid-credential')) {
    return 'Credenciales invalidas. Revisa correo y contrasena.'
  }

  if (code.includes('auth/email-already-in-use')) {
    return 'Ese correo ya esta registrado en Firebase.'
  }

  if (code.includes('auth/weak-password')) {
    return 'La contrasena es demasiado debil.'
  }

  if (code.includes('auth/invalid-email')) {
    return 'El correo no tiene un formato valido.'
  }

  return error.message
}

export function useFirebaseAuth() {
  const [mode, setMode] = useState<AuthMode>('sign-in')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [confirmPassword, setConfirmPassword] = useState('')
  const [currentUser, setCurrentUser] = useState<User | null>(null)
  const [submitting, setSubmitting] = useState(false)
  const [authLoading, setAuthLoading] = useState(Boolean(firebaseAuth))
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    if (!firebaseAuth) {
      return
    }

    return onAuthStateChanged(firebaseAuth, (user) => {
      setCurrentUser(user)
      setAuthLoading(false)
    })
  }, [])

  function resetForm() {
    setPassword('')
    setConfirmPassword('')
  }

  function switchMode(nextMode: AuthMode) {
    setMode(nextMode)
    setError(null)
    resetForm()
  }

  async function submit() {
    if (!firebaseAuth) {
      setError('Firebase aun no esta configurado en el proyecto.')
      return
    }

    if (!email.trim()) {
      setError('El correo es obligatorio.')
      return
    }

    if (!password.trim()) {
      setError('La contrasena es obligatoria.')
      return
    }

    if (mode === 'sign-up' && password !== confirmPassword) {
      setError('Las contrasenas no coinciden.')
      return
    }

    try {
      setSubmitting(true)
      setError(null)

      if (mode === 'sign-up') {
        await createUserWithEmailAndPassword(firebaseAuth, email, password)
      } else {
        await signInWithEmailAndPassword(firebaseAuth, email, password)
      }
    } catch (authError) {
      setError(mapAuthError(authError))
    } finally {
      setSubmitting(false)
    }
  }

  async function logout() {
    if (!firebaseAuth) return

    try {
      setSubmitting(true)
      setError(null)
      await signOut(firebaseAuth)
      resetForm()
    } catch (authError) {
      setError(mapAuthError(authError))
    } finally {
      setSubmitting(false)
    }
  }

  return {
    mode,
    email,
    password,
    confirmPassword,
    currentUser,
    submitting,
    authLoading,
    error,
    isFirebaseConfigured,
    setEmail,
    setPassword,
    setConfirmPassword,
    switchMode,
    submit,
    logout,
  }
}
```

### Paso 8 - Crear panel visual de autenticación

#### ¿Qué debe resolver este componente?

El panel de autenticación debe poder:

- Mostrar si Firebase aún no está configurado.
- Permitir cambiar entre registro e inicio de sesión.
- Mostrar mensajes de error.
- Mostrar usuario autenticado si la sesión ya existe.

Crea `src/components/auth/firebase-auth-panel.tsx`:

```tsx
import { useMemo } from 'react'
import {
  Badge,
  Box,
  Button,
  Card,
  Flex,
  Heading,
  Input,
  Spinner,
  Stack,
  Text,
} from '@chakra-ui/react'
import type { User } from 'firebase/auth'

type AuthMode = 'sign-in' | 'sign-up'

interface FirebaseAuthPanelProps {
  mode: AuthMode
  email: string
  password: string
  confirmPassword: string
  currentUser: User | null
  submitting: boolean
  authLoading: boolean
  error: string | null
  isFirebaseConfigured: boolean
  onEmailChange: (value: string) => void
  onPasswordChange: (value: string) => void
  onConfirmPasswordChange: (value: string) => void
  onModeChange: (mode: AuthMode) => void
  onSubmit: () => Promise<void>
  onLogout: () => Promise<void>
}

const requiredEnvVars = [
  'VITE_FIREBASE_API_KEY',
  'VITE_FIREBASE_AUTH_DOMAIN',
  'VITE_FIREBASE_PROJECT_ID',
  'VITE_FIREBASE_STORAGE_BUCKET',
  'VITE_FIREBASE_MESSAGING_SENDER_ID',
  'VITE_FIREBASE_APP_ID',
]

export function FirebaseAuthPanel({
  mode,
  email,
  password,
  confirmPassword,
  currentUser,
  submitting,
  authLoading,
  error,
  isFirebaseConfigured,
  onEmailChange,
  onPasswordChange,
  onConfirmPasswordChange,
  onModeChange,
  onSubmit,
  onLogout,
}: FirebaseAuthPanelProps) {
  const title = useMemo(
    () => (mode === 'sign-up' ? 'Crear cuenta' : 'Iniciar sesion'),
    [mode],
  )

  if (!isFirebaseConfigured) {
    return (
      <Card.Root bg="blue.950" borderColor="blue.700" borderWidth="1px">
        <Card.Body gap={5}>
          <Stack gap={2}>
            <Heading size="lg" color="white">
              Falta configurar Firebase
            </Heading>
            <Text color="blue.100">
              La app ya tiene estructura de autenticacion, pero todavia no puede
              conectarse a Firebase porque faltan variables de entorno.
            </Text>
          </Stack>

          <Box rounded="xl" borderWidth="1px" borderColor="blue.700" bg="blackAlpha.300" px="5" py="4">
            <Stack gap={2}>
              {requiredEnvVars.map((envVar) => (
                <Text key={envVar} color="blue.100" fontFamily="mono" fontSize="sm">
                  {envVar}
                </Text>
              ))}
            </Stack>
          </Box>
        </Card.Body>
      </Card.Root>
    )
  }

  return (
    <Card.Root bg="gray.900" borderColor="gray.700" borderWidth="1px">
      <Card.Body gap={6}>
        <Flex justify="space-between" align={{ base: 'start', md: 'center' }} gap={4} wrap="wrap">
          <Stack gap={1}>
            <Heading size="lg" color="white">
              Firebase Authentication
            </Heading>
            <Text color="gray.300">
              Registro e inicio de sesion por correo y contrasena.
            </Text>
          </Stack>

          <Badge colorPalette={currentUser ? 'green' : 'orange'} variant="solid">
            {currentUser ? 'Sesion activa' : 'Sin autenticar'}
          </Badge>
        </Flex>

        {authLoading ? (
          <Flex minH="12rem" align="center" justify="center">
            <Spinner size="lg" color="blue.300" />
          </Flex>
        ) : currentUser ? (
          <Stack gap={4}>
            <Box rounded="xl" borderWidth="1px" borderColor="green.700" bg="green.950" px="5" py="4">
              <Stack gap={2}>
                <Heading size="md" color="white">
                  Sesion iniciada correctamente
                </Heading>
                <Text color="green.100">
                  Usuario actual: {currentUser.email}
                </Text>
              </Stack>
            </Box>

            <Button alignSelf="flex-start" colorPalette="red" variant="subtle" onClick={() => void onLogout()} loading={submitting}>
              Cerrar sesion
            </Button>
          </Stack>
        ) : (
          <Stack gap={5}>
            <Flex gap={3} wrap="wrap">
              <Button
                colorPalette={mode === 'sign-in' ? 'blue' : 'gray'}
                variant={mode === 'sign-in' ? 'solid' : 'outline'}
                onClick={() => onModeChange('sign-in')}
              >
                Iniciar sesion
              </Button>
              <Button
                colorPalette={mode === 'sign-up' ? 'blue' : 'gray'}
                variant={mode === 'sign-up' ? 'solid' : 'outline'}
                onClick={() => onModeChange('sign-up')}
              >
                Crear cuenta
              </Button>
            </Flex>

            <Input value={email} onChange={(event) => onEmailChange(event.target.value)} placeholder="alumno@ejemplo.com" bg="gray.800" borderColor="gray.600" color="white" />
            <Input type="password" value={password} onChange={(event) => onPasswordChange(event.target.value)} placeholder="********" bg="gray.800" borderColor="gray.600" color="white" />

            {mode === 'sign-up' ? (
              <Input type="password" value={confirmPassword} onChange={(event) => onConfirmPasswordChange(event.target.value)} placeholder="********" bg="gray.800" borderColor="gray.600" color="white" />
            ) : null}

            {error ? (
              <Box rounded="lg" borderWidth="1px" borderColor="red.500" bg="red.950" px="4" py="3">
                <Text color="red.100">{error}</Text>
              </Box>
            ) : null}

            <Button alignSelf="flex-start" colorPalette="blue" onClick={() => void onSubmit()} loading={submitting}>
              {title}
            </Button>
          </Stack>
        )}
      </Card.Body>
    </Card.Root>
  )
}
```

### Paso 9 - Crear encabezado visual de la etapa

Este componente solo aporta contexto visual sobre el avance del laboratorio:

```tsx
import { Badge, Heading, Stack, Text } from '@chakra-ui/react'

export function FirebaseStageHeader() {
  return (
    <Stack gap={4}>
      <Badge
        alignSelf="flex-start"
        colorPalette="blue"
        variant="solid"
        px="3"
        py="1"
        rounded="full"
      >
        Etapa 3 - Sign in y Sign up con Firebase
      </Badge>

      <Stack gap={3} maxW="5xl">
        <Heading size="5xl" lineHeight="1.1">
          Agregando autenticacion sin romper el CRUD actual
        </Heading>
        <Text fontSize={{ base: 'lg', md: 'xl' }} color="gray.300">
          En esta etapa configuramos Firebase Authentication en el frontend.
          Todavia no protegemos el CRUD con rutas ni contexto global: eso vendra
          despues. Aqui el objetivo es que registro e inicio de sesion funcionen
          primero.
        </Text>
      </Stack>
    </Stack>
  )
}
```

### Paso 10 - Crear contenedor del CRUD actual

Como el CRUD ya existe desde la etapa 2, ahora lo encapsulamos en un contenedor
reutilizable para poder mostrarlo debajo del panel de autenticación:

```tsx
import { SimpleGrid } from '@chakra-ui/react'
import type { Todo, TodoPayload } from '../../types/todo'
import { TodoApiStatus } from './todo-api-status'
import { TodoFormPanel } from './todo-form-panel'
import { TodoListPanel } from './todo-list-panel'

interface TodoCrudWorkspaceProps {
  apiUrl: string
  todos: Todo[]
  selectedId: string | null
  selectedTodo: Todo | null
  form: TodoPayload
  loading: boolean
  saving: boolean
  error: string | null
  onReload: () => void
  onSelect: (todo: Todo) => void
  onToggle: (todo: Todo) => Promise<void>
  onNewTodo: () => void
  onFieldChange: <Key extends keyof TodoPayload>(
    key: Key,
    value: TodoPayload[Key],
  ) => void
  onSave: () => Promise<void>
  onDelete: () => Promise<void>
}

export function TodoCrudWorkspace({
  apiUrl,
  todos,
  selectedId,
  selectedTodo,
  form,
  loading,
  saving,
  error,
  onReload,
  onSelect,
  onToggle,
  onNewTodo,
  onFieldChange,
  onSave,
  onDelete,
}: TodoCrudWorkspaceProps) {
  return (
    <>
      <TodoApiStatus apiUrl={apiUrl} error={error} onReload={onReload} />

      <SimpleGrid columns={{ base: 1, xl: 3 }} gap={6} alignItems="start">
        <TodoListPanel
          todos={todos}
          selectedId={selectedId}
          loading={loading}
          onSelect={onSelect}
          onToggle={onToggle}
          onNewTodo={onNewTodo}
        />

        <TodoFormPanel
          form={form}
          saving={saving}
          selectedTodo={selectedTodo}
          onFieldChange={onFieldChange}
          onSave={onSave}
          onReset={onNewTodo}
          onDelete={onDelete}
        />
      </SimpleGrid>
    </>
  )
}
```

### Paso 11 - Integrar autenticación en `App.tsx`

La integración principal se mantiene breve porque ya modularizamos el
laboratorio en la etapa anterior.

```tsx
import { Box, Card, Stack, Text } from '@chakra-ui/react'
import { FirebaseAuthPanel } from './components/auth/firebase-auth-panel'
import { FirebaseStageHeader } from './components/auth/firebase-stage-header'
import { TodoCrudWorkspace } from './components/todos/todo-crud-workspace'
import { useFirebaseAuth } from './hooks/use-firebase-auth'
import { useTodoManager } from './hooks/use-todo-manager'

function App() {
  const auth = useFirebaseAuth()
  const todoManager = useTodoManager()

  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="7xl" mx="auto" px={{ base: 5, md: 8 }} py={{ base: 8, md: 10 }}>
        <Stack gap={8}>
          <FirebaseStageHeader />

          <FirebaseAuthPanel
            mode={auth.mode}
            email={auth.email}
            password={auth.password}
            confirmPassword={auth.confirmPassword}
            currentUser={auth.currentUser}
            submitting={auth.submitting}
            authLoading={auth.authLoading}
            error={auth.error}
            isFirebaseConfigured={auth.isFirebaseConfigured}
            onEmailChange={auth.setEmail}
            onPasswordChange={auth.setPassword}
            onConfirmPasswordChange={auth.setConfirmPassword}
            onModeChange={auth.switchMode}
            onSubmit={auth.submit}
            onLogout={auth.logout}
          />

          <Card.Root bg="purple.950" borderColor="purple.700" borderWidth="1px">
            <Card.Body>
              <Text color="purple.100">
                El CRUD de tareas sigue visible abajo para no romper avance del
                laboratorio. En siguiente etapa conectaremos esta sesion con
                proteccion real de frontend.
              </Text>
            </Card.Body>
          </Card.Root>

          <TodoCrudWorkspace
            apiUrl={todoManager.apiUrl}
            todos={todoManager.todos}
            selectedId={todoManager.selectedId}
            selectedTodo={todoManager.selectedTodo}
            form={todoManager.form}
            loading={todoManager.loading}
            saving={todoManager.saving}
            error={todoManager.error}
            onReload={() => void todoManager.loadTodos()}
            onSelect={todoManager.handleSelect}
            onToggle={todoManager.handleToggle}
            onNewTodo={todoManager.handleNewTodo}
            onFieldChange={todoManager.updateField}
            onSave={todoManager.handleSave}
            onDelete={todoManager.handleDelete}
          />
        </Stack>
      </Box>
    </Box>
  )
}

export default App
```

### Paso 12 - Ejecutar el frontend

Desde `todo-frontend-react/`:

```bash
pnpm dev
```

### Qué deberías ver

Una interfaz con:

- Un encabezado de la etapa 3.
- Un panel de autenticación con Firebase.
- Un formulario de registro e inicio de sesión si Firebase ya está configurado.
- Un mensaje de configuración pendiente si todavía faltan variables de entorno.
- El CRUD anterior visible debajo, todavía sin protección.

### Resultado visual de la etapa

En esta etapa ya existe autenticación funcional en el frontend, pero el CRUD todavía no está protegido por sesión. Eso se resolverá en la siguiente etapa.

Cuando Firebase ya está configurado correctamente, la pantalla de autenticación debería verse así:

![Pantalla de sign in y sign up con Firebase ya configurado](images/14.png)

### Checkpoint de la etapa

Si puedes crear una cuenta en Firebase, iniciar sesión, cerrar sesión y seguir
viendo el CRUD sin romper la aplicación, entonces la etapa 3 quedó lista.

## Etapa 4 - Preparar el backend para verificar tokens de Firebase

### Objetivo

Permitir que `todo-backend` entienda y valide el ID token emitido por Firebase, sin proteger todavía las rutas de tareas.

### Resultado esperado

Al finalizar esta etapa, el backend podrá:

- Leer credenciales seguras de Firebase Admin desde variables de entorno.
- Validar un token Bearer enviado desde el frontend.
- Responder con datos del usuario autenticado en una ruta protegida de prueba.
- Mantener intactas las rutas actuales de `/api/todos`.

### Antes de empezar esta etapa: ¿por qué no basta con autenticar solo en el frontend?

Que el frontend sepa quién es el usuario no significa que el backend lo sepa.

Si el backend no verifica el token:

- Cualquier cliente podría llamar rutas sensibles.
- El servidor no sabría quién está haciendo la petición.
- No podríamos filtrar datos por usuario más adelante.

Por eso ahora agregamos una capa nueva: **Firebase Admin** en el backend.

### ¿Qué es Firebase Admin?

Es el SDK de servidor de Firebase. A diferencia del SDK del frontend, este sirve para operaciones seguras del lado del backend, como:

- Verificar tokens.
- Consultar usuarios.
- Trabajar con privilegios de servidor.

### Paso 1 - Instalar `firebase-admin`

Desde `todo-backend/`:

```bash
pnpm add firebase-admin
```

### Paso 2 - Preparar variables de entorno del backend

Crea un `.env.example` para que el alumno vea qué necesita configurar:

```bash
PORT=3001
MONGO_URI=
FIREBASE_PROJECT_ID=
FIREBASE_CLIENT_EMAIL=
FIREBASE_PRIVATE_KEY=
```

### Paso 3 - Obtener credenciales del servicio en Firebase

En Firebase Console:

1. Entra a tu proyecto.
2. Ve a **Project settings**.
3. Abre la pestaña **Service accounts**.
4. Haz clic en **Generate new private key**.
5. Descarga el archivo JSON.

La pantalla correcta dentro de Firebase se ve así:

![Sección Service accounts en Firebase para generar clave privada](images/15.png)

De ese archivo necesitarás:

- `project_id`
- `client_email`
- `private_key`

> Importante: este archivo es sensible. No debe subirse al repositorio.

### Paso 4 - Copiar credenciales al `.env` del backend

En tu archivo `.env` del backend agrega:

```bash
FIREBASE_PROJECT_ID=tu-project-id
FIREBASE_CLIENT_EMAIL=firebase-adminsdk-xxxxx@tu-proyecto.iam.gserviceaccount.com
FIREBASE_PRIVATE_KEY="-----BEGIN PRIVATE KEY-----\nTU_CLAVE\n-----END PRIVATE KEY-----\n"
```

#### ¿Por qué la clave privada lleva `\n`?

Porque en variables de entorno la clave viaja en una sola línea. Luego, en el backend, la convertimos otra vez al formato multilínea que Firebase Admin necesita.

### Paso 5 - Crear helper de Firebase Admin

Este archivo centraliza:

- Lectura de variables de entorno.
- Detección de configuración completa.
- Inicialización única de Firebase Admin.
- Acceso al módulo `auth()`.

Crea `src/lib/firebase-admin.js`:

```js
const admin = require('firebase-admin');

const firebaseAdminConfig = {
    projectId: process.env.FIREBASE_PROJECT_ID || '',
    clientEmail: process.env.FIREBASE_CLIENT_EMAIL || '',
    privateKey: process.env.FIREBASE_PRIVATE_KEY
        ? process.env.FIREBASE_PRIVATE_KEY.replace(/\\n/g, '\n')
        : '',
};

function isFirebaseAdminConfigured() {
    return Object.values(firebaseAdminConfig).every(Boolean);
}

function getFirebaseAdminApp() {
    if (!isFirebaseAdminConfigured()) {
        return null;
    }

    if (admin.apps.length > 0) {
        return admin.app();
    }

    return admin.initializeApp({
        credential: admin.credential.cert(firebaseAdminConfig),
    });
}

function getFirebaseAdminAuth() {
    const app = getFirebaseAdminApp();

    if (!app) {
        return null;
    }

    return admin.auth(app);
}

module.exports = {
    firebaseAdminConfig,
    isFirebaseAdminConfigured,
    getFirebaseAdminAuth,
};
```

### Paso 6 - Crear middleware de autenticación

#### ¿Qué es un middleware aquí?

Un middleware es una función que corre antes del handler final de una ruta.

En este caso, su trabajo es:

- Revisar el encabezado `Authorization`.
- Extraer el token Bearer.
- Pedirle a Firebase Admin que lo valide.
- Guardar usuario autenticado en `req.authUser`.

Crea `src/middleware/firebase-auth.middleware.js`:

```js
const {
    getFirebaseAdminAuth,
    isFirebaseAdminConfigured,
} = require('../lib/firebase-admin');

async function firebaseAuthMiddleware(req, reply) {
    if (!isFirebaseAdminConfigured()) {
        reply.code(500).send({
            message: 'Firebase Admin no esta configurado en el backend.',
        });
        return;
    }

    const authorizationHeader = req.headers.authorization;

    if (!authorizationHeader || !authorizationHeader.startsWith('Bearer ')) {
        reply.code(401).send({
            message: 'Debes enviar un token Bearer valido en Authorization.',
        });
        return;
    }

    const idToken = authorizationHeader.slice('Bearer '.length).trim();

    if (!idToken) {
        reply.code(401).send({
            message: 'El token Bearer esta vacio.',
        });
        return;
    }

    try {
        const firebaseAdminAuth = getFirebaseAdminAuth();
        const decodedToken = await firebaseAdminAuth.verifyIdToken(idToken);
        req.authUser = decodedToken;
    } catch (error) {
        req.log.error(error);
        reply.code(401).send({
            message: 'Token de Firebase invalido o expirado.',
        });
    }
}

module.exports = firebaseAuthMiddleware;
```

### Paso 7 - Crear ruta protegida de diagnóstico

Todavía no protegeremos `/api/todos`, porque hacerlo en este momento rompería
el frontend actual antes de tiempo.

En su lugar, crearemos una ruta de prueba:

- `GET /api/auth/session`

Si el token es válido, la ruta responde con el usuario actual.

Crea `src/controllers/auth.controller.js`:

```js
class AuthController {
    async getSession(req, reply) {
        reply.send({
            uid: req.authUser.uid,
            email: req.authUser.email || null,
            name: req.authUser.name || null,
            emailVerified: Boolean(req.authUser.email_verified),
        });
    }
}

module.exports = new AuthController();
```

Crea `src/routes/auth.routes.js`:

```js
const authController = require('../controllers/auth.controller');
const firebaseAuthMiddleware = require('../middleware/firebase-auth.middleware');

module.exports = async function (fastify) {
    fastify.get('/session', {
        preHandler: firebaseAuthMiddleware,
        handler: authController.getSession,
    });
};
```

### Paso 8 - Registrar la nueva ruta en el servidor

Actualiza `server.js`:

```js
require('dotenv').config();

const Fastify = require('fastify');
const mongoose = require('mongoose');
const cors = require('@fastify/cors');

const fastify = Fastify({ logger: true });

fastify.decorateRequest('authUser', null);

fastify.register(cors, {
  origin: '*',
  methods: '*'
});

mongoose.connect(process.env.MONGO_URI)
  .then(() => console.log('Conexión exitosa a MongoDB Atlas'))
  .catch(err => console.error('Error al conectar a BD:', err));

fastify.register(require('./src/routes/todo.routes'), { prefix: '/api/todos' });
fastify.register(require('./src/routes/auth.routes'), { prefix: '/api/auth' });

const start = async () => {
  try { await fastify.listen({ port: process.env.PORT || 3001, host: '0.0.0.0' }); }
  catch (err) { fastify.log.error(err); process.exit(1); }
};
start();
```

### Paso 9 - Probar la ruta protegida

Inicia el backend:

```bash
cd "/Users/rosa/Desktop/Lab 3/todo-backend"
node server.js
```

Sin token, la ruta debe responder `401`:

```bash
curl http://localhost:3001/api/auth/session
```

Con token válido, debe responder datos del usuario:

```bash
curl http://localhost:3001/api/auth/session \
  -H "Authorization: Bearer TU_ID_TOKEN"
```

### Qué deberías ver

En esta etapa todavía no cambia la interfaz de tareas. Por lo tanto, el
resultado visible se encuentra en la respuesta del backend:

- Sin token: error `401`.
- Con token válido: `uid`, `email`, `name` y `emailVerified`.

### Checkpoint de la etapa

Si `todo-backend` ya puede aceptar un token de Firebase y devolver los datos del usuario en `/api/auth/session`, el backend quedó listo para pasar a la etapa de todos por usuario.

## Etapa 5 - Proteger tareas y aislar datos por usuario

### Objetivo

Hacer que el CRUD de tareas deje de ser global y pase a trabajar con el usuario
autenticado en Firebase.

### Resultado esperado

Al finalizar esta etapa:

- El backend exigirá token en `/api/todos`.
- Cada tarea quedará guardada con `userId`.
- Cada usuario verá solo sus propias tareas.
- El frontend ocultará el CRUD hasta que exista una sesión activa.
- Cada petición del frontend enviará el token Bearer automáticamente.

### Antes de empezar esta etapa: ¿qué problema estamos resolviendo?

Hasta este punto teníamos dos piezas separadas:

- Firebase ya sabía quién era el usuario en el frontend.
- El backend ya podía validar un token en una ruta de prueba.

Pero todavía faltaba conectar ambas cosas con el módulo real de tareas.

Si no hacemos este paso:

- Todos los usuarios seguirán viendo la misma lista.
- El backend seguirá guardando datos sin propietario.
- Iniciar sesión no cambiará el comportamiento del CRUD.

Por eso, en esta etapa haremos tres cambios al mismo tiempo:

1. Protege rutas de tareas en backend.
2. Guarda `userId` en MongoDB.
3. Hace que React envíe el token de Firebase en cada request.

### Paso 1 - Agregar `userId` al modelo de MongoDB

Actualiza `src/models/todo.model.js`:

```js
const mongoose = require('mongoose');

const TodoSchema = new mongoose.Schema({
    userId: { type: String, required: true, index: true },
    title: { type: String, required: true },
    description: { type: String, default: '' },
    date: { type: String, default: '' },
    completed: { type: Boolean, default: false }
}, { timestamps: true });

module.exports = mongoose.model('Todo', TodoSchema);
```

#### ¿Por qué `userId` va en el modelo?

Porque ahora cada documento debe pertenecer a un usuario específico.

Eso permite:

- Saber quién creó cada tarea.
- Filtrar resultados por propietario.
- Evitar que un usuario modifique tareas ajenas.

### Paso 2 - Filtrar consultas en el repositorio

Actualiza `src/repositories/todo.repository.js`:

```js
const Todo = require('../models/todo.model');

class TodoRepository {
    async findAllByUser(userId) {
        return await Todo.find({ userId }).sort({ createdAt: -1 });
    }

    async create(data) {
        return await Todo.create(data);
    }

    async update(id, userId, data) {
        return await Todo.findOneAndUpdate(
            { _id: id, userId },
            data,
            { new: true, runValidators: true },
        );
    }

    async delete(id, userId) {
        return await Todo.findOneAndDelete({ _id: id, userId });
    }
}

module.exports = new TodoRepository();
```

#### ¿Qué cambia aquí?

Antes buscábamos las tareas de forma global.

A partir de este cambio:

- `findAllByUser(userId)` solo devuelve tareas del usuario autenticado.
- `update` y `delete` usan `_id` **y** `userId`.

Eso significa que aunque alguien adivine el ID de una tarea, no podrá modificarla si no le pertenece.

### Paso 3 - Pasar `uid` desde la capa de servicio

Actualiza `src/services/todo.service.js`:

```js
const todoRepository = require('../repositories/todo.repository');

function buildError(message, statusCode) {
    const error = new Error(message);
    error.statusCode = statusCode;
    return error;
}

class TodoService {
    async getAllTodos(userId) {
        return await todoRepository.findAllByUser(userId);
    }

    async createTodo(userId, data) {
        if (!data.title || !data.title.trim()) {
            throw buildError('El título de la tarea es obligatorio.', 400);
        }

        return await todoRepository.create({
            ...data,
            userId,
            title: data.title.trim(),
        });
    }

    async updateTodo(userId, id, data) {
        if (!data.title || !data.title.trim()) {
            throw buildError('El título de la tarea es obligatorio.', 400);
        }

        const updatedTodo = await todoRepository.update(id, userId, {
            ...data,
            title: data.title.trim(),
        });

        if (!updatedTodo) {
            throw buildError('No se encontró la tarea solicitada para este usuario.', 404);
        }

        return updatedTodo;
    }

    async deleteTodo(userId, id) {
        const deletedTodo = await todoRepository.delete(id, userId);

        if (!deletedTodo) {
            throw buildError('No se encontró la tarea solicitada para este usuario.', 404);
        }

        return deletedTodo;
    }
}

module.exports = new TodoService();
```

#### Idea importante: el frontend no decide el `userId`

Observa que el servicio recibe `userId` a partir de la sesión autenticada del
backend.

Eso es importante porque:

- El cliente no debe poder elegir el dueño de la tarea.
- El backend usa `req.authUser.uid`, ya validado por Firebase Admin.
- Así evitamos que alguien cree datos “en nombre de otro”.

### Paso 4 - Usar `req.authUser.uid` en el controlador

Actualiza `src/controllers/todo.controller.js`:

```js
const todoService = require('../services/todo.service');

class TodoController {
    async getAll(req, reply) {
        try {
            reply.send(await todoService.getAllTodos(req.authUser.uid));
        } catch (error) {
            reply.code(error.statusCode || 500).send({ message: error.message });
        }
    }

    async create(req, reply) {
        try {
            reply.code(201).send(await todoService.createTodo(req.authUser.uid, req.body));
        } catch (error) {
            reply.code(error.statusCode || 500).send({ message: error.message });
        }
    }

    async update(req, reply) {
        try {
            reply.send(await todoService.updateTodo(req.authUser.uid, req.params.id, req.body));
        } catch (error) {
            reply.code(error.statusCode || 500).send({ message: error.message });
        }
    }

    async delete(req, reply) {
        try {
            await todoService.deleteTodo(req.authUser.uid, req.params.id);
            reply.code(204).send();
        } catch (error) {
            reply.code(error.statusCode || 500).send({ message: error.message });
        }
    }
}

module.exports = new TodoController();
```

#### ¿Qué hace ahora el controlador?

El controlador toma el `uid` que dejó listo el middleware y lo pasa a todas las
operaciones del CRUD.

En otras palabras:

- El middleware autentica.
- El controlador toma identidad ya validada.
- El servicio aplica reglas de negocio.
- El repositorio filtra por usuario.

### Paso 5 - Proteger todas las rutas de `/api/todos`

Actualiza `src/routes/todo.routes.js`:

```js
const todoController = require('../controllers/todo.controller');
const firebaseAuthMiddleware = require('../middleware/firebase-auth.middleware');

module.exports = async function (fastify) {
    fastify.get('/', {
        preHandler: firebaseAuthMiddleware,
        handler: todoController.getAll,
    });
    fastify.post('/', {
        preHandler: firebaseAuthMiddleware,
        handler: todoController.create,
    });
    fastify.put('/:id', {
        preHandler: firebaseAuthMiddleware,
        handler: todoController.update,
    });
    fastify.delete('/:id', {
        preHandler: firebaseAuthMiddleware,
        handler: todoController.delete,
    });
}
```

#### ¿Qué significa `preHandler` aquí?

Significa que **antes** de entrar al controlador, Fastify ejecuta el middleware.

Si el token falla:

- La petición termina con `401`.
- El controlador ni siquiera se ejecuta.

Si el token es válido:

- `req.authUser` queda disponible.
- El CRUD continúa normalmente.

### Paso 6 - Enviar token Firebase desde React

Ahora el frontend debe mandar el token en cada request.

Actualiza `src/lib/todo-api.ts`:

```ts
import type { Todo, TodoPayload } from '../types/todo'
import { firebaseAuth } from './firebase'

const API_URL =
  import.meta.env.VITE_API_URL?.trim() || 'http://localhost:3001/api/todos'

async function request<T>(input: string, init?: RequestInit): Promise<T> {
  const hasBody = init?.body !== undefined && init?.body !== null
  const currentUser = firebaseAuth?.currentUser ?? null
  const idToken = currentUser ? await currentUser.getIdToken() : null

  const response = await fetch(input, {
    headers: {
      ...(idToken ? { Authorization: `Bearer ${idToken}` } : {}),
      ...(hasBody ? { 'Content-Type': 'application/json' } : {}),
      ...(init?.headers ?? {}),
    },
    ...init,
  })

  if (!response.ok) {
    let message = `Backend respondió con estado ${response.status}`

    try {
      const errorData = (await response.json()) as { message?: string }
      if (errorData.message) {
        message = errorData.message
      }
    } catch {
      // Si no viene JSON, mantenemos mensaje genérico.
    }

    throw new Error(message)
  }

  if (response.status === 204) {
    return undefined as T
  }

  return (await response.json()) as T
}

export async function getTodos(): Promise<Todo[]> {
  return request<Todo[]>(API_URL)
}

export async function createTodo(payload: TodoPayload): Promise<Todo> {
  return request<Todo>(API_URL, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateTodo(id: string, payload: TodoPayload): Promise<Todo> {
  return request<Todo>(`${API_URL}/${id}`, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteTodo(id: string): Promise<void> {
  return request<void>(`${API_URL}/${id}`, {
    method: 'DELETE',
  })
}

export { API_URL }
```

#### Idea clave de esta parte

El token ya no se copia de forma manual.

React toma el usuario activo desde Firebase y hace:

- `currentUser.getIdToken()`
- Construye `Authorization: Bearer ...`
- Envía encabezado en cada llamada al backend

### Paso 7 - Evitar que el CRUD cargue sin sesión

Como `/api/todos` ahora está protegida, el frontend no debe seguir intentando consultar tareas si no hay usuario autenticado.

Actualiza `src/hooks/use-todo-manager.ts`:

```ts
import { useCallback, useEffect, useMemo, useState } from 'react'
import { API_URL, createTodo, deleteTodo, getTodos, updateTodo } from '../lib/todo-api'
import type { Todo, TodoPayload } from '../types/todo'

export const emptyTodoForm: TodoPayload = {
  title: '',
  description: '',
  date: '',
  completed: false,
}

interface UseTodoManagerOptions {
  enabled: boolean
}

export function useTodoManager({ enabled }: UseTodoManagerOptions) {
  const [todos, setTodos] = useState<Todo[]>([])
  const [selectedId, setSelectedId] = useState<string | null>(null)
  const [form, setForm] = useState<TodoPayload>(emptyTodoForm)
  const [loading, setLoading] = useState(true)
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const selectedTodo = useMemo(
    () => todos.find((todo) => todo._id === selectedId) ?? null,
    [selectedId, todos],
  )

  const loadTodos = useCallback(async () => {
    if (!enabled) {
      setTodos([])
      setSelectedId(null)
      setForm(emptyTodoForm)
      setLoading(false)
      setError(null)
      return
    }

    try {
      setLoading(true)
      setError(null)
      const data = await getTodos()
      setTodos(data)

      if (!selectedId) return

      const currentTodo = data.find((todo) => todo._id === selectedId)

      if (!currentTodo) {
        setSelectedId(null)
        setForm(emptyTodoForm)
        return
      }

      setForm({
        title: currentTodo.title,
        description: currentTodo.description ?? '',
        date: currentTodo.date ?? '',
        completed: currentTodo.completed,
      })
    } catch (loadError) {
      setError(
        loadError instanceof Error
          ? `${loadError.message}. Verifica que todo-backend esté corriendo en ${API_URL}.`
          : 'No se pudo conectar con el backend.',
      )
    } finally {
      setLoading(false)
    }
  }, [enabled, selectedId])

  useEffect(() => {
    void Promise.resolve().then(loadTodos)
  }, [loadTodos])

  // El resto del hook se mantiene igual.
}
```

#### ¿Qué acabamos de hacer?

En otras palabras, convertimos el hook en un módulo que depende de una
condición externa.

Esa condición es:

- `enabled = true` cuando Firebase está configurado, la sesión ya cargó y existe usuario.
- `enabled = false` cuando todavía no hay login.

### Paso 8 - Ocultar el panel de tareas hasta que exista sesión

Actualiza `src/App.tsx`:

```tsx
import { Box, Card, Stack, Text } from '@chakra-ui/react'
import { FirebaseAuthPanel } from './components/auth/firebase-auth-panel'
import { FirebaseStageHeader } from './components/auth/firebase-stage-header'
import { TodoCrudWorkspace } from './components/todos/todo-crud-workspace'
import { useFirebaseAuth } from './hooks/use-firebase-auth'
import { useTodoManager } from './hooks/use-todo-manager'

function App() {
  const auth = useFirebaseAuth()
  const isTodoAccessEnabled =
    auth.isFirebaseConfigured && !auth.authLoading && Boolean(auth.currentUser)
  const todoManager = useTodoManager({ enabled: isTodoAccessEnabled })

  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="7xl" mx="auto" px={{ base: 5, md: 8 }} py={{ base: 8, md: 10 }}>
        <Stack gap={8}>
          <FirebaseStageHeader />

          <FirebaseAuthPanel
            mode={auth.mode}
            email={auth.email}
            password={auth.password}
            confirmPassword={auth.confirmPassword}
            currentUser={auth.currentUser}
            submitting={auth.submitting}
            authLoading={auth.authLoading}
            error={auth.error}
            isFirebaseConfigured={auth.isFirebaseConfigured}
            onEmailChange={auth.setEmail}
            onPasswordChange={auth.setPassword}
            onConfirmPasswordChange={auth.setConfirmPassword}
            onModeChange={auth.switchMode}
            onSubmit={auth.submit}
            onLogout={auth.logout}
          />

          {!auth.isFirebaseConfigured ? (
            <Card.Root bg="purple.950" borderColor="purple.700" borderWidth="1px">
              <Card.Body>
                <Text color="purple.100">
                  El panel de tareas ahora depende de autenticación real. Primero
                  completa variables de Firebase para desbloquearlo.
                </Text>
              </Card.Body>
            </Card.Root>
          ) : auth.authLoading ? null : !auth.currentUser ? (
            <Card.Root bg="orange.950" borderColor="orange.700" borderWidth="1px">
              <Card.Body gap={2}>
                <Text color="orange.100" fontWeight="bold">
                  Inicia sesión para ver tus tareas.
                </Text>
                <Text color="orange.200">
                  Desde esta etapa el backend exige token Bearer y cada usuario
                  solo ve sus propios registros.
                </Text>
              </Card.Body>
            </Card.Root>
          ) : (
            <>
              <Card.Root bg="purple.950" borderColor="purple.700" borderWidth="1px">
                <Card.Body>
                  <Text color="purple.100">
                    CRUD protegido activo. Todo request lleva token Firebase y el
                    backend filtra tareas por `uid`.
                  </Text>
                </Card.Body>
              </Card.Root>

              <TodoCrudWorkspace
                apiUrl={todoManager.apiUrl}
                todos={todoManager.todos}
                selectedId={todoManager.selectedId}
                selectedTodo={todoManager.selectedTodo}
                form={todoManager.form}
                loading={todoManager.loading}
                saving={todoManager.saving}
                error={todoManager.error}
                onReload={() => void todoManager.loadTodos()}
                onSelect={todoManager.handleSelect}
                onToggle={todoManager.handleToggle}
                onNewTodo={todoManager.handleNewTodo}
                onFieldChange={todoManager.updateField}
                onSave={todoManager.handleSave}
                onDelete={todoManager.handleDelete}
              />
            </>
          )}
        </Stack>
      </Box>
    </Box>
  )
}

export default App
```

Cuando la app llegue al estado "sin sesión", deberías ver algo como esto:

![Aplicación protegida mostrando formulario de autenticación y mensaje para iniciar sesión antes de ver tareas](images/16.png)

### Paso 9 - Actualizar mensaje visual de sesión activa

Dentro de `src/components/auth/firebase-auth-panel.tsx`, cambia el mensaje de sesión exitosa por este:

```tsx
<Text color="green.100">
  Esta sesion ya queda lista para consultar, crear, editar y
  eliminar solamente tus propias tareas.
</Text>
```

Ese cambio deja claro que, a partir de aquí, la autenticación ya no es
decorativa: realmente controla el acceso al CRUD.

### ¿Qué pasa con las tareas viejas que ya existían en MongoDB?

Conviene explicarlo con claridad durante la clase.

Las tareas creadas antes de esta etapa no tenían `userId`.

Por eso:

- No aparecerán al consultar con rutas filtradas por usuario.
- Las nuevas tareas sí quedarán asociadas al `uid` correcto.

Eso no es un error; es la consecuencia natural del cambio de modelo.

### Cómo probar esta etapa

1. Inicia `todo-backend`.
2. Inicia `todo-frontend-react`.
3. Abre la app sin sesión.
4. Verifica que el panel de tareas ya no aparece y que ahora ves mensaje para iniciar sesión.
5. Crea una cuenta o entra con una cuenta existente.
6. Crea una tarea.
7. Cierra sesión.
8. Inicia con otra cuenta distinta.
9. Verifica que la lista esté vacía o muestre solo tareas de esa segunda cuenta.

Si vuelves a entrar con la primera cuenta, deberían verse únicamente las tareas creadas con esa cuenta.

En la siguiente captura puedes ver un primer ejemplo: el usuario A autenticado
con su propia lista visible.

![Usuario autenticado viendo solamente sus tareas en el CRUD protegido](images/17.png)

En esta segunda captura se observa otra cuenta autenticada con una lista
diferente.

![Segundo usuario autenticado viendo su propia lista aislada de tareas](images/18.png)

### Resultado visual de la etapa

En esta etapa deberías poder observar tres estados claros:

1. **Sin variables de Firebase.** La app muestra aviso de configuración pendiente y no desbloquea tareas.
2. **Sin sesión iniciada.** La app muestra formulario de autenticación y una tarjeta indicando que debes iniciar sesión para ver tus tareas.
3. **Con sesión iniciada.** La app muestra el panel de autenticación en estado activo y debajo aparece el CRUD protegido.

### Checkpoint de la etapa

Si el usuario debe iniciar sesión para ver el CRUD y, además, cada cuenta
termina viendo solo sus propias tareas, entonces ya completaste la integración
principal entre Firebase Authentication, React y `todo-backend`.

## Etapa 6 - Separar autenticación y tareas en rutas distintas

### Objetivo

Separar la autenticación y el CRUD en rutas diferentes para poder probar, de
manera explícita:

- Rutas públicas.
- Rutas protegidas.
- Redirección automática.
- Retorno a la ruta solicitada después del login.

### Resultado esperado

Al finalizar esta etapa:

- `/auth` será la pantalla pública de autenticación.
- `/todos` será una ruta protegida.
- Si intentas entrar a `/todos` sin sesión, React Router te mandará a `/auth`.
- Si inicias sesión correctamente, volverás a `/todos`.
- Si cierras sesión desde `/todos`, la app te redirigirá otra vez a `/auth`.

### Antes de empezar esta etapa: ¿por qué no basta con ocultar componentes?

Hasta este punto ya protegimos el backend y filtramos tareas por usuario; sin
embargo, la navegación todavía no estaba organizada como una aplicación real.

Si todo vive en la misma página:

- Es difícil demostrar qué partes son públicas y cuáles privadas.
- No podemos probar redirecciones reales.
- El alumno no practica routing, que es parte normal de una SPA con React.

Por esa razón, ahora agregaremos `react-router-dom`.

### Paso 1 - Instalar React Router

Desde `todo-frontend-react/` ejecuta:

```bash
pnpm add react-router-dom
```

### ¿Qué aporta React Router?

React Router permite que una SPA tenga múltiples vistas sin recargar el navegador.

En esta etapa usaremos cuatro piezas importantes:

- `BrowserRouter` para habilitar navegación basada en URL.
- `Routes` y `Route` para definir qué componente corresponde a cada ruta.
- `Navigate` para redirecciones.
- `Outlet` para renderizar rutas hijas dentro de un guard.

### Paso 2 - Envolver la app con `BrowserRouter`

Actualiza `src/main.tsx`:

```tsx
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { ChakraProvider, defaultSystem } from '@chakra-ui/react'
import { BrowserRouter } from 'react-router-dom'
import './index.css'
import App from './App.tsx'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <ChakraProvider value={defaultSystem}>
      <BrowserRouter>
        <App />
      </BrowserRouter>
    </ChakraProvider>
  </StrictMode>,
)
```

#### ¿Por qué `BrowserRouter` va en `main.tsx`?

Porque es el punto más alto del árbol visual. De ese modo, todas las pantallas
y todos los guards tienen acceso al sistema de navegación.

### Paso 3 - Crear un spinner de pantalla completa

Cuando Firebase está restaurando la sesión, todavía no sabemos si el usuario está autenticado.

En lugar de renderizar una ruta equivocada por unos milisegundos, mostraremos
una pantalla intermedia.

Crea `src/components/routes/full-page-spinner.tsx`:

```tsx
import { Box, Spinner, Stack, Text } from '@chakra-ui/react'

interface FullPageSpinnerProps {
  label: string
}

export function FullPageSpinner({ label }: FullPageSpinnerProps) {
  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Stack minH="100vh" align="center" justify="center" gap={4}>
        <Spinner size="xl" color="blue.300" />
        <Text color="gray.300">{label}</Text>
      </Stack>
    </Box>
  )
}
```

### Paso 4 - Crear guard para rutas privadas

Un guard es un componente que decide si una ruta puede renderizarse o si debe redirigir.

Crea `src/components/routes/protected-route.tsx`:

```tsx
import type { User } from 'firebase/auth'
import { Navigate, Outlet, useLocation } from 'react-router-dom'

interface ProtectedRouteProps {
  currentUser: User | null
}

export function ProtectedRoute({ currentUser }: ProtectedRouteProps) {
  const location = useLocation()

  if (!currentUser) {
    return (
      <Navigate
        to="/auth"
        replace
        state={{ from: `${location.pathname}${location.search}` }}
      />
    )
  }

  return <Outlet />
}
```

#### ¿Qué hace `Outlet` aquí?

`Outlet` es el lugar donde React Router renderiza la ruta hija si el guard permite el acceso.

En este caso:

- Si hay sesión, aparece página `/todos`.
- Si no hay sesión, el usuario es enviado a `/auth`.

#### ¿Por qué guardamos `from`?

Porque queremos recordar cuál fue la ruta original que el usuario intentó abrir.

Así, después del login, podremos devolverlo a ese destino.

### Paso 5 - Crear guard para rutas públicas exclusivas

Ahora necesitamos el comportamiento inverso: si el usuario ya tiene sesión, no
debería permanecer en `/auth`.

Crea `src/components/routes/public-only-route.tsx`:

```tsx
import type { User } from 'firebase/auth'
import { Navigate, Outlet, useLocation } from 'react-router-dom'

interface PublicOnlyRouteProps {
  currentUser: User | null
}

function getRedirectTarget(state: unknown) {
  if (
    state &&
    typeof state === 'object' &&
    'from' in state &&
    typeof state.from === 'string' &&
    state.from.startsWith('/')
  ) {
    return state.from
  }

  return '/todos'
}

export function PublicOnlyRoute({ currentUser }: PublicOnlyRouteProps) {
  const location = useLocation()

  if (currentUser) {
    return <Navigate to={getRedirectTarget(location.state)} replace />
  }

  return <Outlet />
}
```

### Paso 6 - Exportar tipos de controladores de hooks

Como ahora pasaremos el resultado de los hooks a páginas separadas, conviene
exportar también sus tipos.

Agrega al final de `src/hooks/use-firebase-auth.ts`:

```ts
export type FirebaseAuthController = ReturnType<typeof useFirebaseAuth>
```

Agrega al final de `src/hooks/use-todo-manager.ts`:

```ts
export type TodoManagerController = ReturnType<typeof useTodoManager>
```

### Paso 7 - Crear pantalla pública `/auth`

Crea `src/pages/auth-page.tsx`:

```tsx
import { Badge, Box, Card, Stack, Text } from '@chakra-ui/react'
import { FirebaseAuthPanel } from '../components/auth/firebase-auth-panel'
import type { FirebaseAuthController } from '../hooks/use-firebase-auth'

interface AuthPageProps {
  auth: FirebaseAuthController
}

export function AuthPage({ auth }: AuthPageProps) {
  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="5xl" mx="auto" px={{ base: 5, md: 8 }} py={{ base: 8, md: 10 }}>
        <Stack gap={8}>
          <Stack gap={4}>
            <Badge
              alignSelf="flex-start"
              colorPalette="blue"
              variant="solid"
              px="3"
              py="1"
              rounded="full"
            >
              Etapa 6 - Rutas publicas y protegidas
            </Badge>

            <Stack gap={3} maxW="4xl">
              <Text fontSize={{ base: '4xl', md: '5xl' }} fontWeight="bold" lineHeight="1.1">
                Separando autenticacion y CRUD en rutas distintas
              </Text>
              <Text fontSize={{ base: 'lg', md: 'xl' }} color="gray.300">
                `/auth` queda como ruta publica. Si el usuario intenta entrar a
                `/todos` sin sesion, router lo redirige aqui.
              </Text>
            </Stack>
          </Stack>

          <Card.Root bg="purple.950" borderColor="purple.700" borderWidth="1px">
            <Card.Body gap={2}>
              <Text color="purple.100" fontWeight="bold">
                Ruta publica: `/auth`
              </Text>
              <Text color="purple.200">
                Cuando inicies sesion correctamente, app te enviara a ruta
                protegida. Si llegaste aqui por redirect, volveras automaticamente
                a pantalla que intentabas abrir.
              </Text>
            </Card.Body>
          </Card.Root>

          <FirebaseAuthPanel
            mode={auth.mode}
            email={auth.email}
            password={auth.password}
            confirmPassword={auth.confirmPassword}
            currentUser={auth.currentUser}
            submitting={auth.submitting}
            authLoading={auth.authLoading}
            error={auth.error}
            isFirebaseConfigured={auth.isFirebaseConfigured}
            onEmailChange={auth.setEmail}
            onPasswordChange={auth.setPassword}
            onConfirmPasswordChange={auth.setConfirmPassword}
            onModeChange={auth.switchMode}
            onSubmit={auth.submit}
            onLogout={auth.logout}
          />
        </Stack>
      </Box>
    </Box>
  )
}
```

Resultado visual de la ruta pública:

![Pantalla pública de autenticación en la ruta /auth](images/19.png)

### Paso 8 - Crear pantalla protegida `/todos`

Crea `src/pages/todos-page.tsx`:

```tsx
import { Badge, Box, Button, Card, Flex, Stack, Text } from '@chakra-ui/react'
import { TodoCrudWorkspace } from '../components/todos/todo-crud-workspace'
import type { FirebaseAuthController } from '../hooks/use-firebase-auth'
import type { TodoManagerController } from '../hooks/use-todo-manager'

interface TodosPageProps {
  auth: FirebaseAuthController
  todoManager: TodoManagerController
}

export function TodosPage({ auth, todoManager }: TodosPageProps) {
  return (
    <Box minH="100vh" bg="gray.950" color="white">
      <Box maxW="7xl" mx="auto" px={{ base: 5, md: 8 }} py={{ base: 8, md: 10 }}>
        <Stack gap={8}>
          <Stack gap={4}>
            <Badge
              alignSelf="flex-start"
              colorPalette="green"
              variant="solid"
              px="3"
              py="1"
              rounded="full"
            >
              Etapa 6 - Rutas publicas y protegidas
            </Badge>

            <Stack gap={3} maxW="5xl">
              <Text fontSize={{ base: '4xl', md: '5xl' }} fontWeight="bold" lineHeight="1.1">
                CRUD protegido en `/todos`
              </Text>
              <Text fontSize={{ base: 'lg', md: 'xl' }} color="gray.300">
                Esta ruta solo se renderiza si Firebase ya tiene usuario activo.
                Si la sesion cae o cierras sesion, router te devuelve a `/auth`.
              </Text>
            </Stack>
          </Stack>

          <Card.Root bg="purple.950" borderColor="purple.700" borderWidth="1px">
            <Card.Body gap={4}>
              <Flex justify="space-between" align={{ base: 'start', md: 'center' }} gap={4} wrap="wrap">
                <Stack gap={1}>
                  <Text color="purple.100" fontWeight="bold">
                    Ruta protegida activa
                  </Text>
                  <Text color="purple.200">
                    Sesion actual: {auth.currentUser?.email ?? 'Sin correo disponible'}.
                  </Text>
                </Stack>

                <Button
                  colorPalette="red"
                  variant="subtle"
                  onClick={() => void auth.logout()}
                  loading={auth.submitting}
                >
                  Cerrar sesion
                </Button>
              </Flex>

              <Text color="purple.200">
                Cada request del CRUD viaja con token Bearer y backend filtra
                tareas por `uid`.
              </Text>
            </Card.Body>
          </Card.Root>

          <TodoCrudWorkspace
            apiUrl={todoManager.apiUrl}
            todos={todoManager.todos}
            selectedId={todoManager.selectedId}
            selectedTodo={todoManager.selectedTodo}
            form={todoManager.form}
            loading={todoManager.loading}
            saving={todoManager.saving}
            error={todoManager.error}
            onReload={() => void todoManager.loadTodos()}
            onSelect={todoManager.handleSelect}
            onToggle={todoManager.handleToggle}
            onNewTodo={todoManager.handleNewTodo}
            onFieldChange={todoManager.updateField}
            onSave={todoManager.handleSave}
            onDelete={todoManager.handleDelete}
          />
        </Stack>
      </Box>
    </Box>
  )
}
```

Resultado visual de la ruta protegida:

![Pantalla protegida del CRUD en la ruta /todos](images/20.png)

### Paso 9 - Reorganizar `App.tsx` como router principal

Actualiza `src/App.tsx`:

```tsx
import { Navigate, Route, Routes } from 'react-router-dom'
import { FullPageSpinner } from './components/routes/full-page-spinner'
import { ProtectedRoute } from './components/routes/protected-route'
import { PublicOnlyRoute } from './components/routes/public-only-route'
import { useFirebaseAuth } from './hooks/use-firebase-auth'
import { useTodoManager } from './hooks/use-todo-manager'
import { AuthPage } from './pages/auth-page'
import { TodosPage } from './pages/todos-page'

function App() {
  const auth = useFirebaseAuth()
  const isTodoAccessEnabled =
    auth.isFirebaseConfigured && !auth.authLoading && Boolean(auth.currentUser)
  const todoManager = useTodoManager({ enabled: isTodoAccessEnabled })

  if (auth.authLoading) {
    return <FullPageSpinner label="Recuperando sesion de Firebase..." />
  }

  return (
    <Routes>
      <Route
        path="/"
        element={<Navigate to={auth.currentUser ? '/todos' : '/auth'} replace />}
      />

      <Route element={<PublicOnlyRoute currentUser={auth.currentUser} />}>
        <Route path="/auth" element={<AuthPage auth={auth} />} />
      </Route>

      <Route element={<ProtectedRoute currentUser={auth.currentUser} />}>
        <Route
          path="/todos"
          element={<TodosPage auth={auth} todoManager={todoManager} />}
        />
      </Route>

      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  )
}

export default App
```

#### ¿Qué hace ahora `App.tsx`?

En esta versión, `App.tsx` se convirtió en el orquestador de la navegación.

Sus responsabilidades principales ahora son:

- Recuperar estado de sesión.
- Decidir si el CRUD puede consultar backend.
- Registrar rutas públicas y privadas.
- Redirigir URL desconocidas al flujo principal.

### Paso 10 - Probar redirecciones manualmente

Haz estas pruebas en navegador:

1. Abre `http://localhost:5173/todos` sin haber iniciado sesión.
2. Verifica que app te envía a `http://localhost:5173/auth`.
3. Inicia sesión.
4. Verifica que terminas en `/todos`.
5. Desde `/todos`, haz clic en **Cerrar sesión**.
6. Verifica que vuelves automáticamente a `/auth`.
7. Escribe una ruta inexistente como `/cualquier-cosa`.
8. Verifica que app te devuelve al flujo principal.

### Resultado visual esperado

A partir de esta etapa, el laboratorio ya debe comportarse como una aplicación
con navegación real:

1. **Ruta pública `/auth`.** Allí vive formulario de registro e inicio de sesión.
2. **Ruta protegida `/todos`.** Solo aparece con sesión activa.
3. **Redirect automático.** El usuario no autenticado no puede quedarse en `/todos`.
4. **Logout con navegación.** Al cerrar sesión, desaparece el CRUD y la URL vuelve a `/auth`.

### Checkpoint de la etapa

Si puedes entrar directamente a `/auth`, ser redirigido desde `/todos` cuando
no hay sesión, volver a `/todos` después del login y regresar a `/auth` al
cerrar sesión, entonces ya implementaste navegación pública y privada con
redirección real sobre Firebase Authentication.
