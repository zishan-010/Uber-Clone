package com.example.uberclone.data.model

data class Trip(
    val id: String,
    val pickup: String,
    val dropoff: String,
    val rideType: String,
    val price: Double,
    val status: String
)