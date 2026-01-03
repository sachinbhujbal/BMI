package com.example.bmi.ui.result

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bmi.bmiToFraction

//@Composable
//fun BmiResultBar(
//    bmi: Float
//){
//    val fraction = bmiToFraction(bmi)
//
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(70.dp)
//    ) {
//
//        // Label + Triangle (MOVABLE)
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier
//                .align(Alignment.TopStart)
//                .offset(x = (fraction * 300).dp) // 300 ≈ bar width
//        ) {
//            BmiLabel(getBmiCategory(bmi),getBmiColor(bmi))
//            TriangleDown(color = getBmiColor(bmi))
//        }
//
//        // Color bar (STATIC)
//        Box(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(top = 12.dp)
//        ) {
//            BmiColorBar()
//        }
//    }
//}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun BmiResultBar(bmi: Float) {
    val category = getBmiCategory(bmi)
    val color = getBmiColor(bmi)

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ){
        val fraction = bmiToExactFraction(bmi)
        val barWidth = maxWidth

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
        ){

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(
                        x = barWidth * fraction - 20.dp // center correction
                    )
            ) {
                BmiLabel(category, color)
                TriangleDown(color)
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
            ) {
                BmiColorBar()
            }
        }
    }
}

fun getBmiCategory(bmi: Float): String {
    return when {
        bmi < 18.5f -> "Underweight"
        bmi < 25f -> "Normal"
        bmi < 30f -> "Overweight"
        else -> "Obese"
    }
}

fun getBmiColor(bmi: Float): Color {
    return when {
        bmi < 18.5f -> Color(0xFF7AD7F0)
        bmi < 25f -> Color(0xFF6FBF4A)
        bmi < 30f -> Color(0xFFF2C94C)
        else -> Color(0xFFEB5757)
    }
}

fun bmiToExactFraction(bmi: Float): Float {
    return when {
        bmi < 18.5f -> (bmi - 10f) / (18.5f - 10f) * 0.23f
        bmi < 25f -> 0.23f + (bmi - 18.5f) / (25f - 18.5f) * 0.31f
        bmi < 30f -> 0.54f + (bmi - 25f) / (30f - 25f) * 0.23f
        else -> 0.77f + (bmi - 30f) / 10f * 0.23f
    }.coerceIn(0f, 1f)
}


@Preview
@Composable
fun mypre() {
  //  BmiResultBar("Normal")
    BmiResultBar(bmi = 22.5f)
}