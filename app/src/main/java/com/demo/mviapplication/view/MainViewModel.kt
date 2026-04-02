package com.demo.mviapplication.view

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.mviapplication.api.AnimalRepoImpl
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repo: AnimalRepoImpl): ViewModel() {
    val userIntent = Channel<MainIntent>(Channel.UNLIMITED)
    var state = mutableStateOf<MainState>(MainState.Idle)
        private set

    init {
        handleIntent()
    }
    private fun handleIntent(){
        viewModelScope.launch {
            userIntent.consumeAsFlow().collect { collection->
                when(collection){
                    is MainIntent.FetchAnimals ->fetchAnimals()
                }
            }
        }
    }
    private fun fetchAnimals(){
        viewModelScope.launch {
            state.value = MainState.Loading
            state.value = try {
                MainState.Success(repo.getAnimals())
            } catch (e: Exception){
                MainState.Error(e.localizedMessage)
            }
        }
    }
}