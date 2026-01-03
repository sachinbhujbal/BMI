package com.example.bmi.ui.result

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BmiUserSummary(
    weight: Int,
    height: Int,
    age: Int,
    gender: String,
    modifier: Modifier= Modifier
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ResultItem(
            value = "$weight kg",
            label = "Weight",
            modifier = modifier.weight(0.25f)
        )

        ResultItem(
            value = "$height cm",
            label = "Height",
            modifier = modifier.weight(0.25f)
        )

        ResultItem(
            value = age.toString(),
            label = "Age",
            modifier = modifier.weight(0.25f)
        )

        ResultItem(
            value = gender.lowercase(),
            label = "Gender",
            modifier = modifier.weight(0.25f)
        )
    }
}

@Preview
@Composable
fun myPrev1() {
    BmiUserSummary(
        weight = 70,
        height = 170,
        age = 25,
        gender = "Male"
    )
}
