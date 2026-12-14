package com.wow.app.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.*
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import java.text.DateFormat
import java.util.Date

private class Morph(val text: String, val from: Rect) { var id by mutableStateOf<Long?>(null); var to by mutableStateOf<Rect?>(null) }

@OptIn(ExperimentalFoundationApi::class)
@Composable fun ChatScreen(vm: WowViewModel, onBack: () -> Unit) {
    val messages by vm.messages.collectAsState(emptyList())
    val list = rememberLazyListState()
    var draft by remember { mutableStateOf("") }
    var field by remember { mutableStateOf(Rect.Zero) }
    var origin by remember { mutableStateOf(Rect.Zero) }
    var morph by remember { mutableStateOf<Morph?>(null) }
    val colors = MaterialTheme.colorScheme
    LaunchedEffect(messages.firstOrNull()?.id) { list.scrollToItem(0) }

    Box(Modifier.fillMaxSize().onGloballyPositioned { origin = it.boundsInRoot() }) {
        Column(Modifier.fillMaxSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver") }
                Column { Text("WOW! Demo · BOT", style = MaterialTheme.typography.titleMedium); Text(if (vm.typing) "escribiendo…" else "Bot local de prueba", style = MaterialTheme.typography.bodySmall) }
            }
            LazyColumn(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp), state = list, reverseLayout = true) {
                items(messages, key = { it.id }) { m ->
                    var menu by remember { mutableStateOf(false) }
                    Box(Modifier.fillMaxWidth().padding(vertical = 3.dp), contentAlignment = if (m.mine) Alignment.CenterEnd else Alignment.CenterStart) {
                        Column(Modifier.widthIn(max = 290.dp).alpha(if (morph?.id == m.id) 0f else 1f)
                            .onGloballyPositioned { if (morph?.id == m.id) morph?.to = it.boundsInRoot() }
                            .background(if (m.mine) colors.primary else colors.surfaceVariant, RoundedCornerShape(20.dp))
                            .combinedClickable(onClick = {}, onLongClick = { menu = m.mine })
                            .padding(horizontal = 14.dp, vertical = 9.dp)) {
                            val c = if (m.mine) Color.White else colors.onSurface
                            Text(m.text, color = c)
                            Text(DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(m.time)), color = c.copy(alpha = .65f), style = MaterialTheme.typography.labelSmall)
                        }
                        DropdownMenu(menu, { menu = false }) { DropdownMenuItem({ Text("Eliminar") }, { vm.delete(m); menu = false }) }
                    }
                }
            }
            Row(Modifier.padding(10.dp), verticalAlignment = Alignment.Bottom) {
                BasicTextField(draft, { draft = it.take(2000) }, maxLines = 5, textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface), cursorBrush = SolidColor(colors.secondary),
                    modifier = Modifier.weight(1f).onGloballyPositioned { field = it.boundsInRoot() }.background(colors.surfaceVariant, RoundedCornerShape(26.dp)).padding(horizontal = 18.dp, vertical = 14.dp))
                IconButton(enabled = draft.isNotBlank() && morph == null, onClick = {
                    val m = Morph(draft.trim(), field); morph = m; draft = ""
                    vm.send(m.text) { m.id = it }
                }) { Icon(Icons.AutoMirrored.Filled.Send, "Enviar", tint = colors.secondary) }
            }
        }
        // WOW! Morph: la misma cápsula viaja del campo a la posición de la burbuja.
        morph?.let { m ->
            val p = remember(m) { Animatable(0f) }
            LaunchedEffect(m) {
                val started = kotlinx.coroutines.withTimeoutOrNull(1000) { snapshotFlow { m.to }.filterNotNull().first() }
                if (started != null) p.animateTo(1f, spring(dampingRatio = .65f, stiffness = 260f))
                morph = null
            }
            val r = lerp(m.from, m.to ?: m.from, p.value).translate(-origin.left, -origin.top)
            val t = p.value.coerceIn(0f, 1f)
            with(LocalDensity.current) {
                Box(Modifier.offset { IntOffset(r.left.toInt(), r.top.toInt()) }.size(r.width.toDp(), r.height.toDp())
                    .background(lerp(colors.surfaceVariant, colors.primary, t), RoundedCornerShape(lerp(26.dp, 20.dp, t)))
                    .padding(horizontal = 14.dp, vertical = 9.dp)) { Text(m.text, color = lerp(colors.onSurface, Color.White, t)) }
            }
        }
    }
}
