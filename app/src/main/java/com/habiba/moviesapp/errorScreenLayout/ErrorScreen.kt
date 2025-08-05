package com.habiba.moviesapp.errorScreenLayout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.habiba.moviesapp.R
import com.habiba.moviesapp.ui.theme.Purple40
import com.habiba.moviesapp.ui.theme.Typography


@Composable
fun AnimationScreen(
    onRetry: () -> Unit ={},
    title: String,
    subTitle: String,
    button: Boolean,
    animation: Int
){
    Column(
            modifier = Modifier.fillMaxSize()
                .background(Color.Black),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.nointernetVerticalgap)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LottieAnimationExample(animation)
        Text(
            text = title,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = Typography.bodyLarge
        )
        Text(
            text = subTitle,
            modifier = Modifier.fillMaxWidth(),
            style = Typography.bodySmall,
            color = Color.White,
            textAlign = TextAlign.Center,

            )
        if(button) {
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple40,
                    contentColor = Color.White
                ),
                onClick = onRetry

            ) {
                Text(
                    text = stringResource(R.string.try_again_btn)
                )
            }
        }
    }
}


@Composable
fun LottieAnimationExample(animation: Int) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(animation))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        speed = 0.7f
//        iterations = LottieConstants.IterateForever
    )

    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = Modifier.size(250.dp)
    )
}