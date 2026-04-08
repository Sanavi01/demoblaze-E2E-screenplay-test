# Automatización E2E Demoblaze con Screenplay

Proyecto de automatización end-to-end para la tienda Demoblaze, construido con el patrón Screenplay para modelar el flujo de compra de dos productos, completar el formulario de pago y validar el mensaje final de confirmación.

## Cómo está hecho

- **Lenguaje:** Java
- **Ejecución:** Gradle
- **Framework de pruebas:** Cucumber + Serenity BDD + JUnit Platform
- **Patrón de diseño:** Screenplay

La solución se organizó por capas para mantener la mantenibilidad y la lectura del flujo:

- `ui`: `Target` por página o sección de la interfaz.
- `tasks`: acciones de negocio con Screenplay.
- `questions`: validaciones del estado de la aplicación.
- `stepdefinitions`: enlace entre el feature y la automatización.
- `hooks`: apertura del navegador.
- `runners`: ejecución del feature con Serenity.
- `util`: constantes del proyecto.

## Cómo correr las pruebas

Desde la raíz del proyecto ejecuta:

```powershell
.\gradlew clean test aggregate
```

El reporte de Serenity se genera después de la ejecución.

## Evidencia

### 1. Escenario y ejemplos

![Escenario y ejemplos](evidence/Serenity-1.png)

### 2. Resumen de ejecución

![Resumen de ejecución](evidence/Serenity-2.png)

### 3. Detalle de pasos

![Detalle de pasos](evidence/Serenity-3.png)
