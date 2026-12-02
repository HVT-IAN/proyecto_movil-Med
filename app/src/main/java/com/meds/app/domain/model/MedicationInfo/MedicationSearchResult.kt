package com.meds.app.domain.model

data class MedicationSearchResult(
    val items: List<MedicationInfo>,
    val total: Int
)
