package com.habiba.moviesapp.viewModels.detailsScreenViewModel

import com.habiba.moviesapp.data.MovieDetailsScreenData


sealed class Event {
    data object LoadDetails : Event()
}

data class State(
    val isLoading: Boolean = false,
    val movieDetails: MovieDetailsScreenData? = null,
    val error: Int? = null
)


