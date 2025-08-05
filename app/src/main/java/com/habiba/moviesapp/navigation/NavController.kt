// Navigation.kt
package com.habiba.moviesapp.navigation

import android.annotation.SuppressLint
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.habiba.moviesapp.screensUi.detailsScreenUi.DetailsScreen
import com.habiba.moviesapp.screensUi.mainScreenUI.MainScreen

@SuppressLint("UnusedSharedTransitionModifierParameter")
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Navigation(navController: NavHostController) {


    SharedTransitionLayout {
        NavHost(navController = navController, startDestination = Routes.Home) {

            composable<Routes.Home>{
                MainScreen(
                    onNavigateToDetails = { id ->
                        navController.navigate(Routes.Details(id))
                    },
                    animatedVisibilityScope = this,

                    )
            }

            composable<Routes.Details>{
                DetailsScreen(
                    {  navController.popBackStack() },
                    animatedVisibilityScope = this,

                    )

            }
        }


    }
}
