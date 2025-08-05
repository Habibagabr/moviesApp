package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieReviews.MovieReview
import com.habiba.moviesapp.repository.MovieRepository

class GetMovieReview (
    val repository : MovieRepository
) {
    suspend operator fun invoke(movieId:Int): List<MovieReview> {
        return repository.getMovieReview(movieId)
    }

}