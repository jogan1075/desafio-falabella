# Ejercicio Técnico – Android (Kotlin + Jetpack Compose)

## Descripción
Este ejercicio tiene como objetivo evaluar conocimientos en desarrollo Android moderno, incluyendo **Kotlin**, **Jetpack Compose**, **Room**, **Coroutines**, y **WorkManager**.  

El repositorio incluye un **código base** con un pequeño detalle que impide que la app inicie correctamente.  
Tu primera tarea será **identificar y corregir ese detalle** para que la aplicación funcione.

Una vez funcionando, deberás **implementar la siguiente funcionalidad**.

---

## Requerimientos

### Funcionales
1. **Recuperar la ubicación del GPS** del dispositivo (manejo de permisos en runtime).
2. **Guardar la ubicación** (latitud, longitud, timestamp) en una **base de datos local (Room)**.
3. **Mostrar la ubicación en tiempo real** en pantalla, con **actualizaciones cada ~2 segundos** mientras la app está activa.

---

## Aspectos a Evaluar
- Uso correcto de **Kotlin Coroutines / Flows**.
- Implementación de **trabajo en segundo plano** (p. ej., **WorkManager** o **Foreground Service**).
- Conocimientos en **Jetpack Compose**: manejo de estado, recomposiciones, estructura del código.
- Uso de **Room** para persistencia local.
- **Arquitectura** del proyecto (MVVM, separación de capas, legibilidad).
- Manejo de **permisos** y **criterio técnico** (precisión vs consumo de batería).
- Capacidad para **detectar y resolver** el problema inicial del código base.
- **Claridad y documentación** general.

---

## Entregables

- Código fuente actualizado en el mismo repositorio.
- Archivo `README.md` actualizado que incluya:
  - Pasos para correr la app.
  - Descripción técnica de la solución.
  - Supuestos o decisiones de diseño.
  - Limitaciones conocidas y posibles mejoras.
  - (Opcional) instrucciones para mockear la ubicación.
- (Opcional) Capturas o un GIF mostrando la app funcionando.

---

## Lineamientos Técnicos

- **Lenguaje:** Kotlin  
- **UI:** Jetpack Compose  
- **Persistencia:** Room  
- **Concurrencia:** Coroutines / Flow  
- **Trabajo en segundo plano:** WorkManager o alternativa justificada  
- **Min SDK:** a elección, justificado en el README  
- No se requiere backend; todo debe funcionar **de forma local**

---

## Criterios de Aceptación Mínimos

- La app **inicia correctamente** (se corrige el detalle del código base).
- Solicita permisos de ubicación y **muestra coordenadas** actualizadas cada ~2s.
- Persiste la información en **Room**.
- Al reabrir la app, se puede ver el **historial** de ubicaciones guardadas.
- Se documenta claramente la estrategia usada para trabajo en segundo plano.

---

## Entrega

- **Fecha límite:** Domingo **19 de octubre, 23:00 hrs (Chile)**  
- Enviar:
  - Link al repositorio con el código actualizado.
  - Breve mensaje con decisiones técnicas relevantes.

---

## Notas Finales

No todos los detalles están especificados intencionalmente.  
Queremos ver cómo abordás los vacíos y justificás tus decisiones técnicas.

> La evaluación considerará tanto el resultado funcional como la calidad y claridad del código.

---

✉️ **Buena suerte y gracias por participar.**
