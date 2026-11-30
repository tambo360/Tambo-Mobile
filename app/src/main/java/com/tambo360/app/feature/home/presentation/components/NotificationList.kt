package com.tambo360.app.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotificationList(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        item {
            NotificationItem(
                type = NotificationType.Informative,
                time = "07:15",
                title = "Merma superior al promedio",
                description = "El lote 001 perdió 80 L, más de lo habitual. Revisá el tanque de frío.",
                isNew = true,
                onMarkAsReadClick = {}
            )
        }

        item {
            NotificationItem(
                type = NotificationType.Urgent,
                time = "Hace 10 min",
                title = "Tu transferencia vence mañana",
                description = "Tenés tiempo hasta el 05/11 a las 18:00 para completarla.",
                isNew = true,
                onMarkAsReadClick = {}
            )
        }
    }
}
