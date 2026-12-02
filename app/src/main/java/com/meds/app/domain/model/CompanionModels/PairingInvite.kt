package com.meds.app.domain.model

data class PairingInvite(
    val code: String = "",
    val patientUid: String = "",
    val patientName: String = "",
    val createdAt: Long = 0L,
    val expiresAt: Long = 0L,
    val used: Boolean = false
)
