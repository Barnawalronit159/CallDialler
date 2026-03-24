package com.ronit.calldialer.state

/**
 * Represents all possible call states in the app.
 * This acts as a single source of truth for UI rendering.
 */

sealed class CallState {

    /**
     * Default state when no call is happening
     */
    object Idle : CallState()

    /**
     * When user initiates a call
     */
    data class Calling(
        val number: String
    ) : CallState()

    /**
     * When an incoming call is ringing
     */
    data class Ringing(
        val number: String
    ) : CallState()

    /**
     * When call is active (accepted)
     */
    data class Active(
        val number: String,
        val startTime: Long // used for timer
    ) : CallState()

    /**
     * When call is ended
     */
    object Ended : CallState()
}