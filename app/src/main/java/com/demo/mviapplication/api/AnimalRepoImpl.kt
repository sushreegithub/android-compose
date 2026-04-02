package com.demo.mviapplication.api

class AnimalRepoImpl(private val api: AnimalApi) {
    suspend fun getAnimals() = api.getAnimal()
}