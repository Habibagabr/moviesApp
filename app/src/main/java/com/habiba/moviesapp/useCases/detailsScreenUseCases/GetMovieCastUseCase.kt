package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.repository.MovieRepository

class GetMovieCastUseCase(
    val repository : MovieRepository
) {
    suspend operator fun invoke(movieId:Int): List<Cast> {
        return repository.getMovieCast(movieId)
    }

}