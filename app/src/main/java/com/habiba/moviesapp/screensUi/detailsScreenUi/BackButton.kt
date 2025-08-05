package com.habiba.moviesapp.screensUi.detailsScreenUi

import android.R.attr.onClick
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import com.habiba.moviesapp.R
import com.habiba.moviesapp.ui.theme.Purple80

@Composable
fun BackButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .padding(start = dimensionResource(R.dimen.btn_padding),top= dimensionResource(R.dimen.btn_padding))
            .size(dimensionResource(R.dimen.back_btn_size))
            .background(color = Purple80.copy(alpha = 0.4f), shape = CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.ArrowBackIosNew,
            contentDescription = "",
            tint = Color.White
        )
    }
}