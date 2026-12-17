package com.indioalba.moviesapp.ui.screens.home

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.data.MoviesRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val errorMessage: String? = null,
        val movies: List<Movie> = emptyList()
    )

    var state by mutableStateOf(UiState())
        private set

    private val moviesRepository = MoviesRepository()

    init {
        viewModelScope.launch {
            state = UiState(isLoading = true)
            state = try {
                val movies = moviesRepository.fetchPopularMovies()
                Log.d("TMDB", "Recibidas ${movies.size} películas")
                UiState(movies = movies)
            } catch (e: Exception) {
                Log.e("TMDB", "Error al cargar películas", e)
                UiState(errorMessage = e.message)
            }
        }
    }
}