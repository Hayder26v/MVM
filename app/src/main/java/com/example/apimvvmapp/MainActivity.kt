package com.example.apimvmapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apimvmapp.ui.screens.DogScreen
import com.example.apimvmapp.ui.screens.PokemonScreen
import com.example.apimvmapp.ui.screens.RickScreen
import com.example.apimvmapp.ui.viewmodel.DogViewModel
import com.example.apimvmapp.ui.viewmodel.PokemonViewModel
import com.example.apimvmapp.ui.viewmodel.RickViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val pokemonViewModel = remember { PokemonViewModel() }
            val rickViewModel = remember { RickViewModel() }
            val dogViewModel = remember { DogViewModel() }

            var selectedTab by remember { mutableStateOf(0) }

            Column {

                TabRow(selectedTabIndex = selectedTab) {

                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Pokémon") }
                    )

                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Rick & Morty") }
                    )

                    Tab(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        text = { Text("Perros") }
                    )
                }

                when (selectedTab) {

                    0 -> PokemonScreen(pokemonViewModel)

                    1 -> RickScreen(rickViewModel)

                    2 -> DogScreen(dogViewModel)
                }
            }
        }
    }
}