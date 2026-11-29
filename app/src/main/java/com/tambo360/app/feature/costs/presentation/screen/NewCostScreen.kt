package com.tambo360.app.feature.costs.presentation.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.tambo360.app.feature.costs.presentation.content.NewCostContent

@Composable
fun NewCostScreen(
    navController: NavHostController
) {
    NewCostContent(
        onBackClick = { navController.popBackStack() }
    )
}
