package com.habiba.moviesapp.repository

import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieCastAndCrew.Crew
import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendations
import com.habiba.moviesapp.data.movieReviews.MovieReview
import com.habiba.moviesapp.data.popularMovies.Movie


interface MovieRepository {
    suspend fun getMovies(): List<Movie>
    suspend fun getMovieDetails(movieId: Int?):MovieDetailsResponse
    suspend fun getMovieCrew(movieId: Int):List<Crew>
    suspend fun getMovieCast(movieId: Int):List<Cast>
    suspend fun getMovieReview(movieId: Int):List<MovieReview>
    suspend fun getMovieRecommendation(movieId: Int):List<MovieRecommendations>

}

