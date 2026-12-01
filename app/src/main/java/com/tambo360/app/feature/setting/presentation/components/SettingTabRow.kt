package com.tambo360.app.feature.setting.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class SettingTab(val title: String) {
    GENERAL("General"),
    CATALOG("Catálogo")
}

@Composable
fun SettingTabRow(
    tabs: List<SettingTab>,
    selectedTab: SettingTab,
    onTabSelected: (SettingTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val selectedIndex = tabs.indexOf(selectedTab)

    SecondaryTabRow(
        selectedTabIndex = selectedIndex,
        containerColor = Color.White,
        modifier = modifier.fillMaxWidth(),
        divider = {
            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFE5E7EB)
            )
        },
        indicator = {
            TabRowDefaults.SecondaryIndicator(
                modifier = Modifier.tabIndicatorOffset(selectedIndex),
                height = 3.dp,
                color = Color(0xFF527602)
            )
        }
    ) {
        tabs.forEach { tab ->
            val selected = tab == selectedTab
            Tab(
                selected = selected,
                onClick = { onTabSelected(tab) },
                selectedContentColor = Color(0xFF527602),
                unselectedContentColor = Color(0xFF565B63),
                text = {
                    Text(
                        text = tab.title,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        letterSpacing = 0.sp,
                        fontWeight = FontWeight.W600,
                        textAlign = TextAlign.Center
                    )
                }
            )
        }
    }
}
