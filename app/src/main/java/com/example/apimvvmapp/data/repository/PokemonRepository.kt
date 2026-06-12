package com.example.apimvmapp.data.repository

import com.example.apimvmapp.data.remote.RetrofitInstance

class PokemonRepository {

    suspend fun getPokemonList() =
        RetrofitInstance.pokemonApi.getPokemonList()

    suspend fun getPokemonDetail(name: String) =
        RetrofitInstance.pokemonApi.getPokemonDetail(name)
}