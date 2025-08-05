package com.habiba.moviesapp.constants

object ApiConstants {
    const val BASE_URL = "https://api.themoviedb.org/3/"
    const val API_KEY = "9274b5b07b4394ab81a184a27bf78356"

    // Endpoints
    const val MOVIE_POPULAR = "movie/popular"
    const val MOVIE_DETAILS = "movie/{movie_id}"
    const val MOVIE_CREDITS = "movie/{movie_id}/credits"
    const val MOVIE_REVIEWS = "movie/{movie_id}/reviews"
    const val MOVIE_RECOMMENDATIONS = "movie/{movie_id}/recommendations"
}