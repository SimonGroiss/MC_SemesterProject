package at.ustp.mp_mc

import android.graphics.Insets.add
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.AirplaneTicket
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AirplaneTicket
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.rememberBottomAppBarState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room3.util.TableInfo
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.svg.SvgDecoder
import org.w3c.dom.Text
import kotlin.collections.get
import kotlin.math.log

/**
 * Root composable for the main screen.
 * Should be wrapped with a theme.
 */
enum class Screens {
    Home,
    Collection,
    Packs
}
@Composable
fun MainScreen(vmFactory: ViewModelProvider.Factory, imageLoader: ImageLoader) {
    val viewModel: MainViewModel = viewModel(factory = vmFactory)
    //val favoriteDishes by viewModel.favdishse.collectAsStateWithLifecycle()
    val collection by viewModel.collection.collectAsStateWithLifecycle()
    val drawcards by viewModel.drawCards.collectAsStateWithLifecycle()
    val sets by viewModel.allSets.collectAsStateWithLifecycle()


    var selectedTab by remember { mutableIntStateOf(0) }
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "Collection",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screens.Collection.name) { CollectionTab(collection,imageLoader, viewModel) }
            composable(Screens.Home.name) { HomeTab() }
            composable(Screens.Packs.name) { CardDrawTab(sets, imageLoader, viewModel) }
        }
    }
}
@Composable
fun BottomNavBar(navController : androidx.navigation.NavController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screens.Collection.name)},
            icon = { Icon(imageVector = Icons.Filled.Inventory2, contentDescription = "Home") },
            label = { Text("Collection") }
        )
        NavigationBarItem(
            selected = true,
            onClick = { navController.navigate(Screens.Home.name)},
            icon = { Icon(imageVector = Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screens.Packs.name)},
            icon = { Icon(imageVector = Icons.Filled.CardGiftcard, contentDescription = "Overview") },
            label = { Text("Packs") }
        )
    }
}

@Composable
fun SetCard(
    set: Set,
    viewModel: MainViewModel,
    imageLoader: ImageLoader,
    modifier: Modifier = Modifier

) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = {
            viewModel.drawCards(set.set_code)
        }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = set.name,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 3,
                minLines = 3
            )

            Spacer(modifier = Modifier.height(8.dp))




            Box(
                modifier = Modifier
                    .size(80.dp),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = set.icon_uri,
                    imageLoader = imageLoader,
                    contentDescription = set.name,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun CollectionTab(
    collection : List<CollectedCard>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel
) {
    LazyVerticalGrid(columns = GridCells.Fixed(3)
    ) {
    items(collection.size) {
        index ->
        val collectionCard = collection[index]
        CardCard(collectionCard.card, true, imageLoader,onCollectionToggled = {viewModel.deleteCardFromCollection(collectionCard.id) })
        print((collection.size).toString())
    }
    }
}

@Composable
fun CardDrawTab(
    allSets : List<Set>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3)
    ) {
        if(allSets.size > 0){
            items(allSets.size) { index ->
                val set = allSets[index]
                SetCard(
                    set,
                    viewModel,
                    imageLoader
                )
            }
        }

    }

}
@Composable
fun HomeTab(
) {

}
@Composable
fun DrawCardfromSet(
    drawcards : List<Card>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel
) {

    drawcards.forEach { card ->
        CardCard(card, false, imageLoader,onCollectionToggled = {viewModel.addCardToCollection(card) })
    }
}

@Composable
fun CardCard(
    card: Card,
    isCollection: Boolean,
    imageLoader: ImageLoader,
    modifier: Modifier = Modifier.padding(vertical = 2.dp),
    onCollectionToggled: () -> Unit = {}
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            /*Row() {
                Column(modifier = Modifier.weight(1f)) {
                    Text(card.name, fontWeight = FontWeight.Bold,
                        maxLines = 4,
                        minLines = 4
                    )

                }
            }*/
            Row() {
                Column(modifier = Modifier.weight(1f)) {
                    if (isCollection) {
                        AsyncImage(
                            model = card.image_url,
                            imageLoader = imageLoader,
                            contentDescription = card.name
                        )
                    } else {
                        AsyncImage(
                            model = card.image_url,
                            imageLoader = imageLoader,
                            contentDescription = card.name
                        )
                        Text(card.oracle_text)

                    }
                    Button(onClick = onCollectionToggled, modifier = Modifier.fillMaxWidth()) {
                        if (isCollection) {
                            Text("remove")
                        } else {
                            Text("claim")
                        }

                    }

                }
            }
        }
    }
}




