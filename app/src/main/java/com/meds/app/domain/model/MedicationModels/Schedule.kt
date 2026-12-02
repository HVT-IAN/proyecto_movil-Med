package com.meds.app.domain.model

data class Schedule(
    val id: String = "",
    val medicationId: String = "",
    val times: List<String> = emptyList(),
    val daysMask: Int = 127,
    val anchor: String = "Sin rutina",
    val enabled: Boolean = true
)
