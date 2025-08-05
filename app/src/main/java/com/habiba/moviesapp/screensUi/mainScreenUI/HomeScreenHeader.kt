package com.habiba.moviesapp.screensUi.mainScreenUI

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.habiba.moviesapp.R
import com.habiba.moviesapp.ui.theme.Typography

@Composable
fun HomeScreenHeader(){
    Column(
        modifier = Modifier
            .padding(horizontal = dimensionResource(R.dimen.horizontalheaderpadding), vertical =dimensionResource(R.dimen.verticalheaderpadding))
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.toptitle),
            style = Typography.titleLarge,
            fontSize = dimensionResource(R.dimen.foryou_size).value.sp,
            textAlign = TextAlign.Center,
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = stringResource(R.string.subtitle),
            style = Typography.bodyLarge,
            fontWeight = FontWeight.Normal,
            fontSize =dimensionResource(R.dimen.subtitlesize).value.sp,
            textAlign = TextAlign.Center,
            color = Color.Gray,
            modifier = Modifier.fillMaxWidth()
        )
    }
}