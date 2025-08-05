package com.habiba.moviesapp.di

import com.habiba.moviesapp.api.ApiServices
import com.habiba.moviesapp.constants.ApiConstants
import com.habiba.moviesapp.networkUtilities.NetworkCheckingImplement
import com.habiba.moviesapp.netwotkUtilities.NetworkCheckingInterface
import com.habiba.moviesapp.repository.MovieRepository
import com.habiba.moviesapp.repository.MovieRepositoryImpl
import com.habiba.moviesapp.useCases.mainScreenUseCases.ConnectionCheckUseCase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val sharedAppModule = module {

    //for retrofit object " used by use cases "
    single {
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<MovieRepository> { MovieRepositoryImpl(apiService = get()) } // can't be removed <>
    single<ApiServices> { get<Retrofit>().create(ApiServices::class.java) } // can't be removed <>
    single { ConnectionCheckUseCase(networkCheck = get()) }
    single<NetworkCheckingInterface> { NetworkCheckingImplement(context = androidContext()) }

}
