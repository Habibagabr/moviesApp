package com.habiba.moviesapp.screensUi.detailsScreenUi

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil.compose.AsyncImage
import com.habiba.moviesapp.R
import com.habiba.moviesapp.data.movieCastAndCrew.Cast
import com.habiba.moviesapp.data.movieCastAndCrew.Crew
import com.habiba.moviesapp.data.movieDetails.MovieDetailsResponse
import com.habiba.moviesapp.data.movieRecommendations.MovieRecommendations
import com.habiba.moviesapp.data.movieReviews.MovieReview
import com.habiba.moviesapp.ui.theme.Purple80
import com.habiba.moviesapp.ui.theme.Typography

@Composable
fun FilmDetails(
    movieDetails: MovieDetailsResponse?,
    movieCast: List<Cast>,
    movieCrew: List<Crew>,
    movieSuggested: List<MovieRecommendations>,
    movieReview: List<MovieReview>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = dimensionResource(R.dimen.startpaddingmain)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.vertical_spacedby_padding))
    ) {
        FilmTitleAndDate(filmName = movieDetails?.title, date = movieDetails?.releaseDate)
        SubDetailsSection(
            movieDetails,
            movieCast,
            movieCrew,
            movieSuggested,
            movieReview
        )
    }
}

@Composable
fun FilmTitleAndDate(filmName: String?, date: String?) {
    if (filmName != null) {
        Text(
            text = filmName,
            style = Typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 32.sp,
            modifier = Modifier.padding( start = dimensionResource(R.dimen.startpaddingmain))
        )
    }
    if (date != null) {
        Text(
            text = date.take(4),
            style = Typography.bodySmall,
            color = Color.LightGray,
            modifier = Modifier.padding(start = dimensionResource(R.dimen.startpaddingmain))
        )
    }
}

@Composable
fun MovieMetaData(
    movieDetails: MovieDetailsResponse?,
    ){
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.sub_details_hort_space))
    ) {
        // for time duration
        item {
            FilmSubDetailsItem(details = calculateFilmDuration(movieDetails?.runtime))
        }
        //for category
        movieDetails?.genres?.forEach { genre ->
            genre?.name?.let { genreName ->
                item { FilmSubDetailsItem(details = genreName) }
            }
        }
        //for language
        item {
            FilmSubDetailsItem(details = movieDetails?.originalLanguage)
        }
    }
}

@Composable
fun SubDetailsSection(
    movieDetails: MovieDetailsResponse?,
    movieCast: List<Cast>,
    movieCrew: List<Crew>,
    movieSuggested: List<MovieRecommendations>,
    movieReview: List<MovieReview>
) {


    MovieMetaData(movieDetails)
    RatingAndDataSection(movieDetails)

    Spacer(modifier = Modifier
            .height(dimensionResource(R.dimen.spacer_height))
            .fillMaxWidth()
            .background(Color.White))

    FilmDescription(description = movieDetails?.overview)
    TextHeader(stringResource(R.string.movie_cast))
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_card_horiozontalspacing))

    ){
        items(movieCast){person ->
            CardItem(name = person.name , image = person.profilePath)

        }

    }
    TextHeader(stringResource(R.string.movie_crew))
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_card_horiozontalspacing))

    ){
        items(movieCrew){person ->
            CardItem(name = person.name , image = person.profilePath)

        }

    }

    TextHeader(stringResource(R.string.movie_recommended))
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_card_horiozontalspacing))

    ){
        items(movieSuggested){movie ->
            CardItem(name = movie.title , image = "".PosterPath(movie.posterPath))

        }

    }
    TextHeader(stringResource(R.string.movie_reviews))
    LazyRow(
        modifier = Modifier.padding(bottom = 36.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_card_horiozontalspacing))

    ){
        items(movieReview){review ->
            ReviewItem(
                personName= review.author,
                reviewContent = review.content
            )

        }

    }





}

