package com.meds.app.data.remote.dto

data class CimaSearchResponse(
    val totalFilas: Int = 0,
    val pagina: Int = 1,
    val tamanioPagina: Int = 20,
    val resultados: List<CimaMedication> = emptyList()
)
