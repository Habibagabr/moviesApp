package com.habiba.moviesapp.useCases.detailsScreenUseCases

import com.habiba.moviesapp.data.MovieDetailsScreenData

class GetDetailsDataUseCase(
    private val getMovieById: GetMovieById,
    private val getMovieCastUseCase: GetMovieCastUseCase,
    private val getMovieCrewUseCase: GetMovieCrewUseCase,
    private val getMovieRecommendation: GetMovieRecommendation,
    private val getMovieReview: GetMovieReview

) {
    //use flow + zip operator
    suspend operator fun invoke(movieId:Int): MovieDetailsScreenData{
        val movieDetails = getMovieById(movieId)
        val movieCast=getMovieCastUseCase(movieId)
        val movieCrew = getMovieCrewUseCase(movieId)
        val movieReview= getMovieReview(movieId)
        val movieRecommendations = getMovieRecommendation(movieId)

        return MovieDetailsScreenData(
            movieDetails = movieDetails,
            movieCast = movieCast,
            movieCrew = movieCrew,
            movieReview = movieReview,
            similarMovies = movieRecommendations
        )

    }



}