package com.example.myapplication0807.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication0807.titleTextStyle7

enum class ButtonType {
    Plus, Minus, Reset
}

@Composable
fun MyClickComponents(onClick: (ButtonType) -> Unit, modifier: Modifier = Modifier) {
    Row(
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .size(100.dp)
                .background(Color(0xFFffffff), shape = RoundedCornerShape(percent = 50))
                .border(border = BorderStroke(width = 1.dp, color = Color(0xFFdddddd)), shape = RoundedCornerShape(percent = 50))
                .clickable(onClick = {onClick(ButtonType.Plus)})
        ) {
            Text("+", style = titleTextStyle7)
        }
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .size(100.dp)
                .background(Color(0xFFffffff), shape = RoundedCornerShape(percent = 50))
                .border(border = BorderStroke(width = 1.dp, color = Color(0xFFdddddd)), shape = RoundedCornerShape(percent = 50))
                .clickable(onClick = {onClick(ButtonType.Reset)})
        ) {
            Text("초기화", style = titleTextStyle7)
        }
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .size(100.dp)
                .background(Color(0xFFffffff), shape = RoundedCornerShape(percent = 50))
                .border(border = BorderStroke(width = 1.dp, color = Color(0xFFdddddd)), shape = RoundedCornerShape(percent = 50))
                .clickable(onClick = {onClick(ButtonType.Minus)})
        ) {
            Text("-", style = titleTextStyle7)
        }
    }
}
