package com.demo.mviapplication.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.demo.mviapplication.api.AnimalApi
import com.demo.mviapplication.api.AnimalRepoImpl

class ViewModelFactory(private val api: AnimalApi) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(AnimalRepoImpl(api)) as T
        }
        throw IllegalArgumentException("Unknow class name")
    }
}