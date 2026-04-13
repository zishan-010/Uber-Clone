package com.example.uberclone.data.repository

import com.example.uberclone.data.model.Driver
import com.example.uberclone.data.model.RideOption
import com.example.uberclone.data.model.Trip

class RideRepository {

    fun getNearbyDrivers(): List<Driver> = listOf(
        Driver("1", "Aarav", 4.9, 3, "Toyota Prius", 0.2f, 0.3f),
        Driver("2", "Ishaan", 4.7, 5, "Honda City", 0.7f, 0.4f),
        Driver("3", "Vihaan", 4.8, 2, "Hyundai i20", 0.4f, 0.8f)
    )

    fun getRideOptions(): List<RideOption> = listOf(
        RideOption("go", "Uber Go", "Affordable compact rides", 149.0, 3),
        RideOption("premier", "Premier", "Premium everyday rides", 249.0, 4),
        RideOption("auto", "Auto", "Quick 3-wheeler rides", 99.0, 2)
    )

    fun getPastTrips(): List<Trip> = listOf(
        Trip("t1", "MG Road", "Airport", "Premier", 499.0, "Completed"),
        Trip("t2", "City Mall", "Tech Park", "Uber Go", 189.0, "Completed"),
        Trip("t3", "Railway Station", "Home", "Auto", 129.0, "Completed")
    )
}