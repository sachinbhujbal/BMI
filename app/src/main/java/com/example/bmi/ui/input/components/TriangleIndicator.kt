package com.example.bmi.ui.input.components

import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
fun TriangleIndicator(
    color: Color = Color(0xFFB58B2A)
) {
    Canvas(
        modifier = Modifier
            .size(width = 16.dp, height = 16.dp)
    ) {
        val path = Path().apply {
            moveTo(0f, 0f)                       // Top left
            lineTo(size.width, 0f)               // Top right
            lineTo(size.width / 2f, size.height) // Bottom center
            close()
        }
        drawPath(path = path, color = color)
    }
}
