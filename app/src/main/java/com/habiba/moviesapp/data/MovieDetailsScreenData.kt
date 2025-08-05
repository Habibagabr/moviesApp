package com.habiba.moviesapp.data

import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieCastAndCrew.Crew
import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendations
import com.habiba.moviesapp.data.movieReviews.MovieReview

data class MovieDetailsScreenData(
    val movieDetails: MovieDetailsResponse,
    val movieCast: List<Cast>,
    val movieCrew: List<Crew>,
    val movieReview: List<MovieReview>,
    val similarMovies:List<MovieRecommendations>
)