@Composable
fun ReviewItem(personName: String?, reviewContent: String?) {
    Column(
        modifier = Modifier.background(color = Purple80.copy(alpha=0.4f), shape = RoundedCornerShape(28.dp))
            .padding(horizontal = 16.dp , vertical = 8.dp)
            .width(300.dp)
            .height(200.dp),

    ) {
        Row (
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "",
                modifier = Modifier.padding(end = 5.dp)
                    .background(
                        color = Color.Gray,
                        shape = CircleShape
                    )
                    .padding(8.dp)
            )
            if (personName != null) {
                Text(
                    text = personName,
                    style = Typography.bodySmall,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

        }
        if (reviewContent != null) {
            Text(
                text = reviewContent,
                maxLines = 4,
                style = Typography.bodySmall,
                color = Color.White,
                overflow = TextOverflow.Ellipsis
            )
        }




    }
}

@Composable
fun TextHeader(header:String){
    Text(
        text=header,
        style=Typography.bodyLarge,
        color = Purple80,
        modifier = Modifier.padding(vertical = 32.dp)
    )

}

@Composable
fun CardItem(name: String? ="", image: String? ="") {
    Box(
        modifier = Modifier.width(dimensionResource(R.dimen.card_Size))
            .height(dimensionResource(R.dimen.card_height))
            .background(
                color = Color.Transparent,
                shape = RoundedCornerShape(dimensionResource(R.dimen.film_card_round))
            ),
    ) {
      AsyncImage(
          model = "".PosterPath(image),
          contentDescription = "",
          placeholder = painterResource(R.drawable.person),
          error = painterResource(R.drawable.person),
          contentScale = ContentScale.FillBounds,
          modifier = Modifier.fillMaxWidth()
              .height(dimensionResource(R.dimen.card_item_image_height))
              .clip(RoundedCornerShape(16.dp)),
          alignment = Alignment.TopCenter
      )


        if (name != null) {
            Text(
                text = name,
                style = Typography.bodySmall,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(12.dp),
            )
        }

    }
}






@Composable
fun FilmDescription(description: String?) {
    var isExpanded by remember { mutableStateOf(false) }

    TextHeader("About Movie")

    if (description != null) {
        Text(
            text = description,
            overflow = TextOverflow.Ellipsis,
            maxLines = if (isExpanded) Int.MAX_VALUE else 4,
            color = Color.White,
            style = Typography.bodyMedium,
            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.startpaddingmain))
        )
    }

    Text(
        text = if (isExpanded) stringResource(R.string.read_less) else stringResource(R.string.read_more),
        color = Color.Cyan,
        style = Typography.bodySmall,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier
            .padding(start = dimensionResource(R.dimen.startpaddingmain))
            .clickable { isExpanded = !isExpanded }
    )
}

@Composable
fun RatingAndDataSection(
    movieDetails: MovieDetailsResponse?
    ) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = dimensionResource(R.dimen.startpaddingmain)),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        //need a look for dependency
        val context = LocalContext.current

        Row(
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.horizontal_raterow_padding)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = Color.Yellow
            )
            Text(
                text = "".rateString(movieDetails?.voteAverage),
                style = Typography.bodySmall,
                color = Color.White
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.horizontal_raterow_padding)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ArrowOutward,
                contentDescription = null,
                tint = Purple80
            )
            Text(
                text = "Read More",
                textDecoration = TextDecoration.Underline,
                style = Typography.bodySmall,
                color = Color.White,
                modifier = Modifier.clickable {
                    val intent = Intent(Intent.ACTION_VIEW, movieDetails?.homepage?.toUri())
                    context.startActivity(intent)
                }
            )
        }
    }
}

fun String.rateString(rate: Double?): String {
    return "$rate/10"
}

@Composable
fun FilmSubDetailsItem(details: String?) {
    Box(
        modifier = Modifier
            .padding(top = dimensionResource(R.dimen.subdetailstop_padding))
            .clip(RoundedCornerShape(dimensionResource(R.dimen.FilmSubDetail_round)))
            .background(color = Purple80.copy(alpha = 0.5f))
            .padding(dimensionResource(R.dimen.subdetails_padding)),
        contentAlignment = Alignment.Center
    ) {
        if (details != null) {
            Text(
                text = details,
                style = Typography.bodySmall,
                color = Color.White
            )
        }
    }
}

fun calculateFilmDuration(runTime: Int?): String {
    val hours = runTime?.div(60)
    val minutes = runTime?.rem(60)
    return "".durationString(hours, minutes)
}

fun String.durationString(hours: Int?, minutes: Int?): String {
    return "${hours}h ${minutes}m"
}

fun String.PosterPath(posterPath: String?):String{
    return "https://image.tmdb.org/t/p/w500${posterPath}"
}