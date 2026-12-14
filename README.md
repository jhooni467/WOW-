# WOW! — Android

**Versión:** 0.1.0 Beta (base inicial)  
**Plataforma:** Android nativo  
**Tecnologías:** Kotlin, Jetpack Compose, Material 3, Room y KSP.

WOW! es una aplicación de mensajería en desarrollo, con identidad visual propia inspirada en la comunicación y el misterio del Wow! Signal.

## Estado de esta base

### Incluido
- Aplicación Android nativa con Kotlin y Jetpack Compose.
- Navegación inferior: Chats, Grupos y Estados.
- Identidad local inicial y generación local de WOW! ID.
- Conversación de demostración con **WOW! Demo · BOT**.
- Historial local del chat mediante Room.
- Eliminación de mensajes propios desde el menú contextual.
- Animación inicial WOW! Morph al enviar mensajes.
- Tema claro, oscuro y sistema (la selección todavía no persiste al reiniciar).
- Logotipo PNG RGBA transparente integrado en la aplicación.

### Pendiente de implementar
- Firebase Authentication anónimo, Firestore y reglas de seguridad.
- Reserva remota de WOW! ID y búsqueda de usuarios.
- DataStore para preferencias persistentes.
- Chats reales entre diferentes usuarios y notificaciones push.
- Grupos funcionales y administración de integrantes.
- Estados de texto e imagen con vencimiento a las 24 horas.
- Búsqueda, respuestas, edición, reacciones, fijados, archivados y no leídos.
- Perfil completo, foto, descripción, privacidad y reportes.
- Pruebas automatizadas y revisión en dispositivos reales.

Las pestañas Grupos y Estados son espacios de navegación preliminares; no representan funciones terminadas. La aplicación no debe presentarse todavía como un servicio de mensajería conectado.

## Requisitos de compilación

- JDK 17.
- Android SDK Platform 35.
- Android Build Tools 35.0.0.
- Gradle 8.10.2.

El ZIP de origen no incluía el Gradle Wrapper JAR ni los scripts oficiales `gradlew` / `gradlew.bat`. Para evitar un falso archivo de wrapper, el flujo de GitHub Actions de este proyecto instala Gradle 8.10.2 directamente y compila sin depender del wrapper.

## Compilar con GitHub Actions

El flujo `.github/workflows/android-build.yml` se ejecuta al hacer push a `main` o manualmente desde la pestaña **Actions**. Si termina correctamente, publica `app-debug.apk` como artefacto descargable del flujo.

## Abrir en Android Studio

Abre la carpeta del proyecto `WOW` como proyecto. Configura JDK 17 y Android SDK Platform 35. Si Android Studio no detecta un wrapper, selecciona una distribución Gradle local 8.10.2 o genera el wrapper desde una instalación de Gradle con:

```bash
gradle wrapper --gradle-version 8.10.2
```

## Firebase

Firebase todavía no está conectado en esta base. No añadas credenciales privadas al repositorio. Cuando se integre Firebase, habrá que configurar el proyecto de Firebase, añadir el archivo de configuración correspondiente localmente y definir reglas de Firestore restrictivas.

## Identidad visual

- Rojo principal: `#81021F`.
- Violeta oscuro: `#1E1A2D`.
- Champagne: `#E3BD8D`.
- Negro profundo: `#080608`.

El recurso de aplicación está en `app/src/main/res/drawable-nodpi/logo.png`. La copia maestra está en `branding/WOW-logo.png`.
