package com.ronit.calldialer.viewmodel

import androidx.lifecycle.ViewModel
import com.ronit.calldialer.state.CallState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CallViewModel : ViewModel() {

    private val _callState = MutableStateFlow<CallState>(CallState.Idle)
    val callState: StateFlow<CallState> = _callState.asStateFlow()

    /**
     * Start outgoing call
     */
    fun startCall(number: String) {
        if (number.isBlank()) return

        _callState.value = CallState.Calling(number)
    }

    /**
     * Simulate incoming call
     */
    fun simulateIncomingCall(number: String) {
        _callState.value = CallState.Ringing(number)
    }

    /**
     * Accept incoming call
     */
    fun acceptCall() {
        val currentState = _callState.value

        if (currentState is CallState.Ringing) {
            _callState.value = CallState.Active(
                number = currentState.number,
                startTime = System.currentTimeMillis()
            )
        }
    }

    /**
     * Move calling → active (optional but realistic)
     */
    fun connectCall() {
        val currentState = _callState.value

        if (currentState is CallState.Calling) {
            _callState.value = CallState.Active(
                number = currentState.number,
                startTime = System.currentTimeMillis()
            )
        }
    }

    /**
     * End call from ANY state
     */
    fun endCall() {
        _callState.value = CallState.Ended
    }

    /**
     * Reset back to idle
     */
    fun resetCall() {
        _callState.value = CallState.Idle
    }
}