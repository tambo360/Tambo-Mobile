package com.tambo360.app.feature.costs.presentation.content

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tambo360.app.feature.costs.presentation.components.CostInfo
import com.tambo360.app.feature.costs.presentation.components.NewCostBottom
import com.tambo360.app.feature.costs.presentation.components.NewCostForm
import com.tambo360.app.feature.costs.presentation.components.NewCostTopBar
import com.tambo360.app.feature.costs.presentation.viewmodel.NewCostUiState

@Composable
fun NewCostContent(
    uiState: NewCostUiState,
    onDateChange: (String) -> Unit,
    onTimeChange: (String) -> Unit,
    onCostTypeSelected: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onObservationsChange: (String) -> Unit,
    onCancelClick: () -> Unit,
    onConfirmClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var isCostTypeExpanded by remember { mutableStateOf(false) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        NewCostTopBar(
            title = "Nuevo costo",
            onBackClick = onBackClick
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            NewCostForm(
                date = uiState.date,
                onDateChange = onDateChange,
                time = uiState.time,
                onTimeChange = onTimeChange,
                costType = uiState.costType,
                costTypes = uiState.costTypes,
                isCostTypeExpanded = isCostTypeExpanded,
                onCostTypeSelected = { selected ->
                    onCostTypeSelected(selected)
                    isCostTypeExpanded = false
                },
                onCostTypeExpandedChange = { isCostTypeExpanded = it },
                amount = uiState.amount,
                onAmountChange = onAmountChange,
                observations = uiState.observations,
                onObservationsChange = onObservationsChange
            )
            Spacer(modifier = Modifier.height(20.dp))
            CostInfo()
            Spacer(modifier = Modifier.weight(1f))
            NewCostBottom(
                onCancelClick = onCancelClick,
                onConfirmClick = onConfirmClick,
                isConfirmEnabled = uiState.isFormValid
            )
        }
    }
}
