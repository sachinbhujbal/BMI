package com.example.bmi.ui.result

import android.text.Layout
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HealthyWeightInfo(
    minWeight: String,
    maxWeight: String
) {
    Column(
        horizontalAlignment =Alignment.CenterHorizontally
    ) {
        Text(
            text = "Healthy weight for the height:",
            fontSize = 16.sp,
            color = Color.Black,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "$minWeight kg - $maxWeight kg",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF65B741)
        )
    }
}
