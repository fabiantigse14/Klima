package com.klima.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.klima.app.R
import com.klima.app.ui.components.SquircleShape
import com.klima.app.ui.theme.NeonLeaf

@Composable
fun WelcomeScreen(onNavigateToAuth: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Placeholder for the "Hand with Leaf" image
        // Image(painter = painterResource(id = R.drawable.welcome_image), contentDescription = null)
        Box(
            modifier = Modifier
                .size(200.dp)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("🌿", style = MaterialTheme.typography.displayLarge)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Klima",
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )
        Text(
            text = "Deja huella, no carbono",
            style = MaterialTheme.typography.headlineSmall,
            color = NeonLeaf,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
        Text(
            text = "Calcula, comprende y reduce tu huella de carbono de forma sencilla.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 16.dp, bottom = 32.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNavigateToAuth,
            colors = ButtonDefaults.buttonColors(containerColor = NeonLeaf),
            shape = SquircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Comenzar",
                color = Color.Black,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        TextButton(onClick = { /* Login Logic */ }) {
            Text("¿Ya tienes una cuenta? Inicia sesión", color = Color.White.copy(alpha = 0.7f))
        }
    }
}
