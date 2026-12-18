package com.example.atlantik_android.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
/*
@Serializable
data class Reservation (
    val numero_resa : Int,
    val date_resa : String,
    val lieu_depart : String,
    val lieu_arrivee : String,
    val heure_depart : String,
    val heure_arrivee : String,
    val status : String
)

*/

@Serializable
data class Reservation(
    @SerialName("NORESERVATION") val nORESERVATION: String,
    @SerialName("NOTRAVERSEE") val nOTRAVERSEE: String,
    @SerialName("NOCLIENT") val nOCLIENT: String,
    @SerialName("DATEHEURE") val dATEHEURE: String,
    @SerialName("MONTANTTOTAL") val mONTANTTOTAL: String,
    @SerialName("PAYE") val pAYE: String,
    @SerialName("MODEREGLEMENT") val mODEREGLEMENT: String? = null
)

