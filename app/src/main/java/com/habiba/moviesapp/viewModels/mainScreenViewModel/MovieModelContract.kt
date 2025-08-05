package com.habiba.moviesapp.viewModels.mainScreenViewModel

import com.habiba.moviesapp.data.popularMovies.Movie

sealed class Events(){
    object IsLoading : Events()
}

data class States(
    val isLoading: Boolean = false,
    val moviesList: List<Movie> = emptyList(),
    val noInternet: Boolean = false,
    val error: String? = null
)
