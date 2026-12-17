package com.indioalba.moviesapp.data

import com.indioalba.moviesapp.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MoviesRepository {

    suspend fun fetchPopularMovies(): List<Movie> = withContext(Dispatchers.IO) {
        MoviesClient.service.listPopularMovies(BuildConfig.TMDB_API_KEY, "US")
            .results
            .map { it.toDomainMovie() }
    }

    suspend fun searchMovie(texto: String): List<Movie> = withContext(Dispatchers.IO) {
        MoviesClient.service.searchMovies(BuildConfig.TMDB_API_KEY, texto)
            .results
            .map { it.toDomainMovie() }
    }
    suspend fun fetchMovieDetails(movieId: Int): Movie =
        withContext(Dispatchers.IO) {
            MoviesClient.service
                .getMovieDetails(movieId, BuildConfig.TMDB_API_KEY)
                .toDomainMovie()
        }
}

private fun RemoteMovie.toDomainMovie(): Movie = Movie(
    id = id,
    title = title,
    description = overview,
    poster = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" } ?: "",
    originalLanguage = originalLanguage,
    originalTitle = originalTitle,
    releaseDate = releaseDate ?: "",
    popularity = popularity,
    voteAverage = voteAverage
)