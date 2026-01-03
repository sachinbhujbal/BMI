package com.example.bmi

fun bmiToFraction(bmi: Float): Float {
    val min = 10f
    val max = 40f
    return ((bmi - min) / (max - min))
        .coerceIn(0f, 1f)
}
