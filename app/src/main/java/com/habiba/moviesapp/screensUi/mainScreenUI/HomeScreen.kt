package com.habiba.moviesapp.screensUi.mainScreenUI

import android.util.Log
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.habiba.moviesapp.viewModels.mainScreenViewModel.Events
import com.habiba.moviesapp.R
import com.habiba.moviesapp.errorScreenLayout.AnimationScreen
import com.habiba.moviesapp.ui.theme.Typography
import com.habiba.moviesapp.viewModels.mainScreenViewModel.MovieViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.MainScreen(
    onNavigateToDetails: (Int) -> Unit = {},
    animatedVisibilityScope: AnimatedVisibilityScope

) {
    val viewModel: MovieViewModel = koinViewModel()
    val state = viewModel.state.collectAsState().value

    Log.d("movies list", state.moviesList.size.toString())

    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.Black)
            .padding(
                top = dimensionResource(R.dimen.toppaddingmain),
                start = dimensionResource(R.dimen.startpaddingmain)
            )
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentPadding = PaddingValues(dimensionResource(R.dimen.screenpadding)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.verticalArrangmetLC)),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.verticalArrangmetLC))
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                TopBar()
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                HomeScreenHeader()
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SearchBar()
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = stringResource(R.string.foryou),
                    style = Typography.titleLarge,
                    color = Color.White,
                    fontSize = dimensionResource(R.dimen.foryou_size).value.sp,
                    modifier = Modifier.padding(dimensionResource(R.dimen.foryoupadding))
                )
            }

            when {
                state.isLoading -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        AnimationScreen(
                            title = "",
                            subTitle = "",
                            button = false,
                            animation = R.raw.loading
                        )
                    }
                }

                state.error != null -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        AnimationScreen(
                            title = "UnExpected Error Occurred",
                            subTitle = state.error,
                            button = false,
                            animation = R.raw.nodata1
                        )
                    }
                }

                state.noInternet -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        AnimationScreen(
                            onRetry = { viewModel.onEvent(Events.IsLoading) },
                            title = stringResource(R.string.noInternet),
                            subTitle = stringResource(R.string.tryagain),
                            button = true,
                            animation = R.raw.nointernet
                        )
                    }
                }

                else -> {
                    items(state.moviesList) { movie ->
                        if (movie.id != null) {
                            MovieItem(
                                movie = movie,
                                onClick = { onNavigateToDetails(movie.id) },
                                modifier = Modifier.sharedElement(
                                    sharedContentState = rememberSharedContentState(movie.id),
                                    animatedVisibilityScope = animatedVisibilityScope,
                                    boundsTransform = { from, to ->
                                        tween(durationMillis = 500)
                                    },
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}



