package com.example.apimvmapp.ui.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apimvmapp.data.repository.DogRepository
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    private val repository = DogRepository()

    var imageUrl by mutableStateOf("")
        private set

    init {
        getRandomDog()
    }

    fun getRandomDog() {
        viewModelScope.launch {
            try {
                imageUrl = repository.getRandomDog().message
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}