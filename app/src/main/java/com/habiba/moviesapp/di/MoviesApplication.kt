package com.habiba.moviesapp.di

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin


// by koin
class MoviesApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            // in hilt just by adding : @ApplicationContext we can get it directly " bec it based on dagger which is a library in android jetpack"
            // koin we have to pass it manually as it a pure kotlin library for compose
            androidContext(this@MoviesApplication)
            modules(
                sharedAppModule,
                mainScreenModule,
                detailsScreenModule
            )
        }
    }
}




//@HiltAndroidApp
//
//class MoviesApplication : Application()