package com.meds.app.domain.model

data class Medication(
    val id: String = "",
    val name: String = "",
    val dose: String = "",
    val form: String = "Tableta",
    val stock: Int = 0,
    val active: Boolean = true,
    val createdAt: Long = 0L
)
