package com.example.bmi.ui.input.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeightScale(
    selectedHeight: Int,
    onHeightChange: (Int) -> Unit
){
    val heights = (90..275).toList()
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = heights.indexOf(selectedHeight))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF8EE)
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ){

        Box(
            modifier = Modifier.fillMaxSize()
        ){

            // Height text at top
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = "Height (cm)",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = selectedHeight.toString(),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFB58B2A)
                )
                Spacer(modifier = Modifier.height(8.dp))
                TriangleIndicator(color = Color(0xFFB58B2A))
            }

            // Scale
            LazyRow(
                state = listState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 150.dp)
            ) {
                itemsIndexed(heights) { index, height ->
                    Box(
                        modifier = Modifier
                            .height(if (height % 5 == 0) 40.dp else 24.dp)
                            .width(4.dp)
                            .background(
                                if (height == selectedHeight) Color(0xFFB58B2A) else Color.LightGray,
                                RoundedCornerShape(2.dp)
                            )
                    )
                }
            }
        }
    }

    // Detect centered item
    LaunchedEffect(listState.firstVisibleItemIndex) {
        val centerIndex = listState.firstVisibleItemIndex + 2
        if (centerIndex in heights.indices) {
            onHeightChange(heights[centerIndex])
        }
    }
}
