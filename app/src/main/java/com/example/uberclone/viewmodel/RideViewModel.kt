package com.example.uberclone.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.uberclone.data.model.Driver
import com.example.uberclone.data.model.RideOption
import com.example.uberclone.data.model.Trip
import com.example.uberclone.data.repository.RideRepository

class RideViewModel(
    private val repository: RideRepository = RideRepository()
) : ViewModel() {

    var pickup by mutableStateOf("")
        private set

    var dropoff by mutableStateOf("")
        private set

    var selectedRide by mutableStateOf<RideOption?>(null)
        private set

    var currentTrip by mutableStateOf<Trip?>(null)
        private set

    val nearbyDrivers: List<Driver> = repository.getNearbyDrivers()
    val rideOptions: List<RideOption> = repository.getRideOptions()
    val pastTrips: List<Trip> = repository.getPastTrips()

    fun updatePickup(value: String) {
        pickup = value
    }

    fun updateDropoff(value: String) {
        dropoff = value
    }

    fun selectRide(option: RideOption) {
        selectedRide = option
    }

    fun bookRide() {
        val ride = selectedRide ?: return
        currentTrip = Trip(
            id = System.currentTimeMillis().toString(),
            pickup = pickup.ifBlank { "Current Location" },
            dropoff = dropoff.ifBlank { "Destination" },
            rideType = ride.title,
            price = ride.price,
            status = "Driver arriving in ${ride.etaMinutes} min"
        )
    }

    fun clearBooking() {
        currentTrip = null
        selectedRide = null
    }
}