package com.demo.mviapplication.view.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.demo.mviapplication.IdleScreen
import com.demo.mviapplication.view.MainState
import com.demo.mviapplication.view.MainViewModel
import kotlinx.coroutines.delay
//Stateless (handles states UI)
@Composable
fun SearchContent(
    uiState: MainState,
    searchText: String,
    onSearchChange: (String) -> Unit,
    data: List<String>
) {
    when (uiState) {
        is MainState.Loading -> {
            CircularProgressIndicator()
        }
        is MainState.Error -> {
            ErrorView(uiState.error)
        }
        is MainState.Idle,
        is MainState.Success<*> -> {
            SearchScreen(
                searchValue = searchText,
                onValueChange = onSearchChange,
                data = data
            )
        }
    }
}
@Composable
fun SearchScreen(
    searchValue: String,
    onValueChange: (String) -> Unit,
    data: List<String>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        TextField(
            value = searchValue,
            onValueChange = onValueChange,
            placeholder = { Text("Search fruits...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(data) { item ->
                ItemScreen(item)
            }
        }
    }
}

@Composable
fun ItemScreen1(fruit: String) {
    Column(
        modifier = Modifier
            .padding(vertical = 8.dp)
            .clickable{}
    ) {
        Text(
            text = fruit,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}
//using filter and LaunchedEffect
@Composable
fun SearchScreenData() {
    val fruits = listOf("Apple", "Banana", "Mango", "Orange", "Grapes", "Kiwi")
    //val result = listOf("Apple") dynamically we are find out in below
    var searchText by remember { mutableStateOf("") }
    var filteredList by remember { mutableStateOf(fruits) }
    LaunchedEffect(searchText) {
        delay(500)
        filteredList = if (searchText.isEmpty()) {
            fruits
        } else {
            fruits.filter {
                it.contains(searchText, ignoreCase = true)
            }
        }
    }
    SearchScreen(
        searchValue = searchText,
        onValueChange = { searchText = it },
        data = filteredList
    )
}
//using flow+debounce(Stateful (ONLY logic))
@Composable
fun SearchScreenVM(viewModel: SearchViewModel = viewModel()) {

    val searchText by viewModel.searchText.collectAsState()
    val filteredList by viewModel.filteredList.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchFruits()
    }

    // 👇 Pass EVERYTHING down
    SearchContent(
        uiState = uiState,
        searchText = searchText,
        onSearchChange = { viewModel.onSearchChange(it) },
        data = filteredList
    )
}
@Composable
fun ErrorView(message: String?) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message ?: "Something went wrong",
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Please try again",
            color = Color.Gray
        )
    }
}
@Composable
fun FruitList(data: List<String>) {

    LazyColumn {
        items(data) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF5F7FA)
                )
            ) {
                Text(
                    text = item,
                    modifier = Modifier.padding(16.dp),
                    fontSize = 16.sp
                )
            }
        }
    }
}
@Composable
fun ItemScreen(fruit: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F7FA)
        )
    ) {
        Text(
            text = fruit,
            modifier = Modifier.padding(16.dp)
        )
    }
}