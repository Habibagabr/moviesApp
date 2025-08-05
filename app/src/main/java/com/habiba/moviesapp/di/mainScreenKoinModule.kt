package com.habiba.moviesapp.di

import com.habiba.moviesapp.constants.ApiConstants
import com.habiba.moviesapp.useCases.mainScreenUseCases.GetMoviesUseCase
import com.habiba.moviesapp.viewModels.mainScreenViewModel.MovieViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val mainScreenModule = module {

    // when we require MovieViewModel  :         < - viewModel make it single for the component use it  & aware with the lifecycle
    // go to each parameter it needs and get its instance from the module too
    viewModel {
        MovieViewModel(
            connectionCheckUseCase = get(),
            getMoviesUseCase = get()
        )
    }


    //for retrofit object " used by get movies use case "
    single {
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }


    // get movies use case
    // get movies use case depends on #Interface# from the repository
    single<GetMoviesUseCase> { GetMoviesUseCase(repository = get()) } // can be removes <>








}