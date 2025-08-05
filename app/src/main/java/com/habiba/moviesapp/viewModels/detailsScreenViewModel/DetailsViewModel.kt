package com.habiba.moviesapp.viewModels.detailsScreenViewModel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.moviesapp.R
import com.habiba.moviesapp.useCases.detailsScreenUseCases.GetDetailsDataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    val getDetailsDataUseCase: GetDetailsDataUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _state = MutableStateFlow(State())
    val state = _state

    init {
        val movieId: Int? = savedStateHandle["movieId"]
        if (movieId != null) {
            loadDetails(movieId)
        } else {
            _state.value = _state.value.copy(error = R.string.null_data)
        }
    }

    private fun loadDetails(movieId: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val details = getDetailsDataUseCase(movieId)
                _state.value = _state.value.copy(
                    isLoading = false,
                    movieDetails = details
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = R.string.unknown_error
                )
            }
        }
    }
}
