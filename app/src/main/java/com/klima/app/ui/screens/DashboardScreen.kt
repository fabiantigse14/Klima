package com.klima.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.klima.app.ui.components.GlassCard
import com.klima.app.ui.components.SquircleShape
import com.klima.app.ui.theme.NeonLeaf

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Resumen",
            style = MaterialTheme.typography.displayLarge,
            color = Color.White,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Hero: Activity Ring
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {
            ActivityRing(percentage = 0.65f)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "12.5",
                    style = MaterialTheme.typography.displayLarge,
                    color = NeonLeaf,
                    fontSize = 48.sp
                )
                Text(
                    text = "kg CO2",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Bento Grid Widgets
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                MetricCard(
                    icon = Icons.Default.DirectionsCar,
                    value = "32 km",
                    label = "Recorridos"
                )
            }
            item {
                MetricCard(
                    icon = Icons.Default.ElectricBolt,
                    value = "4.2 kWh",
                    label = "Energía"
                )
            }
            item {
                MetricCard(
                    icon = Icons.Default.Forest,
                    value = "2",
                    label = "Árboles"
                )
            }
        }
    }
}

@Composable
fun MetricCard(icon: androidx.compose.ui.graphics.vector.ImageVector, value: String, label: String) {
    GlassCard(
        modifier = Modifier
            .height(120.dp)
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NeonLeaf,
                modifier = Modifier.size(24.dp)
            )
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun ActivityRing(
    percentage: Float,
    radius: Dp = 120.dp,
    strokeWidth: Dp = 20.dp,
    color: Color = NeonLeaf
) {
    val animatedPercentage by animateFloatAsState(
        targetValue = percentage,
        animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
        label = "RingAnimation"
    )

    Canvas(modifier = Modifier.size(radius * 2)) {
        // Background Ring
        drawArc(
            color = color.copy(alpha = 0.2f),
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
        )
        // Foreground Ring
        drawArc(
            color = color,
            startAngle = -90f,
            sweepAngle = 360 * animatedPercentage,
            useCenter = false,
            style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
        )
    }
}
