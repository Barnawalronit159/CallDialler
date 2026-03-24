package com.ronit.calldialer.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import com.ronit.calldialer.components.DialButton
import com.ronit.calldialer.viewmodel.CallViewModel

@Composable
fun DialPadScreen(viewModel: CallViewModel) {

    var number by remember { mutableStateOf("") }

    val buttons = listOf(
        "1","2","3",
        "4","5","6",
        "7","8","9",
        "*","0","#"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔹 Number + Delete Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = if (number.isEmpty()) "Enter number" else number,
                fontSize = 34.sp,
                color = if (number.isEmpty()) Color.Gray else Color.Black
            )

            if (number.isNotEmpty()) {
                IconButton(
                    onClick = {
                        number = number.dropLast(1)
                    }
                ) {
                    Icon(
                        Icons.Default.Backspace,
                        contentDescription = "Delete"
                    )
                }
            }
        }

        // 🔹 Dial Pad
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(buttons) { digit ->
                DialButton(
                    digit = digit,
                    onClick = { number += digit }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Call Button (centered)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .clickable {
                        if (number.isNotBlank()) {
                            viewModel.startCall(number)
                        }
                    }
                    .background(Color(0xFF4CAF50)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Call,
                    contentDescription = "Call",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Simulate Incoming Call Button
        Button(
            onClick = {
                viewModel.simulateIncomingCall("9876543210")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simulate Incoming Call")
        }
    }
}