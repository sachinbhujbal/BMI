package com.example.bmi.ui.gender


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmi.R


@Composable
fun GenderScreen(onContinue: (String) -> Unit) {

    var selectedGender by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(top = 88.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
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
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Please choose your gender",
            fontSize = 24.sp,
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.padding(10.dp)
                    .fillMaxWidth()
                    .clickable{selectedGender="Male"},
                shape = RoundedCornerShape(34.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0XFFF0F8EC)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ){

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 60.dp, end = 20.dp, top = 24.dp, bottom = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Male",
                        color = Color(0XFF519234),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )

                    Image(
                        painter = painterResource(R.drawable.male),
                        contentDescription = null,
                        modifier = Modifier
                            .heightIn(max = 160.dp)
                            .aspectRatio(1f),
                        contentScale = ContentScale.Fit
                    )
                }


            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.padding(10.dp)
                    .fillMaxWidth()
                    .clickable{selectedGender="Female"},
                shape = RoundedCornerShape(34.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0XFFFBF6EE)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ){

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 60.dp, end = 20.dp, top = 24.dp, bottom = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Female",
                        color = Color(0XFFCE922A),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )

                    Image(
                        painter = painterResource(R.drawable.female),
                        contentDescription = null,
                        modifier = Modifier
                            .heightIn(max = 160.dp)
                            .aspectRatio(1f),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                selectedGender?.let{ gender->
                    onContinue(gender)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)
                            .height(70.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0XFF65B741)
            ),
            shape = RoundedCornerShape(25.dp)

        ){
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = Color.White)) {
                        append("Continue ")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}