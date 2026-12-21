package com.example.navigationadibidea

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigationadibidea.ui.theme.NavigationAdibideaTheme

@Composable
fun LehenengoLeihoa (
    datuakBistaratu:(String, Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "PAG 2ko MODULUAK", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { datuakBistaratu("PMDM", 120) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Bistaratu PMDM")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { datuakBistaratu("Datu Atzipena", 140) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Bistaratu Datu Atzipena")
        }
    }
}

@Composable
fun BigarrenLeihoa(
    moduluIzena: String,
    orduak: Int,
    atzeraJoan: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = moduluIzena, style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Duración: $orduak horas", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(onClick = atzeraJoan) {
            Text("Volver atrás")
        }
    }
}