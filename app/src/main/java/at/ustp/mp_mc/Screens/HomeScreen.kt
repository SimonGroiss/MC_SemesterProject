package at.ustp.mp_mc.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import at.ustp.mp_mc.MainViewModel
import at.ustp.mp_mc.R
import coil3.ImageLoader
import coil3.compose.AsyncImage

@Composable
fun HomeTab(
    viewModel: MainViewModel,
    navController: NavHostController,
    imageLoader: ImageLoader,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        item {
            Text(
                text = "MTG Card Opening Game",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        item {
            Image(
                painter = painterResource(R.drawable.img),
                contentDescription = "mtg Logo",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(16.dp),
                contentScale = ContentScale.FillWidth
            )
        }

    }
}