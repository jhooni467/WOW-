# WOW! 0.1.0 Beta (base local)
Abrir la carpeta en Android Studio, sincronizar Gradle (JDK 17, SDK 35) y ejecutar `app`.
**Estado: no compilado ni probado.**

Incluye: identidad local, chat con WOW! Demo (Room), eliminar mensajes propios, WOW! Morph, tema (no se guarda al cerrar), logo.
Pendiente: Firebase y reglas, DataStore, Grupos, Estados, búsqueda, responder/editar/reaccionar, fijar/archivar/deslizar, no leídos, foto y descripción, privacidad, notificaciones.

## Cierre al iniciar: en diagnóstico
1. Compilar, desinstalar la versión anterior e instalar.
2. Abrir la app. Si se cierra, abrirla otra vez: mostrará el error.
3. Enviar captura de la parte superior (líneas con →).

El capturador (CrashApp.kt) es temporal y no oculta el fallo.
