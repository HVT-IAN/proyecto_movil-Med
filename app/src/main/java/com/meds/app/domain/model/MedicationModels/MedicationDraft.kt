package com.meds.app.domain.model

data class MedicationDraft(
    val id: String? = null,
    val scheduleId: String? = null,
    val name: String = "",
    val dose: String = "",
    val form: String = "Tableta",
    val times: List<String> = emptyList(),
    val stock: Int = 0,
    val anchor: String = "Sin rutina"
)
