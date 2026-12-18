package com.example.atlantik_android.ecrans

import androidx.compose.foundation.clickable
import com.sio22.erabelais.viewmodel.ReservationViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.atlantik_android.modele.Reservation
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeReservation(
    viewModel: ReservationViewModel,
    surClicReservation: (Reservation) -> Unit,
    retourAccueil: () -> Unit,
//    surClicProduit: Function<Unit>
) {
    var presses by remember { mutableIntStateOf(0) }
    val reservations by viewModel.reservations.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text("Mes réservations") },
                navigationIcon = {
                    IconButton(onClick = retourAccueil) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour à l'accueil"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.primary,
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = "${reservations.size} réservation(s)",
                )
            }
        },
    ) { innerPadding ->
        if (reservations.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Aucune réservation pour le moment")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(reservations, key = { it.nORESERVATION }) { resa ->
                    CarteReservation(
                        reservation = resa,
                        onClick = { surClicReservation(resa) }
                    )
                }
            }
        }
    }
}

@Composable
fun CarteReservation(
    reservation: Reservation,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Réservation n°${reservation.nORESERVATION}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                StatusChip(reservation.pAYE)
            }

            Text(
                text = reservation.dATEHEURE,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TrajetColumn("Départ", reservation.nOCLIENT, reservation.mONTANTTOTAL, Alignment.Start)
                //TrajetColumn("Arrivée", reservation.lieu_arrivee, reservation.heure_arrivee, Alignment.End)
            }
        }
    }
}

@Composable
private fun TrajetColumn(
    titre: String,
    lieu: String,
    heure: String,
    alignment: Alignment.Horizontal
) {
    Column(horizontalAlignment = alignment) {
        Text(
            text = titre,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = lieu, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        Text(text = heure, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun StatusChip(status: String) {
    val (fond, texte) = when (status.lowercase()) {
        "confirmée", "confirmee", "validée", "validee" -> Color(0xFFD7F5DD) to Color(0xFF1B7A33)
        "en attente" -> Color(0xFFFFF0CC) to Color(0xFF9A6B00)
        "annulée", "annulee" -> Color(0xFFFFD9D9) to Color(0xFFB3261E)
        else -> Color(0xFFE3E3E3) to Color(0xFF444444)
    }
    Surface(color = fond, shape = RoundedCornerShape(50)) {
        Text(
            text = status,
            color = texte,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}