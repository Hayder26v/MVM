package com.example.apimvmapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apimvmapp.data.model.PokemonItem
import com.example.apimvmapp.data.repository.PokemonRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.*

class PokemonViewModel : ViewModel() {

    private val repository = PokemonRepository()

    var pokemonList by mutableStateOf<List<PokemonItem>>(emptyList())
        private set

    init {
        loadPokemon()
    }

    private fun loadPokemon() {
        viewModelScope.launch {
            try {
                pokemonList = repository.getPokemonList().results
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}