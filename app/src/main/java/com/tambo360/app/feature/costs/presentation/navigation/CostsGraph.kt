package com.tambo360.app.feature.costs.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.tambo360.app.feature.costs.presentation.screen.CostScreen
import com.tambo360.app.feature.costs.presentation.screen.NewCostScreen
import com.tambo360.app.feature.navigation.CostsRoute
import com.tambo360.app.feature.navigation.NewCostsRoute

fun NavGraphBuilder.costsGraph(navController: NavHostController) {
    composable<CostsRoute> {
        CostScreen(navController = navController)
    }
    composable<NewCostsRoute> {
        NewCostScreen(navController = navController)
    }
}
