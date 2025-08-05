package com.habiba.moviesapp.screensUi.detailsScreenUi

import BackBtnAndFilmImage
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import com.habiba.moviesapp.R
import com.habiba.moviesapp.errorScreenLayout.AnimationScreen
import com.habiba.moviesapp.viewModels.detailsScreenViewModel.DetailsViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.DetailsScreen(
    onBackPressed: () -> Unit,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    // in the nav host
    val viewModel: DetailsViewModel = koinViewModel()
    val state by viewModel.state.collectAsState()

    if (state.isLoading) {
        AnimationScreen(
            title = "",
            subTitle = "",
            button = false,
            animation = R.raw.loading
        )
        return
    }

    // Return early if data is missing
    val movie = state.movieDetails?.movieDetails ?: return
    val movieId = movie.id ?: return

    val sharedContentState = rememberSharedContentState(key = movieId)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(
                top = dimensionResource(R.dimen.toppaddingmain),
                start = dimensionResource(R.dimen.startpaddingmain)
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                BackBtnAndFilmImage(
                    onClick = onBackPressed,
                    movieImage = movie.posterPath,
                    modifier = Modifier
                        .sharedElement(
                            sharedContentState = sharedContentState,
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = { _, _ -> tween(500) },
                        )
                )
            }

            item {
                FilmDetails(
                    movieDetails = movie,
                    movieCast = state.movieDetails?.movieCast ?: emptyList(),
                    movieCrew = state.movieDetails?.movieCrew ?: emptyList(),
                    movieSuggested = state.movieDetails?.similarMovies ?: emptyList(),
                    movieReview = state.movieDetails?.movieReview ?: emptyList()
                )
            }
        }
    }
}
