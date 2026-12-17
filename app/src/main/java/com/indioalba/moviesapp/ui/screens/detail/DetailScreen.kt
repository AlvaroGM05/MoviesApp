package com.indioalba.moviesapp.ui.screens.detail

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.indioalba.moviesapp.R
import com.indioalba.moviesapp.data.movies
import com.indioalba.moviesapp.ui.screens.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    movieId: Int,
    onBackClick: () -> Unit,
    vm: DetailViewModel = viewModel()
) {
    val state = vm.state

    LaunchedEffect(movieId) {
        vm.loadMovie(movieId)
    }
    val movie = state.movie ?: return
    Screen {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = movie.title) },
                    navigationIcon = {
                        IconButton(onClick = {onBackClick()}) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Navigate Back"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = movie.poster,
                    contentDescription = movie.title,
                    placeholder = painterResource(R.drawable.ic_launcher_background),
                    contentScale = ContentScale.Crop,
                    onError = { Log.e("Coil", "Image load failed - " + "" + it.result.throwable) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16/9f)
                )
                Text(
                    text = movie.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Column(modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .background(color = Color.LightGray)
                ) {
                    Text(text = "Original language: ${movie.originalLanguage}" , style = MaterialTheme.typography.titleMedium)
                    Text(text = "Original title: ${movie.originalTitle}" , style = MaterialTheme.typography.titleMedium)
                    Text(text = "Release date: ${movie.releaseDate}" , style = MaterialTheme.typography.titleMedium)
                    Text(text = "Popularity: ${movie.popularity}" , style = MaterialTheme.typography.titleMedium)
                    Text(text = "Vote average: ${movie.voteAverage}" , style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}