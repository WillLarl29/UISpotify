package com.example.uispotify.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun TestScreen() {
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF1DB954),
        background = Color(0xFF121212),
        surface = Color(0xFF121212)
    )) {
        Box(
            Modifier.fillMaxSize().background(Color(0xFF121212)),
            contentAlignment = Alignment.Center
        ) {
            Text("Hola Compose", color = Color.White)
        }
    }
}