package com.example.bmi.ui.result


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@Composable
fun ResultDialog(
    bmi: Double,
    weight: Int,
    height: Int,
    age: Int,
    gender: String,
    onClose: () -> Unit
){

    val min = 18.5 * (height / 100.0).pow(2)
    val max = 24.9 * (height / 100.0).pow(2)

    Column(
        modifier = Modifier
            .width(370.dp)
            .height(510.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Card(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(30.dp),
            colors= CardDefaults.cardColors(
                containerColor = Color(0XFFF0F8EC)
            )
        ){
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,

                ){

                Text(text = "Your BMI:",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = String.format("%.1f", bmi),
                    color = Color(0XFF519234),
                    fontWeight = FontWeight.Bold,
                    fontSize = 64.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                BmiResultBar(bmi = bmi.toFloat())

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0XFFACACAC), thickness = 1.dp)
                Spacer(modifier = Modifier.height(16.dp))

                BmiUserSummary(weight, height, age, gender)
                Spacer(modifier = Modifier.height(16.dp))

                HealthyWeightInfo(
                    minWeight = String.format("%.1f", min),
                    maxWeight = String.format("%.1f", max)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onClose,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth()
                        .height(70.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF65B741),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text(text = "Close",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 32.sp
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun mmpo() {
    ResultDialog(
        bmi = 24.5,
        weight = 32,
        height = 45,
        age = 23,
        gender = "Male",
        onClose = {}
    )
}