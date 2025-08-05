package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.repository.MovieRepository

class GetMovieDetailsUseCase(
    val repository : MovieRepository
) {
    suspend operator fun invoke(movieId:Int): MovieDetailsResponse {
        return repository.getMovieDetails(movieId)
    }

}