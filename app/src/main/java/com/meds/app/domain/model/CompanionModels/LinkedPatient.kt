package com.meds.app.domain.model

data class LinkedPatient(
    val uid: String = "",
    val name: String = "",
    val linkedAt: Long = 0L,
    val inviteCode: String = ""
)
