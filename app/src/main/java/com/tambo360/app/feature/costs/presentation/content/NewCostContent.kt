package com.tambo360.app.feature.costs.presentation.content

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tambo360.app.feature.costs.presentation.components.NewCostTopBar

@Composable
fun NewCostContent(
    onBackClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
    ) {
        NewCostTopBar(
            title = "Nuevo costo",
            onBackClick = onBackClick
        )
    }
}
