package com.ronit.calldialer.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ronit.calldialer.state.CallState
import com.ronit.calldialer.viewmodel.CallViewModel
import kotlinx.coroutines.delay

@Composable
fun OutgoingCallScreen(
    state: CallState.Calling,
    viewModel: CallViewModel
) {

    // Simulate connection delay
    LaunchedEffect(Unit) {
        delay(2000)
        viewModel.connectCall()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // Caller Info
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Calling...",
                fontSize = 18.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = state.number,
                fontSize = 36.sp
            )
        }

        // End Call Button
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color.Red)
                .clickable { viewModel.endCall() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.CallEnd,
                contentDescription = "End Call",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}