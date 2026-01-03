package com.example.bmi.ui.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmi.ui.input.components.HeightScale
import com.example.bmi.ui.result.ResultDialog

@Composable
fun InputScreen(gender: String) {

    var weight by remember { mutableStateOf(65) }
    var age by remember { mutableStateOf(26) }
    var height by remember { mutableStateOf(170) }
    var bmi by remember { mutableStateOf(0.0) }
    var showResult by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 88.dp, start = 10.dp, end = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 23.dp)
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                contentDescription = null,
                tint = Color(0XFF65B741),
                modifier = Modifier
                    .size(34.dp)
                    .align(Alignment.CenterStart)
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = Color(0XFFFFB534))) {
                        append("BMI ")
                    }
                    withStyle(style = SpanStyle(color = Color(0XFF65B741))) {
                        append("Calculator")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Please Modify the values",
            style = MaterialTheme.typography.titleMedium,
            fontSize = 24.sp,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp)
        ){
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0XFFFBF6EE)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                shape = RoundedCornerShape(34.dp),
                modifier = Modifier
                    .height(184.dp)
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,

                        ) {
                        Text(
                            text = "Weight (kg)",
                            fontSize = 16.sp,
                            color = Color(0XFFACACAC),
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = weight.toString(),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0XFFCE922A)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 32.dp, end = 32.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = Color.White,
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        if (weight > 1) weight--
                                    }
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xFFE0E0E0),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center,

                                ) {
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .height(4.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = Color.White,
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        weight++
                                    }
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xFFE0E0E0),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center,

                                ) {
                                // Vertical line
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .height(16.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .height(4.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0XFFFBF6EE)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                shape = RoundedCornerShape(34.dp),
                modifier = Modifier
                    .height(184.dp)
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Age",
                            fontSize = 16.sp,
                            color = Color(0XFFACACAC),
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = age.toString(),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0XFFCE922A)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 32.dp, end = 32.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = Color.White,
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        if (age > 1) age--
                                    }
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xFFE0E0E0),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center,

                                ) {
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .height(4.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = Color.White,
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        age++
                                    }
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xFFE0E0E0),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center,

                                ) {
                                // Vertical line
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .height(16.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .height(4.dp)
                                        .background(
                                            color = Color(0xFFB58B2A),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }

        }
        // here to call
        Spacer(modifier = Modifier.height(16.dp))
        HeightScale(
            selectedHeight = height,
            onHeightChange = { height = it }
        )
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                val heightMeter = height / 100.0
                bmi = weight / (heightMeter * heightMeter)
                showResult = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp)
                .height(70.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0XFF65B741)
            ),
            shape = RoundedCornerShape(25.dp)

        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = Color.White)) {
                        append("Calculate ")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
    if (showResult) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f)),
            contentAlignment = Alignment.Center
        ){
            ResultDialog(
                bmi = bmi,
                weight = weight,
                height = height,
                age = age,
                gender = gender,
                onClose = { showResult = false }
            )
        }
     }
}


@Preview
@Composable
fun Pr() {
    InputScreen("Male")
}