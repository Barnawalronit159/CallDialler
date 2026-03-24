package com.ronit.calldialer.screens

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ronit.calldialer.state.CallState
import com.ronit.calldialer.viewmodel.CallViewModel

@Composable
fun MainScreen(viewModel: CallViewModel = viewModel()) {

    val state by viewModel.callState.collectAsState()

    when (state) {

        is CallState.Idle -> {
            DialPadScreen(viewModel)
        }

        is CallState.Calling -> {
            OutgoingCallScreen(state as CallState.Calling, viewModel)
        }

        is CallState.Ringing -> {
            IncomingCallScreen(state as CallState.Ringing, viewModel)
        }

        is CallState.Active -> {
            ActiveCallScreen(state as CallState.Active, viewModel)
        }

        is CallState.Ended -> {
            LaunchedEffect(Unit) {
                viewModel.resetCall()
            }
        }
    }
}