import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import coil.compose.AsyncImage
import com.habiba.moviesapp.R
import com.habiba.moviesapp.screensUi.detailsScreenUi.BackButton
import com.habiba.moviesapp.screensUi.detailsScreenUi.PosterPath

@Composable
fun BackBtnAndFilmImage(onClick: () -> Unit, movieImage: String?,modifier: Modifier) {
    Box(
        modifier = Modifier.fillMaxSize()
    )
    {
        AsyncImage(
            model = "".PosterPath(movieImage),
            contentDescription = "",
            modifier = modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.movie_photo_height))
                .clip(RoundedCornerShape(8)),
            contentScale= ContentScale.FillBounds
        )
        BackButton(onClick)
    }
}




