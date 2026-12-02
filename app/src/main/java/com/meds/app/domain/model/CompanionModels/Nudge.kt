package com.meds.app.domain.model

data class Nudge(
    val id: String = "",
    val fromUid: String = "",
    val fromName: String = "",
    val message: String = "",
    val createdAt: Long = 0L,
    val read: Boolean = false
)
