package com.habiba.moviesapp.viewModels.mainScreenViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.moviesapp.useCases.mainScreenUseCases.ConnectionCheckUseCase
import com.habiba.moviesapp.useCases.mainScreenUseCases.GetMoviesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch



// we have to make a feature enhancement :
// " view model depends on  interface not implementation of use case"
// by koin
class MovieViewModel (
    private val getMoviesUseCase: GetMoviesUseCase,
    private val connectionCheckUseCase: ConnectionCheckUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(States())
    val state: StateFlow<States> = _state

    init {
        onEvent(Events.IsLoading)
    }

    fun onEvent(event: Events){
        when(event) {
            is Events.IsLoading -> loadMovies()
        }
    }

    fun loadMovies() {
        Log.d("EVENT", "Received event")

        _state.value = _state.value.copy(
            isLoading = true,
            noInternet = false,
            error = null
        )

        val connection = connectionCheckUseCase()

        if (connection)
        {
            viewModelScope.launch {
                try {
                    val movies = getMoviesUseCase()
                    _state.value = _state.value.copy(
                        moviesList = movies,
                        isLoading = false,
                        noInternet = false,
                        error = null
                    )
                } catch (e: Exception) {
                    _state.value = _state.value.copy(
                        error = e.message ?: "Error happened",
                        isLoading = false
                    )
                }
            }
        }
        else
        {
            _state.value = _state.value.copy(
                noInternet = true,
                isLoading = false
            )
        }
    }
}



















//// by hilt
//@HiltViewModel
//class MovieViewModel @Inject constructor(
//    private val getMoviesUseCase: GetMoviesUseCase,
//    private val connectionCheckUseCase: ConnectionCheckUseCase
//) : ViewModel() {
//
//    private val _state = MutableStateFlow(States())
//    val state: StateFlow<States> = _state
//
//    fun onEvent(event: Events){
//        when(event) {
//            is Events.IsLoading -> loadMovies()
//        }
//    }
//
//    fun loadMovies() {
//        Log.d("EVENT", "Received event")
//
//        _state.value = _state.value.copy(
//            isLoading = true,
//            noInternet = false,
//            error = null
//        )
//
//        val connection = connectionCheckUseCase()
//
//        if (connection)
//        {
//            viewModelScope.launch {
//                try {
//                    val movies = getMoviesUseCase()
//                    _state.value = _state.value.copy(
//                        moviesList = movies,
//                        isLoading = false,
//                        noInternet = false,
//                        error = null
//                    )
//                } catch (e: Exception) {
//                    _state.value = _state.value.copy(
//                        error = e.message ?: "Error happened",
//                        isLoading = false
//                    )
//                }
//            }
//        }
//        else
//        {
//            _state.value = _state.value.copy(
//                noInternet = true,
//                isLoading = false
//            )
//        }
//    }
//}
//










