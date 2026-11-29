package com.tambo360.app.core.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tambo360.app.core.ui.components.LoadingScreen
import com.tambo360.app.core.ui.components.MyBottomBar
import com.tambo360.app.core.ui.viewmodel.MainViewModel
import com.tambo360.app.feature.navigation.AiRoute
import com.tambo360.app.feature.navigation.AppNavigation
import com.tambo360.app.feature.navigation.CostsRoute
import com.tambo360.app.feature.navigation.HomeRoute
import com.tambo360.app.feature.navigation.ProductionRoute
import com.tambo360.app.feature.navigation.SettingsRoute

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val topLevelRoutes = listOf(
        HomeRoute::class,
        ProductionRoute::class,
        CostsRoute::class,
        AiRoute::class,
        SettingsRoute::class
    )

    val showBottomBar = topLevelRoutes.any { route ->
        currentDestination?.hasRoute(route) == true
    }
    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .navigationBarsPadding()
            .fillMaxSize(),
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically { it } + fadeIn(),
                exit = slideOutVertically { it } + fadeOut()
            ) {
                MyBottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        AppNavigation(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }

    if (uiState.isSyncing) {
        LoadingScreen()
    }
}
