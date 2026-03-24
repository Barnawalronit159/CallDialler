package com.ronit.calldialer.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ronit.calldialer.components.CallControlButton
import com.ronit.calldialer.state.CallState
import com.ronit.calldialer.viewmodel.CallViewModel
import kotlinx.coroutines.delay

@Composable
fun ActiveCallScreen(
    state: CallState.Active,
    viewModel: CallViewModel
) {

    var seconds by remember { mutableStateOf(0L) }
    var isMuted by remember { mutableStateOf(false) }
    var isSpeakerOn by remember { mutableStateOf(false) }

    // Timer
    LaunchedEffect(state.startTime) {
        while (true) {
            seconds = (System.currentTimeMillis() - state.startTime) / 1000
            delay(1000)
        }
    }

    val minutes = seconds / 60
    val remainingSeconds = seconds % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(state.number, fontSize = 32.sp)

            Text(
                text = String.format("%02d:%02d", minutes, remainingSeconds),
                fontSize = 20.sp,
                color = Color.Gray
            )
        }

        // Controls
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            CallControlButton(
                icon = {
                    Icon(Icons.Default.Mic, contentDescription = "Mute")
                },
                isActive = isMuted,
                onClick = { isMuted = !isMuted }
            )

            CallControlButton(
                icon = {
                    Icon(Icons.Default.VolumeUp, contentDescription = "Speaker")
                },
                isActive = isSpeakerOn,
                onClick = { isSpeakerOn = !isSpeakerOn }
            )
        }

        // End Call Button
        CallControlButton(
            icon = {
                Icon(
                    Icons.Default.CallEnd,
                    contentDescription = "End Call",
                    tint = Color.White
                )
            },
            backgroundColor = Color.Red,   // 👈 FORCE RED
            onClick = { viewModel.endCall() }
        )

        Spacer(modifier = Modifier.height(40.dp))
    }
}