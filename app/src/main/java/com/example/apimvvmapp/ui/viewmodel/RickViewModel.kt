package com.example.apimvmapp.ui.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apimvmapp.data.model.Character
import com.example.apimvmapp.data.repository.RickRepository
import kotlinx.coroutines.launch

class RickViewModel : ViewModel() {

    private val repository = RickRepository()

    var characters by mutableStateOf<List<Character>>(emptyList())
        private set

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            try {
                characters = repository.getCharacters().results
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}