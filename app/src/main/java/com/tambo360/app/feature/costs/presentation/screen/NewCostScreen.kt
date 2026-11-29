package com.tambo360.app.feature.costs.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.tambo360.app.feature.costs.presentation.content.NewCostContent
import com.tambo360.app.feature.costs.presentation.viewmodel.NewCostViewModel

@Composable
fun NewCostScreen(
    navController: NavHostController,
    viewModel: NewCostViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    NewCostContent(
        uiState = uiState,
        onDateChange = { viewModel.onDateChange(it) },
        onTimeChange = { viewModel.onTimeChange(it) },
        onAmountChange = { viewModel.onAmountChange(it) },
        onObservationsChange = { viewModel.onObservationsChange(it) },
        onCostTypeSelected = { viewModel.onCostTypeSelected(it) },
        onCancelClick = { navController.popBackStack() },
        onConfirmClick = {},
        onBackClick = { navController.popBackStack() }
    )
}
