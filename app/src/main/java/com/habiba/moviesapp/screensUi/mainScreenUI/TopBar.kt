package com.habiba.moviesapp.screensUi.mainScreenUI

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.habiba.moviesapp.R
import com.habiba.moviesapp.ui.theme.Purple80
import com.habiba.moviesapp.ui.theme.Typography

@Composable
fun TopBar(){
    Text(
        text = stringResource(R.string.app_name),
        style = Typography.titleLarge,
        color = Purple80,
        modifier = Modifier.padding(16.dp)
    )
}