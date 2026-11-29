package com.tambo360.app.feature.costs.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tambo360.app.feature.costs.presentation.components.CostTopBar
import com.tambo360.app.feature.costs.presentation.content.CostContent

@Composable
fun CostScreen() {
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
            modifier = Modifier.padding(innerPadding)
        )
    }
}
