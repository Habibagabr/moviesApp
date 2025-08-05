package com.habiba.moviesapp.useCases.mainScreenUseCases

import android.util.Log
import com.habiba.moviesapp.data.popularMovies.Movie
import com.habiba.moviesapp.repository.MovieRepository

// use case :
//  its just a class who deal with repo to abstract it from the view model
// why we don't add provide use case in the module  ?
//   - as its simply just a function no logic here we don't have to take object from it
//   - unlike the normal classes , classes we have to take object to deal with its data but here you can just call the function



class GetMoviesUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): List<Movie> {
        val x=repository.getMovies()
        Log.d("list",x.size.toString())
        return x
    }
}


//class GetMoviesUseCase @Inject constructor(
//    private val repository: MovieRepository
//) {
//    suspend operator fun invoke(): List<Movie> {
//        val x=repository.getMovies()
//        Log.d("list",x.size.toString())
//        return x
//    }
//}
