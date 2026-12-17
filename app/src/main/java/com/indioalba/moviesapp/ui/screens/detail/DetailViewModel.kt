package com.indioalba.moviesapp.ui.screens.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.data.MoviesRepository
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {

    data class DetailState(
        val movie: Movie? = null,
        val isLoading: Boolean = false,
        val error: String? = null
    )

    private val repository = MoviesRepository()

    var state by mutableStateOf(DetailState())
        private set

    fun loadMovie(movieId: Int) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)

            try {
                val movie = repository.fetchMovieDetails(movieId)

                state = state.copy(
                    movie = movie,
                    isLoading = false
                )
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}
