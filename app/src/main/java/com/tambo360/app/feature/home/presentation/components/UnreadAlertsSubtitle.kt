package com.tambo360.app.feature.home.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun UnreadAlertsSubtitle(
    unreadCount: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = "$unreadCount sin leer · deslizá a la izquierda para marcar como leída",
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.W400,
        color = Color(0xFF565B63),
        modifier = modifier.fillMaxWidth()
    )
}
