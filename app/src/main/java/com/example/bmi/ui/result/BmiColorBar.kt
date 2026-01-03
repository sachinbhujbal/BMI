package com.example.bmi.ui.result

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun BmiColorBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Blue (Underweight)
        repeat(6) {
            BmiBarItem(Color(0xFF7AD7F0))
        }

        // Green (Normal)
        repeat(8) {
            BmiBarItem(Color(0xFF6FBF4A))
        }

        // Yellow (Overweight)
        repeat(6) {
            BmiBarItem(Color(0xFFF2C94C))
        }

        // Red (Obese)
        repeat(6) {
            BmiBarItem(Color(0xFFEB5757))
        }
    }
}

@Composable
fun RowScope.BmiBarItem(color: Color) {
    Box(
        modifier = Modifier
            .height(24.dp)
            .weight(1f)
            .background(color, RoundedCornerShape(6.dp))
            .padding(12.dp)
    )
}

