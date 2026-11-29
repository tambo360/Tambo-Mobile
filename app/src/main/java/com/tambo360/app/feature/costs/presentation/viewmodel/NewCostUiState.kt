package com.tambo360.app.feature.costs.presentation.viewmodel

data class NewCostUiState(
    val date: String = "",
    val time: String = "",
    val costType: String = "",
    val costTypes: List<String> = listOf(
        "Alimentación",
        "Sanidad",
        "Mantenimiento"
    ),
    val amount: String = "",
    val observations: String = "",
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val errorMessage: String? = null
) {
    val isFormValid: Boolean
        get() = date.isNotBlank() &&
                time.isNotBlank() &&
                costType.isNotBlank() &&
                (amount.toDoubleOrNull() ?: 0.0) > 0.0
}
