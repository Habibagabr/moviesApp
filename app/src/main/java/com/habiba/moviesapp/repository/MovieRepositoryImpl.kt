package com.habiba.moviesapp.repository

import com.habiba.moviesapp.api.ApiServices
import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieCastAndCrew.Crew
import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendations
import com.habiba.moviesapp.data.movieReviews.MovieReview
import com.habiba.moviesapp.data.popularMovies.Movie


class MovieRepositoryImpl(
    private val apiService: ApiServices
) : MovieRepository {
    override suspend fun getMovies(): List<Movie> {
        return apiService.getMovies().results?:listOf()
    }

    override suspend fun getMovieDetails(movieId: Int?): MovieDetailsResponse {
       return apiService.getMovieDetails(movieId)
    }

    override suspend fun getMovieCrew(movieId: Int): List<Crew> {
        return apiService.getMovieCrewAndCast(movieId).crew as List<Crew>

    }

    override suspend fun getMovieCast(movieId: Int): List<Cast> {
        return apiService.getMovieCrewAndCast(movieId).cast as List<Cast>
    }

    override suspend fun getMovieReview(movieId: Int): List<MovieReview> {
        return apiService.getMovieReviews(movieId).results as List<MovieReview>
    }

    override suspend fun getMovieRecommendation(movieId: Int): List<MovieRecommendations> {
        return  apiService.getMovieRecommendations(movieId).results as List<MovieRecommendations>
    }
}




//class MovieRepositoryImpl @Inject constructor(
//    private val apiService: ApiServices
//) : MovieRepository {
//    override suspend fun getMovies(): List<Movie> {
//        return apiService.getMovies().results?:listOf()
//    }
//}
//
