package com.example.bmi

import androidx.compose.runtime.*
import com.example.bmi.enums.Screen
import com.example.bmi.ui.gender.GenderScreen
import com.example.bmi.ui.input.InputScreen

@Composable
fun MainScreen() {

    var currentScreen by remember { mutableStateOf(Screen.GENDER) }
    var selectedGender by remember { mutableStateOf<String?>(null) }

    when (currentScreen) {

        Screen.GENDER -> {
            GenderScreen(
                onContinue = { gender ->
                    selectedGender = gender
                    currentScreen = Screen.INPUT
                }
            )
        }

        Screen.INPUT -> {
            InputScreen(
                gender = selectedGender ?: ""
            )
        }
    }
}
