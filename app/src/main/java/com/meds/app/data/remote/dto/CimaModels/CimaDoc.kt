package com.meds.app.data.remote.dto

data class CimaDoc(
    val tipo: Int = 0,
    val url: String? = null,
    val urlHtml: String? = null,
    val secc: Boolean = false,
    val fecha: Long = 0L
)
