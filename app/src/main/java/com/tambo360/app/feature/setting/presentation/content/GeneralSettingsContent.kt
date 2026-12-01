package com.tambo360.app.feature.setting.presentation.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tambo360.app.feature.setting.presentation.components.SettingDropdownField
import com.tambo360.app.feature.setting.presentation.components.SettingTextField

@Composable
fun GeneralSettingsContent(
    modifier: Modifier = Modifier
) {
    var establishmentName by rememberSaveable { mutableStateOf("Tambo La Esperanza") }
    var selectedBasin by rememberSaveable { mutableStateOf("Cuenca Oeste") }
    var selectedMilkingType by rememberSaveable { mutableStateOf("Espina de Pescado") }
    var selectedMilkPriceType by rememberSaveable { mutableStateOf("Por litro (ARS)") }

    val basinOptions = listOf("Cuenca Oeste", "Cuenca Central", "Cuenca Sur")
    val milkingTypeOptions = listOf("Espina de Pescado", "Paralelo", "Rotativo")
    val milkPriceOptions = listOf("Por litro (ARS)", "Por sólidos útiles", "Precio base + calidad")
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        EstablishmentHeaderSection()
        GeneralIdentificationSection(
            establishmentName = establishmentName,
            onEstablishmentNameChange = { establishmentName = it },
            basinOptions = basinOptions,
            selectedBasin = selectedBasin,
            onBasinSelected = { selectedBasin = it },
            milkingTypeOptions = milkingTypeOptions,
            selectedMilkingType = selectedMilkingType,
            onMilkingTypeSelected = { selectedMilkingType = it },
            milkPriceOptions = milkPriceOptions,
            selectedMilkPriceType = selectedMilkPriceType,
            onMilkPriceTypeSelected = { selectedMilkPriceType = it }
        )
    }
}

@Composable
private fun EstablishmentHeaderSection(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Datos del establecimiento",
            color = Color(0xFF0F1216),
            fontSize = 26.sp,
            lineHeight = 32.5.sp,
            fontWeight = FontWeight.W700
        )
        Text(
            text = "Gestioná la información de tu unidad productiva para mejorar el seguimiento y los reportes.",
            color = Color(0xFF565B63),
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.W400
        )
    }
}

@Composable
private fun GeneralIdentificationSection(
    establishmentName: String,
    onEstablishmentNameChange: (String) -> Unit,
    basinOptions: List<String>,
    selectedBasin: String,
    onBasinSelected: (String) -> Unit,
    milkingTypeOptions: List<String>,
    selectedMilkingType: String,
    onMilkingTypeSelected: (String) -> Unit,
    milkPriceOptions: List<String>,
    selectedMilkPriceType: String,
    onMilkPriceTypeSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Identificación general",
            color = Color(0xFF0F1216),
            fontSize = 18.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp,
            fontWeight = FontWeight.W700
        )

        SettingTextField(
            label = "Nombre del establecimiento",
            value = establishmentName,
            onValueChange = onEstablishmentNameChange
        )

        SettingDropdownField(
            label = "Cuenca lechera",
            options = basinOptions,
            selectedOption = selectedBasin,
            onOptionSelected = onBasinSelected
        )

        SettingDropdownField(
            label = "Tipo de ordeñe",
            options = milkingTypeOptions,
            selectedOption = selectedMilkingType,
            onOptionSelected = onMilkingTypeSelected
        )

        SettingDropdownField(
            label = "Precio de venta de la leche",
            options = milkPriceOptions,
            selectedOption = selectedMilkPriceType,
            onOptionSelected = onMilkPriceTypeSelected
        )
    }
}
