package com.tambo360.app.feature.setting.presentation.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tambo360.app.feature.setting.presentation.components.SettingTab
import com.tambo360.app.feature.setting.presentation.components.SettingTabRow

@Composable
fun SettingContent(
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    var selectedTab by rememberSaveable { mutableStateOf(SettingTab.GENERAL) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        SettingTabRow(
            tabs = SettingTab.entries,
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it }
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = scrollState)
                .padding(horizontal = 16.dp)
        ) {
            when (selectedTab) {
                SettingTab.GENERAL -> {
                    GeneralSettingsContent()
                }

                SettingTab.CATALOG -> {
                    Text(
                        text = "CATALOG",
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        letterSpacing = 0.sp,
                        fontWeight = FontWeight.W600,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
