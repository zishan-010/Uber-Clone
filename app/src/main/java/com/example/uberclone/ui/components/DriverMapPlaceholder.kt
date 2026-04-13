package com.example.uberclone.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.uberclone.data.model.Driver

@Composable
fun DriverMapPlaceholder(
    drivers: List<Driver>,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color(0xFFEFF3F6), RoundedCornerShape(24.dp))
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRoundRect(
                color = Color.White,
                style = Stroke(width = 4f)
            )

            drivers.forEach { driver ->
                drawCircle(
                    color = Color.Black,
                    radius = 14f,
                    center = Offset(size.width * driver.x, size.height * driver.y)
                )
            }

            drawCircle(
                color = Color(0xFF22C55E),
                radius = 18f,
                center = Offset(size.width * 0.5f, size.height * 0.55f)
            )
        }

        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = null,
            tint = Color.Red,
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            text = "Map Preview",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.TopStart)
        )
    }
}