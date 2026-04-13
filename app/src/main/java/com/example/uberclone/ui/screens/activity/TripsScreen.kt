package com.example.uberclone.ui.screens.activity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uberclone.viewmodel.RideViewModel

@Composable
fun TripsScreen(
    paddingValues: PaddingValues,
    rideViewModel: RideViewModel
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(text = "Recent trips", style = MaterialTheme.typography.headlineMedium)
        }

        items(rideViewModel.pastTrips) { trip ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "${trip.pickup} → ${trip.dropoff}")
                    Text(text = trip.rideType)
                    Text(text = "₹${trip.price.toInt()} • ${trip.status}")
                }
            }
        }
    }
}