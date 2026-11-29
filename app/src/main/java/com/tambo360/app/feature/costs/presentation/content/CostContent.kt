package com.tambo360.app.feature.costs.presentation.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tambo360.app.feature.costs.presentation.components.CostCategoryCard
import com.tambo360.app.feature.costs.presentation.components.ExpenseHistoryItem
import com.tambo360.app.feature.costs.presentation.components.ExpenseHistorySection

@Composable
fun CostContent(
    modifier: Modifier = Modifier,
    goToAddNewCost : () -> Unit
) {
    val scrollState = rememberScrollState()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .verticalScroll(state = scrollState)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            CostCategoryCard(
                title = "Alimentación",
                amount = "$4.850.200",
                subtitle = "+12% vs mes anterior"
            )

            CostCategoryCard(
                title = "Otros costos",
                amount = "$1.920.000",
                subtitle = "Fijos 65% · Var 35%"
            )

            CostCategoryCard(
                title = "Prorrateo / lote",
                amount = "$27,55/Lt",
                subtitle = "+12% vs mes anterior"
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        ExpenseHistorySection(
            onNewCostClick = goToAddNewCost
        ) {
            ExpenseHistoryItem(
                description = "Compra balanceado alta proteína (20 tn)",
                category = "Insumos",
                date = "12/10/2026",
                amount = "$ 1.450.000"
            )

            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFE4E7EC)
            )

            ExpenseHistoryItem(
                description = "Prorrateo combustibles maquinaria",
                category = "Logística",
                date = "13/10/2026",
                amount = "$ 342.100"
            )

            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFE4E7EC)
            )

            ExpenseHistoryItem(
                description = "Pago jornales extras – Cosecha silo",
                category = "Personal",
                date = "14/10/2026",
                amount = "$ 215.000"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
