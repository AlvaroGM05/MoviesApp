
package com.indioalba.moviesapp.ui.screens.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.data.movies
import com.indioalba.moviesapp.ui.screens.Screen
import com.indioalba.moviesapp.ui.screens.home.MovieItem

@Composable
fun SearchScreen(
    vm: SearchViewModel = viewModel(),
    onDetailClick: (Movie) -> Unit
) {
    var textoBusqueda by remember {
        mutableStateOf("")
    }

    val state = vm.state

    Screen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = { textoBusqueda = it },
                label = { Text("Buscar película") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            vm.searchMovies(textoBusqueda)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar"
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error?.let {
                Text(text = "Error: $it")
            }

            LazyVerticalGrid(
                modifier = Modifier.weight(1f),
                columns = GridCells.Adaptive(120.dp)
            ) {
                items(movies) { movie ->
                    MovieItem(
                        movie = movie,
                        onClick = {
                            onDetailClick(movie)
                        }
                    )
                }
            }
        }
    }
}

