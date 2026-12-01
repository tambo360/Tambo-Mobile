package com.tambo360.app.feature.setting.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.tambo360.app.feature.setting.presentation.components.SettingTopBar
import com.tambo360.app.feature.setting.presentation.content.SettingContent

@Composable
fun SettingScreen(
    navController: NavHostController
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            SettingTopBar(
                onThemeClick = {

                }
            )
        }
    ) { innerPadding ->
        SettingContent(modifier = Modifier.padding(innerPadding))
    }
}
