package com.example.atlantik_android.navigation

import com.example.atlantik_android.modele.Reservation

sealed class Destination(val route: String) {
    object Accueil : Destination("accueil")
    object Liste : Destination("liste")
    object Detail : Destination("detail/{reference}"){
        fun creerRoute(reference: Reservation) = "detail/$reference"
    }
    object Ajout : Destination("ajout")
}