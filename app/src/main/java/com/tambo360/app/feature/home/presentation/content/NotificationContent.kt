package com.tambo360.app.feature.home.presentation.content

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tambo360.app.feature.home.presentation.components.NotificationList
import com.tambo360.app.feature.home.presentation.components.NotificationTopBar
import com.tambo360.app.feature.home.presentation.components.UnreadAlertsSubtitle

@Composable
fun NotificationContent(
    onBackClick: () -> Unit,
    onMoreClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        NotificationTopBar(
            title = "Centro de alertas",
            onBackClick = onBackClick,
            onMoreClick = onMoreClick
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            UnreadAlertsSubtitle(unreadCount = 3)
            Spacer(modifier = Modifier.height(20.dp))
            NotificationList()
        }
    }
}
