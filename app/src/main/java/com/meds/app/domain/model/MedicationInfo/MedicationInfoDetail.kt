package com.meds.app.domain.model

data class MedicationInfoDetail(
    val info: MedicationInfo,
    val activeIngredients: List<String> = emptyList(),
    val excipients: List<String> = emptyList(),
    val atc: List<String> = emptyList(),
    val presentations: List<String> = emptyList(),
    val administrationRoutes: List<String> = emptyList()
)
