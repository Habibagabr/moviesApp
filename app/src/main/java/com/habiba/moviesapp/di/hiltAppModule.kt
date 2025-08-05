//package com.habiba.moviesapp.Di
//
//import android.content.Context
//import com.habiba.moviesapp.Api.ApiServices
//import com.habiba.moviesapp.constants.Constants
//import com.habiba.moviesapp.Repository.MovieRepository
//import com.habiba.moviesapp.Repository.MovieRepositoryImpl
//import com.habiba.moviesapp.networkUtilities.NetworkCheckingImplement
//import com.habiba.moviesapp.netwotkUtilities.NetworkCheckingInterface
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.android.qualifiers.ApplicationContext
//import dagger.hilt.components.SingletonComponent
//import retrofit2.Retrofit
//import javax.inject.Singleton
//import retrofit2.converter.gson.GsonConverterFactory
//
//@Module
//@InstallIn(SingletonComponent::class)
//object AppModule {
//
//    @Provides
//    fun provideBaseUrl() = Constants.BASE_URL
//
//    @Provides
//    @Singleton
//    fun provideRetrofit(baseUrl: String): Retrofit {
//        return Retrofit.Builder()
//            .baseUrl(baseUrl)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//    }
//
//    @Provides
//    @Singleton
//    fun provideApiService(retrofit: Retrofit): ApiServices {
//        return retrofit.create(ApiServices::class.java)
//    }
//
//    @Provides
//    @Singleton
//    fun provideRepository(apiService: ApiServices): MovieRepository {
//        return MovieRepositoryImpl(apiService)
//    }
//
//    @Provides
//    @Singleton
//    fun provideNetworkChecker(
//        @ApplicationContext context: Context
//    ): NetworkCheckingInterface {
//        return NetworkCheckingImplement(context)
//
//    }
//}
