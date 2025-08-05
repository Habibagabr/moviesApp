package com.habiba.moviesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.habiba.moviesapp.navigation.Navigation
import com.habiba.moviesapp.ui.theme.MoviesAppTheme

//@AndroidEntryPoint in hilt use this <--

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAppTheme {
                val navController = rememberNavController()

                Navigation(navController = navController)


            }

        }
    }
}













//                Column(
//                    modifier = Modifier.fillMaxSize()
//                        .background(Color.Black)
//                        .padding(top= dimensionResource(R.dimen.toppaddingmain), start = dimensionResource(R.dimen.startpaddingmain))
//                ) {
//                    DetailsScreen(
//                        movieData = mockMovieDetailsScreenData
//                    )
//                }

                // why we couldn't take the instance of this view model outside the set content like hilt ?
                // hilt built based on " android jetpack so its scope is android life cycle " which have the awareness of the life cycle and context

                // koinViewModel is compose function so it can't have the awareness of the life cycle and scope out side the set content :
                // as ( compose can be only called inside compose )

                // can we using koin with xml ??

//                val movieViewModel: MovieViewModel = koinViewModel()
//                val state by movieViewModel.state.collectAsState()
//                Column(
//                    modifier = Modifier.fillMaxSize()
//                        .background(Color.Black)
//                        .padding(top= dimensionResource(R.dimen.toppaddingmain), start = dimensionResource(R.dimen.startpaddingmain))
//                ) {
//                    LaunchedEffect(Unit) {
//                        movieViewModel.onEvent(Events.IsLoading)
//                    }
//
//                    MainScreen(state,onEvent = movieViewModel::onEvent)
//
//
//                }


