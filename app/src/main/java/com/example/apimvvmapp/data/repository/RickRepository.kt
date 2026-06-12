package com.example.apimvmapp.data.repository

import com.example.apimvmapp.data.remote.RetrofitInstance

class RickRepository {

    suspend fun getCharacters() =
        RetrofitInstance.rickApi.getCharacters()
}