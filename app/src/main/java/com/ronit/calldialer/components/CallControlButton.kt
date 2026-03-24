package com.ronit.calldialer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CallControlButton(
    icon: @Composable () -> Unit,
    isActive: Boolean = false,
    backgroundColor: Color? = null,   // 👈 NEW
    onClick: () -> Unit
) {

    val bgColor = backgroundColor ?: if (isActive) {
        Color(0xFF4CAF50)
    } else {
        Color.LightGray
    }

    Box(
        modifier = Modifier
            .size(70.dp)
            .clip(CircleShape)
            .background(bgColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        icon()
    }
}