package com.example.cse225ca1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Calory() {
    val calory = remember { mutableStateOf(1200) }

    Column {
        Text("Daily Calories: ${calory.value}")
        CaloriesProgress(calory.value, 2000)
    }
}

@Composable
fun CaloriesProgress(value: Int, max: Int) {
    val progress = value.toFloat() / max

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(20.dp)
            .background(Color.LightGray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress)
                .fillMaxHeight()
                .background(Color.Red)
        )
    }
}