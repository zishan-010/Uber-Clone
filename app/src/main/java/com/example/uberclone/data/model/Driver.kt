package com.example.uberclone.data.model

data class Driver(
    val id: String,
    val name: String,
    val rating: Double,
    val etaMinutes: Int,
    val car: String,
    val x: Float,
    val y: Float
)