package com.demo.mviapplication.view.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.mviapplication.view.MainState
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SearchViewModel(): ViewModel() {
    private val fruits = listOf(
        "Apple", "Banana", "Mango", "Orange", "Grapes", "Kiwi"
    )

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText

    private val _uiState = MutableStateFlow<MainState>(MainState.Idle)
    val uiState = _uiState

    @OptIn(FlowPreview::class)
    val filteredList = _searchText
        .debounce(500)
        .map { query ->
            if (query.isEmpty()) fruits
            else fruits.filter { it.contains(query, true) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), fruits)

    fun onSearchChange(text: String) {
        _searchText.value = text
    }

    fun fetchFruits() {
        viewModelScope.launch {
            _uiState.value = MainState.Loading

            try {
                delay(1000)

                _uiState.value = MainState.Success(fruits)

            } catch (e: Exception) {
                _uiState.value = MainState.Error(e.message)
            }
        }
    }
}