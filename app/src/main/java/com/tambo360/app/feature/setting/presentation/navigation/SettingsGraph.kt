package com.tambo360.app.feature.setting.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.tambo360.app.feature.navigation.SettingsRoute
import com.tambo360.app.feature.setting.presentation.screen.SettingScreen

fun NavGraphBuilder.settingsGraph(
    navController: NavHostController
) {
    composable<SettingsRoute> {
        SettingScreen(navController = navController)
    }
}
