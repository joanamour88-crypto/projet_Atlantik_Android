package com.example.atlantik_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.atlantik_android.ecrans.*
import com.example.atlantik_android.ui.theme.Atlantik_AndroidTheme
import com.example.atlantik_android.navigation.Destination
//import com.sio22.erabelais.ecrans.EcranDetailReservation
import com.sio22.erabelais.viewmodel.ReservationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        val ListeReservations = listOf(
//            Reservation(3048, "22/11/2026", "Roscoff", "New York", "8h30", "9h30", "A venir"),
//            Reservation(3048, "22/11/2026", "Roscoff", "New York", "8h30", "9h30", "A venir")
//        )
        setContent { // Début bloc de l'interface graphique (Compose)
            MaterialTheme { // Début bloc du thème général de l'application
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) { // Début bloc du conteneur principal (Surface)

                    val navController = rememberNavController()
                    val reservationViewModel: ReservationViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ) { // Début bloc de configuration du graphe de navigation (routes)

                        composable(Destination.Accueil.route) { // Début bloc route : Écran d'accueil
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Liste.route) },
                                versAjout = { navController.navigate(Destination.Ajout.route) }
                            )
                        } // Fin bloc route : Écran d'accueil

                        composable(Destination.Liste.route) { // Début bloc route : Écran de la liste
                            ListeReservation(
                                viewModel = reservationViewModel,
                                surClicReservation = { reservation ->
                                    navController.navigate(Destination.Detail.creerRoute(reservation))
                                },
                                retourAccueil = { navController.popBackStack() } // dépilement
                            )
                        } // Fin bloc route : Écran de la liste

//                        composable(Destination.Detail.route) {// Début bloc route : Écran de détail
//                                backStackEntry ->
//                            val reference = backStackEntry.arguments?.getString("reference") ?: ""
//
//                            EcranDetailReservation(
//                                produitId = reference,
//                                viewModel = ReservationViewModel,
//                                retourListe = { navController.popBackStack() } // dépilement
//                            )
//                        } // Fin bloc route : Écran de détail

                    } // Fin bloc du NavHost
                } // Fin bloc de la Surface
            } // Fin bloc du MaterialTheme
        } // Fin bloc setContent
//        setContent {
//            Atlantik_AndroidTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Atlantik_AndroidTheme {
        Greeting("Android")
    }
}