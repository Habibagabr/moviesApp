package com.habiba.moviesapp.di

import androidx.lifecycle.SavedStateHandle
import com.habiba.moviesapp.useCases.detailsScreenUseCases.*
import com.habiba.moviesapp.viewModels.detailsScreenViewModel.DetailsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val detailsScreenModule = module {

    // ViewModel
    viewModel { (handle: SavedStateHandle) ->
        DetailsViewModel(
            getDetailsDataUseCase = get(),
            savedStateHandle = handle
        )
    }

    // Use Cases for DetailsScreen
    factory { GetDetailsDataUseCase(
        getMovieById = get(),
        getMovieCastUseCase = get(),
        getMovieCrewUseCase = get(),
        getMovieRecommendation = get(),
        getMovieReview = get()
    ) }

    factory { GetMovieById(repository = get()) }
    factory { GetMovieCastUseCase(repository = get()) }
    factory { GetMovieCrewUseCase(repository = get()) }
    factory { GetMovieRecommendation(repository = get()) }
    factory { GetMovieReview(repository = get()) }
}
