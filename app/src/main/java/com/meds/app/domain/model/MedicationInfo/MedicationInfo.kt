package com.meds.app.domain.model

data class MedicationInfo(
    val registry: String = "",
    val name: String = "",
    val laboratory: String = "",
    val activeSubstance: String = "",
    val dose: String = "",
    val form: String = "",
    val prescription: String = "",
    val commercialized: Boolean = false,
    val generic: Boolean = false,
    val docs: List<MedicationDocument> = emptyList()
) {
    val displayName: String
        get() = name.ifBlank { activeSubstance }
}
