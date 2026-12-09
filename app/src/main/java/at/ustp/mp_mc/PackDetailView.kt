package at.ustp.mp_mcpackage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import at.ustp.mp_mc.MainViewModel
import at.ustp.mp_mc.Set

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import at.ustp.mp_mc.CardCard
import at.ustp.mp_mc.Card
import at.ustp.mp_mc.Screens
import coil3.ImageLoader
import coil3.compose.AsyncImage



@Composable
fun PackDetail(
    set: Set,
    setCards: List<Card>,
    viewModel: MainViewModel,
    imageLoader: ImageLoader,
    navController: NavHostController,
    modifier: Modifier = Modifier


) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        item {
            Button(
                onClick = { navController.popBackStack() }
            ) {
                Text("<-")
            }
        }

        item {
            Text(
                text = set.name,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        item {
            AsyncImage(
                model = set.icon_uri,
                imageLoader = imageLoader,
                contentDescription = set.name,
                modifier = Modifier
                    .fillMaxSize()
            )
        }

        item {
            Button(
                onClick = {
                    viewModel.drawCards(set.set_code)
                    navController.navigate(Screens.DrawnCards.name)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF000000)
                ),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    "OPEN BOOSTER",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
        item{
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp)
                )
            }
        }

        item {
            Text(
                set.card_count.toString() + " Possible Cards",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(1200.dp)
            ) {
                items(setCards.size) {

                    CardCard(
                        setCards[it],
                        false,
                        imageLoader,
                        onCollectionToggled = {
                            viewModel.deleteCardFromCollection(1)
                        }
                    )
                }
            }
        }
    }


}

