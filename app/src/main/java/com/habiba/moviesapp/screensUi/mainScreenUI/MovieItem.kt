package com.habiba.moviesapp.screensUi.mainScreenUI

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.habiba.moviesapp.data.popularMovies.Movie
import com.habiba.moviesapp.R
import com.habiba.moviesapp.ui.theme.Typography

@Composable
fun MovieItem(
    movie: Movie,
    onClick: (Int) -> Unit,
    modifier: Modifier,
) {
    if (movie.id != null) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color = colorResource(id = R.color.cardbackground))
                .fillMaxWidth()
                .clickable { onClick(movie.id) }

        ) {
            // Poster Image
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = R.drawable.placeholder),
                error = painterResource(id = R.drawable.placeholder),
                modifier = modifier
                    .fillMaxWidth()
                    .aspectRatio(2f / 3f)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )

            // Content
            Column(
                modifier = Modifier
                    .padding(8.dp)
            ) {
                movie.title?.let {
                    Text(
                        text = it,
                        style = Typography.bodyMedium,
                        maxLines = 1,
                        color = Color.White
                    )
                }

                Text(
                    text = movie.releaseDate?.take(4)?.let { "($it)" } ?: "(N/A)",
                    style = Typography.bodySmall,
                    color = Color.LightGray
                )


                CreateStars(movie.voteAverage)

                Text(
                    text = movie.overview ?: "",
                    style = Typography.bodySmall,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.Gray,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun CreateStars(totalRate: Double?=0.0) {
    val scaledRate = totalRate?.div(2)
    val fullStars = scaledRate?.toInt()
    val halfStars = if ((scaledRate?:0.0) - (fullStars ?:0) >= 0.5) 1 else 0
    val emptyStars = 5 - (fullStars ?:0) - halfStars

    Row(
        modifier = Modifier
            .background(Color.Transparent)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        repeat((fullStars ?:0)) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0xFFFFC107)
            )
        }

        if (halfStars == 1) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.StarHalf,
                contentDescription = null,
                tint = Color(0xFFFFC107)
            )
        }

        repeat(emptyStars) {
            Icon(
                imageVector = Icons.Filled.StarBorder,
                contentDescription = null,
                tint = Color(0xFFFFC107)
            )
        }
    }
}

