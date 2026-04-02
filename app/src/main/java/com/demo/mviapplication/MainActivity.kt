package com.demo.mviapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import coil.annotation.ExperimentalCoilApi
import coil.compose.rememberImagePainter
import com.demo.mviapplication.api.AnimalService
import com.demo.mviapplication.model.Animal
import com.demo.mviapplication.ui.theme.MviApplicationTheme
import com.demo.mviapplication.view.MainIntent
import com.demo.mviapplication.view.MainState
import com.demo.mviapplication.view.MainViewModel
import com.demo.mviapplication.view.ViewModelFactory
import com.demo.mviapplication.view.screens.search.SearchScreenVM
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var mainViewModel: MainViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       /* mainViewModel = ViewModelProviders
            .of(this, ViewModelFactory(AnimalService.api))
            .get(MainViewModel::class.java)*/
        mainViewModel = ViewModelProvider(
            this,
            ViewModelFactory(AnimalService.api)
        )[MainViewModel::class.java]
        val onBtnClick: () -> Unit = {
            lifecycleScope.launch {
                mainViewModel.userIntent.send(MainIntent.FetchAnimals)
            }
        }
        setContent {
            MviApplicationTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    //MainScreen(vm = mainViewModel, onBtnClick)
                    SearchScreenVM()
                }
            }
        }
    }
}

@Composable
fun MainScreen(vm: MainViewModel, onBtnClick: () -> Unit) {
    val state = vm.state.value
    when (state) {
        is MainState.Idle -> IdleScreen(onBtnClick)
        is MainState.Loading -> LoadingScreen()
        is MainState.Success<*> -> AnimalListScreen(state.data as List<Animal>)
        is MainState.Error -> {
            IdleScreen(onBtnClick)
            Toast.makeText(LocalContext.current, state.error, Toast.LENGTH_LONG).show()
        }
    }
}

@Composable
fun LoadingScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun IdleScreen(onBtnClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = onBtnClick) {
            Text(text = "Fetch Animals")
        }
    }
}

@Composable
fun AnimalListScreen(animal: List<Animal>) {
    LazyColumn {
        items(items = animal) {
            AnimalItem(it)
            HorizontalDivider(
                color = Color.LightGray,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

@OptIn(ExperimentalCoilApi::class)
@Composable
fun AnimalItem(animals: Animal) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        val url = AnimalService.BASE_URL + animals.image
        val painter = rememberImagePainter(data = url)
        Image(
            painter = painter,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            contentScale = ContentScale.FillHeight
        )
        Column(modifier = Modifier.fillMaxSize().padding(start = 4.dp)) {
            Text(text = animals.name, fontWeight = FontWeight.Bold)
            Text(text = animals.location)
        }
    }
}
