package com.tambo360.app.feature.costs.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun NewCostForm(
    date: String,
    onDateChange: (String) -> Unit,
    time: String,
    onTimeChange: (String) -> Unit,
    costType: String,
    costTypes: List<String>,
    isCostTypeExpanded: Boolean,
    onCostTypeSelected: (String) -> Unit,
    onCostTypeExpandedChange: (Boolean) -> Unit,
    amount: String,
    onAmountChange: (String) -> Unit,
    observations: String,
    onObservationsChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            CostOutlinedField(
                label = "Fecha",
                placeholder = "ej: 11/11/26",
                value = date,
                onValueChange = onDateChange,
                maxLength = 10,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )

            CostOutlinedField(
                label = "Hora",
                placeholder = "ej: 11:30",
                value = time,
                onValueChange = onTimeChange,
                maxLength = 5,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        CostTypeDropdownField(
            label = "Tipo de costo",
            selectedOption = costType,
            options = costTypes,
            expanded = isCostTypeExpanded,
            onExpandedChange = onCostTypeExpandedChange,
            onOptionSelected = onCostTypeSelected,
            placeholder = "Ej: Alimentación"
        )

        CostOutlinedField(
            label = "Valor ($)",
            value = amount,
            onValueChange = onAmountChange,
            placeholder = "Ej: 150000",
            maxLength = 12,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        CostOutlinedField(
            label = "Observaciones (opcional)",
            value = observations,
            onValueChange = onObservationsChange,
            placeholder = "Ej: compra de balanceado alta proteína (20 tn)",
            maxLength = 250,
            singleLine = false,
            minLines = 4,
            maxLines = 5
        )
    }
}
