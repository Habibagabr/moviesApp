package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendations
import com.habiba.moviesapp.repository.MovieRepository

class GetMovieRecommendation (
    val repository : MovieRepository
) {
    suspend operator fun invoke(movieId:Int): List<MovieRecommendations> {
        return repository.getMovieRecommendation(movieId)
    }

}