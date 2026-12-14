package com.wow.app

import android.os.Bundle
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.*
import androidx.activity.compose.*
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.wow.app.theme.WowTheme
import com.wow.app.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Si el arranque anterior falló, muestra el error antes de inicializar nada más.
        val crash = getSharedPreferences("crash", MODE_PRIVATE)
        val report = crash.getString("trace", null)
        if (report != null) {
            crash.edit().remove("trace").apply()
            val view = TextView(this).apply { text = report; setTextIsSelectable(true); setPadding(32, 96, 32, 96) }
            setContentView(ScrollView(this).apply { fitsSystemWindows = true; addView(view) })
            return
        }
        enableEdgeToEdge()
        setContent { App() }
    }
}

@Composable private fun App(vm: WowViewModel = viewModel()) {
    var theme by rememberSaveable { mutableStateOf<Boolean?>(null) } // null = sistema
    var screen by rememberSaveable { mutableStateOf("home") }
    var tab by rememberSaveable { mutableStateOf(0) }
    WowTheme(theme ?: isSystemInDarkTheme()) {
        Surface(Modifier.fillMaxSize()) { Box(Modifier.safeDrawingPadding()) {
            if (vm.name.isEmpty() || screen == "settings") {
                var name by rememberSaveable { mutableStateOf(vm.name) }
                BackHandler(screen == "settings") { screen = "home" }
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Image(painterResource(R.drawable.logo), "WOW!", Modifier.size(96.dp))
                    OutlinedTextField(name, { name = it.take(30) }, label = { Text("Tu nombre") }, singleLine = true)
                    Text("Tu WOW! ID: ${vm.wowId}")
                    if (screen == "settings") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Sistema" to null, "Claro" to false, "Oscuro" to true).forEach { (l, v) -> FilterChip(theme == v, { theme = v }, { Text(l) }) }
                        }
                        Text("Versión 0.1.0 Beta · modo local")
                    }
                    Button({ vm.rename(name); screen = "home" }, enabled = name.isNotBlank()) { Text("Guardar") }
                }
            } else AnimatedContent(screen, label = "screen") { s ->
                if (s == "chat") { BackHandler { screen = "home" }; ChatScreen(vm) { screen = "home" } }
                else Home(vm, tab, { tab = it }) { screen = it }
            }
        } }
    }
}

@Composable private fun Home(vm: WowViewModel, tab: Int, onTab: (Int) -> Unit, go: (String) -> Unit) {
    val messages by vm.messages.collectAsState(emptyList())
    val tabs = listOf("Chats", "Grupos", "Estados")
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(R.drawable.logo), "WOW!", Modifier.size(48.dp))
            Spacer(Modifier.weight(1f))
            IconButton({ go("settings") }) { Icon(Icons.Default.Settings, "Ajustes") }
        }
        Text(tabs[tab], Modifier.padding(horizontal = 20.dp), style = MaterialTheme.typography.headlineMedium)
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (tab == 0) ListItem(
                headlineContent = { Text("WOW! Demo · BOT") },
                supportingContent = { Text(messages.firstOrNull()?.text ?: "Envía tu primera señal", maxLines = 1) },
                leadingContent = { Image(painterResource(R.drawable.logo), null, Modifier.size(52.dp)) },
                modifier = Modifier.clickable { go("chat") })
            else Text("${tabs[tab]} todavía no está disponible en esta base.", Modifier.align(Alignment.Center).padding(32.dp))
        }
        Surface(Modifier.align(Alignment.CenterHorizontally).padding(12.dp), shape = RoundedCornerShape(32.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
            Row(Modifier.padding(6.dp)) {
                tabs.forEachIndexed { i, l ->
                    if (i == tab) Button({ onTab(i) }) { Text(l) } else TextButton({ onTab(i) }) { Text(l, color = MaterialTheme.colorScheme.onSurface) }
                }
            }
        }
    }
}
