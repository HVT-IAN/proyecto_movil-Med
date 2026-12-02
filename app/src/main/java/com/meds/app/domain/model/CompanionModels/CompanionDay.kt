package com.meds.app.domain.model

data class CompanionDay(
    val patientName: String = "",
    val medications: List<Medication> = emptyList(),
    val schedules: List<Schedule> = emptyList(),
    val doses: List<DoseLog> = emptyList(),
    val plant: PlantState = PlantState()
)
