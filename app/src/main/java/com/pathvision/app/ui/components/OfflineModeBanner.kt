package com.pathvision.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OfflineModeBanner(isConnected: Boolean, modifier: Modifier = Modifier) {
    val label = if (isConnected) {
        "Online network detected — offline engine still runs without cloud dependency"
    } else {
        "Offline mode active — local map, vision, and voice guidance running"
    }
    val bg = if (isConnected) Color(0xFF263238) else Color(0xFF1B5E20)

    Text(
        text = label,
        color = Color.White,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        modifier = modifier
            .fillMaxWidth()
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}