package com.tambo360.app.feature.setting.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tambo360.app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingTopBar(
    onThemeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        ),
        title = {
            Text(
                text = "Configuración",
                color = Color(0xFF0F1216),
                fontSize = 20.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.W700
            )
        },
        actions = {
            IconButton(onClick = onThemeClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_theme),
                    contentDescription = "",
                    tint = Color(0xFF0F1216),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    )
}
