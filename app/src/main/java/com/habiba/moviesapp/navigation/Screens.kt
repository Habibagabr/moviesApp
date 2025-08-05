package com.habiba.moviesapp.navigation

import kotlinx.serialization.Serializable

sealed class Routes{
    @Serializable
    data object Home: Routes()
    @Serializable
    data class Details(val movieId:Int):Routes()

}