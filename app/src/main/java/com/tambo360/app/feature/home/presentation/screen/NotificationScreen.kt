package com.tambo360.app.feature.home.presentation.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.tambo360.app.feature.home.presentation.content.NotificationContent

@Composable
fun NotificationScreen(
    navController: NavHostController,
) {
    NotificationContent(
        onBackClick = {
            navController.popBackStack()
        },
        onMoreClick = {

        }
    )
}
