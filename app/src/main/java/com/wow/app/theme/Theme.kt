package com.wow.app.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Red = Color(0xFF81021F); val Violet = Color(0xFF1E1A2D); val Champagne = Color(0xFFE3BD8D); val Black = Color(0xFF080608)

@Composable fun WowTheme(dark: Boolean, content: @Composable () -> Unit) = MaterialTheme(
    colorScheme = if (dark) darkColorScheme(primary = Red, onPrimary = Color.White, secondary = Champagne, background = Black, surface = Black, surfaceVariant = Violet, onSurface = Color(0xFFF5EFF2))
    else lightColorScheme(primary = Red, onPrimary = Color.White, secondary = Violet, background = Color(0xFFFCF9FA), surface = Color(0xFFFCF9FA), surfaceVariant = Color(0xFFF0E9EC), onSurface = Violet),
    content = content)
