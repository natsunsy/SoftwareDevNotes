# Guía de Integración GitHub + Jira (Scrum & GitFlow)

Esta guía es un tutorial detallado para configurar un entorno de desarrollo profesional. Sigue cada paso y utiliza las capturas de pantalla como referencia para asegurar que tu integración sea exitosa.

---

## Fase 1: Preparación del Entorno en GitHub

### Paso 1: Creación de la Organización
En lugar de repositorios personales, usaremos una **Organization** para el trabajo grupal. 
1.  Ve a tu perfil de GitHub > **Organizations** > **New organization**.
2.  Elige el plan **Free**.
3.  Configura el nombre (ej. `DSW-20261`) y el correo de contacto.

![Configuración inicial de la Organización](screenshots/01_github_org_setup.png)

### Paso 2: Verificación de Seguridad
GitHub solicitará una verificación (Captcha) para confirmar que eres humano. Complétalo para activar la organización.

![Verificación Captcha](screenshots/02_github_org_captcha.png)

### Paso 3: Dashboard de la Organización
Una vez creada, llegarás al listado de tu nueva organización. Desde aquí podrás invitar a tus compañeros en la pestaña **People**.

![Dashboard de la Organización](screenshots/03_github_org_done.png)

### Paso 4: Creación del Repositorio Grupal
Dentro de la organización, crea el repositorio principal. Asegúrate de:
*   Ponerle un nombre descriptivo: `todo-app-scrum`.
*   Marcarlo como **Public**.
*   Añadir un archivo **README**.

![Repositorio Inicializado](screenshots/04_github_repo_done.png)

---

## Fase 2: Configuración de Jira Software

### Paso 5: Creación del Proyecto Scrum
1.  En Jira, crea un nuevo Space de **Software Engineering DSW-20261**.
2.  Selecciona la plantilla **Scrum**.
3.  (Opcional pero Recomendado): Cambia la **Key** del proyecto a `DSW` en la configuración de detalles para que tus tareas tengan identificadores como `DSW-1`.

![Tablero Scrum Inicial](screenshots/05_jira_initial_board.png)

### Paso 6: Instalación del App de GitHub
Navega al **Marketplace** de Jira, busca e instala **"GitHub for Jira"**. Atlassian te confirmará la instalación exitosa.

![App Conectada en Jira](screenshots/06_jira_app_connected.png)

### Paso 7: Configuración de la Conexión
Vincula tu organización de GitHub con Jira. Deberás autorizar el acceso y seleccionar la organización `DSW-20261`.

![Vista de Integración de Código](screenshots/07_jira_code_integration_view.png)

### Paso 8: Confirmación de Sincronización
Verifica que el repositorio `todo-app-scrum` aparezca con el estado **FINISHED** o un check verde. Esto indica que Jira ya puede "leer" lo que pasa en GitHub.

![Repositorio Sincronizado](screenshots/08_jira_repo_sync_finished.png)

---

## Fase 3: Flujo de Desarrollo (GitFlow)

### Paso 9: Creación de Ramas desde Jira
Al trabajar en un ticket (ej. `DSW-6`), usa el botón **Create branch**. Jira sugerirá un nombre estándar.

> [!IMPORTANT]
> **Ajuste GitFlow**: Debes editar el nombre manualmente para añadir el prefijo `feature/`, `bugfix/` o `hotfix/`.

![Ajuste Manual de Rama para GitFlow](screenshots/09_gitflow_branch_manual_prefix.png)

### Paso 10: Trazabilidad en el Ticket
Una vez creada la rama y realizados los commits (incluyendo la key `DSW-6` en el mensaje), el panel de Jira mostrará los datos sincronizados en tiempo real.

![Panel de Desarrollo con Datos Reales](screenshots/10_jira_issue_dev_data.png)

---

## Fase 4: Automatización y Cierre

### Paso 11: Creación del Pull Request (PR)
En GitHub, abre un PR para integrar tu rama `feature/*` a `main`. Menciona el ticket con `Fixes DSW-6`.

![Pull Request Vinculado](screenshots/11_github_pull_request_link.png)

### Paso 12: Configuración de la Regla de Automatización
En Jira, ve a **Automation** y crea una regla para que cuando un **Pull Request se fusione (Merged)**, el estado de la tarea pase automáticamente a **DONE**.

![Configuración de la Regla de Cierre](screenshots/12_jira_automation_rule_setup.png)

### Paso 13: Tablero Actualizado
Al hacer el Merge en GitHub, notarás que en el tablero de Jira el ticket se mueve solo a la columna final.

![Ticket Sincronizado en DONE](screenshots/13_jira_board_done_sync.png)

### Paso 14: Auditoría de Historial
Si revisas el **History** de la tarea, verás el log indicando que la automatización realizó el movimiento.

![Log de Actividad de Automatización](screenshots/14_jira_automation_audit_log.png)

---

## Conclusión
Siguiendo estos pasos, has garantizado el flujo de vida del software más utilizado en la industria: **Requerimiento en Jira -> Rama en GitHub -> Pull Request de Revisión -> Cierre Automático.**
