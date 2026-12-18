//package com.sio22.erabelais.ecrans
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import com.sio22.erabelais.viewmodel.ReservationViewModel
//import coil.compose.AsyncImage
//
//@Composable
//fun EcranDetailReservation(reservationId: String, viewModel: ReservationViewModel, retourListe: () -> Unit) {
//    LaunchedEffect(reservationId) {
//        viewModel.chargerProduitDetail(reservationId)
//    }
//
//    val produit by viewModel.reservationDetail.collectAsState()
//    val isLoading by viewModel.isLoadingDetail.collectAsState()
//
//    Column(
//        modifier = Modifier.fillMaxSize().padding(16.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(text = "Détail de la reservation", style = MaterialTheme.typography.headlineMedium)
//        Spacer(modifier = Modifier.height(16.dp))
//        when {
//            isLoading -> {
//                // Indicateur de chargement (Spinner)
//                CircularProgressIndicator()
//            }
//            produit != null -> {
//                Text(text = "Référence : ${produit!!.reference}", style = MaterialTheme.typography.bodyLarge)
//                Text(text = "Libellé : ${produit!!.libelle}", style = MaterialTheme.typography.bodyLarge)
//                Text(text = "Prix HT : ${produit!!.prixHt} €", style = MaterialTheme.typography.bodyLarge)
//                Text(text = "En stock : ${produit!!.quantiteEnStock}", style = MaterialTheme.typography.bodyLarge)
////                Text(text = "Image : ${produit!!.image ?: "Aucune"}", style = MaterialTheme.typography.bodyLarge)
//                if (produit!!.image != null) {
//                    AsyncImage(
//                        model = "http://10.0.2.2:8080/assets/images/${produit!!.image}",
//                        contentDescription = "Image du produit ${produit!!.libelle}",
//                        modifier = Modifier
//                            .size(150.dp)
//                            .padding(vertical = 8.dp)
//                    )
//                } else {
//                    Text(text = "Image : Aucune", style = MaterialTheme.typography.bodyLarge)
//                }
//            }
//            else -> {
//                Text(text = "Aucun produit trouvé ou erreur de chargement.")
//            }
//        }
//        Spacer(modifier = Modifier.height(24.dp))
//        Button(onClick = retourListe) {
//            Text(text = "Retour à la liste")
//        }
//    }
//}