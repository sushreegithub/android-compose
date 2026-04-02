package com.demo.mviapplication.api

import com.demo.mviapplication.model.Animal
import retrofit2.http.GET

interface AnimalApi {
    @GET("animal.json")
    suspend fun getAnimal(): List<Animal>
}