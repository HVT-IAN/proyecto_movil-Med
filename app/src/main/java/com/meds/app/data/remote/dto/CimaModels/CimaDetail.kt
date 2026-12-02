package com.meds.app.data.remote.dto

data class CimaDetail(
    val nregistro: String = "",
    val nombre: String = "",
    val pactivos: String = "",
    val labtitular: String = "",
    val labcomercializador: String = "",
    val cpresc: String = "",
    val comerc: Boolean = false,
    val receta: Boolean = false,
    val generico: Boolean = false,
    val dosis: String = "",
    val formaFarmaceutica: CimaNamed? = null,
    val formaFarmaceuticaSimplificada: CimaNamed? = null,
    val vtm: CimaNamed? = null,
    val viasAdministracion: List<CimaNamed> = emptyList(),
    val docs: List<CimaDoc> = emptyList(),
    val atcs: List<CimaAtc> = emptyList(),
    val principiosActivos: List<CimaIngredient> = emptyList(),
    val excipientes: List<CimaIngredient> = emptyList(),
    val presentaciones: List<CimaPresentation> = emptyList()
)
