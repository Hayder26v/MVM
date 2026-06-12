package com.example.apimvmapp.data.repository

import com.example.apimvmapp.data.remote.RetrofitInstance

class DogRepository {

    suspend fun getRandomDog() =
        RetrofitInstance.dogApi.getRandomDog()

    suspend fun getBreeds() =
        RetrofitInstance.dogApi.getAllBreeds()

    suspend fun getDogByBreed(breed: String) =
        RetrofitInstance.dogApi.getRandomDogByBreed(breed)
}