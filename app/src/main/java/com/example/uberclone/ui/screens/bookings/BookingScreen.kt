package com.example.uberclone.ui.screens.bookings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uberclone.viewmodel.RideViewModel

@Composable
fun BookingScreen(
    paddingValues: PaddingValues,
    rideViewModel: RideViewModel,
    onBackHome: () -> Unit
) {
    if (rideViewModel.currentTrip == null) {
        rideViewModel.bookRide()
    }

    val trip = rideViewModel.currentTrip

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Your ride", style = MaterialTheme.typography.headlineMedium)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Pickup: ${trip?.pickup.orEmpty()}")
                Text("Dropoff: ${trip?.dropoff.orEmpty()}")
                Text("Ride Type: ${trip?.rideType.orEmpty()}")
                Text("Fare: ₹${trip?.price?.toInt() ?: 0}")
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = trip?.status.orEmpty(),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        Button(
            onClick = {
                rideViewModel.clearBooking()
                onBackHome()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel ride")
        }
    }
}