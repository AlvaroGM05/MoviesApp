
package com.indioalba.moviesapp.ui.screens.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.data.MoviesRepository
import kotlinx.coroutines.launch

data class SearchState(
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class SearchViewModel : ViewModel() {

    private val repository = MoviesRepository()

    var state by mutableStateOf(SearchState())
        private set

    fun searchMovies(texto: String) {
        if (texto.isBlank()) return

        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)

            try {
                val movies = repository.searchMovie(texto)

                state = state.copy(
                    movies = movies,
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
