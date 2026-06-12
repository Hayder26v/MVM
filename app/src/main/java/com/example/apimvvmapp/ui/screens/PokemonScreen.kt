package com.example.apimvmapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.apimvmapp.ui.viewmodel.PokemonViewModel

@Composable
fun PokemonScreen(viewModel: PokemonViewModel) {

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(viewModel.pokemonList) { pokemon ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {

                AsyncImage(
                    model = pokemon.getImageUrl(),
                    contentDescription = pokemon.name,
                    modifier = Modifier.size(80.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(text = pokemon.name)
            }
        }
    }
}