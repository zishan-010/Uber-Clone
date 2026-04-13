package com.example.uberclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.uberclone.ui.navigation.AppNavGraph
import com.example.uberclone.ui.theme.UberCloneTheme
import com.example.uberclone.viewmodel.RideViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            UberCloneTheme {
                val rideViewModel: RideViewModel = viewModel()
                AppNavGraph(rideViewModel = rideViewModel)
            }
        }
    }
}