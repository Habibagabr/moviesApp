package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.movieCastAndCrew.Crew
import com.habiba.moviesapp.repository.MovieRepository

class GetMovieCrewUseCase(
    val repository: MovieRepository
) {
    suspend operator fun invoke(movieId:Int):List<Crew>{
        return repository.getMovieCrew(movieId)
    }
}