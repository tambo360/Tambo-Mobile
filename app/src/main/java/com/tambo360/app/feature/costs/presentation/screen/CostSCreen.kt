package com.tambo360.app.feature.costs.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.tambo360.app.feature.costs.presentation.components.CostTopBar
import com.tambo360.app.feature.costs.presentation.content.CostContent
import com.tambo360.app.feature.navigation.NewCostsRoute

@Composable
fun CostScreen(
    navController: NavHostController
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CostTopBar(
                onAddClick = {

                }
            )
        }
    ) { innerPadding ->
        CostContent(
            goToAddNewCost = { navController.navigate(NewCostsRoute) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}
