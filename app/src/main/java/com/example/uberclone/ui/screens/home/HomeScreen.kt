package com.example.uberclone.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uberclone.ui.components.DriverMapPlaceholder
import com.example.uberclone.ui.components.RideOptionCard
import com.example.uberclone.viewmodel.RideViewModel

@Composable
fun HomeScreen(
    paddingValues: PaddingValues,
    rideViewModel: RideViewModel,
    onBookNow: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Where to?",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        item {
            DriverMapPlaceholder(
                drivers = rideViewModel.nearbyDrivers,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = rideViewModel.pickup,
                    onValueChange = rideViewModel::updatePickup,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Pickup location") }
                )

                OutlinedTextField(
                    value = rideViewModel.dropoff,
                    onValueChange = rideViewModel::updateDropoff,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Dropoff location") }
                )
            }
        }

        item {
            Text(
                text = "Choose a ride",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(rideViewModel.rideOptions) { option ->
            RideOptionCard(
                option = option,
                selected = rideViewModel.selectedRide?.id == option.id,
                onClick = { rideViewModel.selectRide(option) }
            )
        }

        item {
            Button(
                onClick = onBookNow,
                modifier = Modifier.fillMaxWidth(),
                enabled = rideViewModel.selectedRide != null
            ) {
                Text("Book now")
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}