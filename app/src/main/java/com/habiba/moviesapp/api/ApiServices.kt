package com.habiba.moviesapp.api

import com.habiba.moviesapp.constants.ApiConstants
import com.habiba.moviesapp.data.movieCastAndCrew.MovieCastandCrewResponse
import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendationsResponse
import com.habiba.moviesapp.data.movieReviews.MovieReviewResponse
import com.habiba.moviesapp.data.popularMovies.MoviesResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiServices {
    @GET(ApiConstants.MOVIE_POPULAR)
    suspend fun getMovies(
        @Query("api_key") apiKey: String = ApiConstants.API_KEY
    ): MoviesResponse

    @GET(ApiConstants.MOVIE_DETAILS)
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int?,
        @Query("api_key") apiKey: String = ApiConstants.API_KEY
    ): MovieDetailsResponse

    @GET(ApiConstants.MOVIE_CREDITS)
    suspend fun  getMovieCrewAndCast(
        @Path ("movie_id")movieId: Int,
        @Query ("api_key") apiKey: String = ApiConstants.API_KEY
    ): MovieCastandCrewResponse

    @GET(ApiConstants.MOVIE_REVIEWS)
    suspend fun  getMovieReviews(
        @Path ("movie_id")movieId: Int,
        @Query ("api_key") apiKey: String = ApiConstants.API_KEY
    ): MovieReviewResponse

    @GET(ApiConstants.MOVIE_RECOMMENDATIONS)
    suspend fun  getMovieRecommendations(
        @Path ("movie_id")movieId: Int,
        @Query ("api_key") apiKey: String = ApiConstants.API_KEY
    ): MovieRecommendationsResponse




}
