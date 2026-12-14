package com.wow.app

import android.app.Application
import android.os.Build

/** Diagnóstico temporal: guarda el error y deja que Android cierre la app como siempre. */
class CrashApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val system = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            val causes = generateSequence(error) { it.cause }.take(6).joinToString("\n") { "→ $it" }
            val report = "Android API ${Build.VERSION.SDK_INT} · ${Build.MODEL}\n\n$causes\n\n${error.stackTraceToString()}"
            getSharedPreferences("crash", MODE_PRIVATE).edit().putString("trace", report.take(12000)).commit()
            system?.uncaughtException(thread, error)
        }
    }
}
