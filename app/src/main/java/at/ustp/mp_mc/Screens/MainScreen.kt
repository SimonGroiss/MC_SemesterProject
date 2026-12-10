package at.ustp.mp_mc.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import at.ustp.mp_mc.Entities.Card
import at.ustp.mp_mc.MainViewModel
import at.ustp.mp_mcpackage.PackDetail
import coil3.ImageLoader
import coil3.compose.AsyncImage

/**
 * Root composable for the main screen.
 * Should be wrapped with a theme.
 */
enum class Screens {
    Home,
    Collection,
    Packs,
    DrawnCards,
    PackDetail
}
@Composable
fun MainScreen(vmFactory: ViewModelProvider.Factory, imageLoader: ImageLoader) {
    val viewModel: MainViewModel = viewModel(factory = vmFactory)
    //val favoriteDishes by viewModel.favdishse.collectAsStateWithLifecycle()
    val collection by viewModel.collection.collectAsStateWithLifecycle()
    val drawcards by viewModel.drawCards.collectAsStateWithLifecycle()
    val sets by viewModel.allSets.collectAsStateWithLifecycle()
    val selectedSet by viewModel.selectedSet.collectAsStateWithLifecycle()
    val setCards by viewModel.setCards.collectAsStateWithLifecycle()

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
            startDestination = Screens.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screens.Collection.name) {
                CollectionTab(
                    collection,
                    imageLoader,
                    viewModel
                )
            }
            composable(Screens.Home.name) { HomeTab() }
            composable(Screens.Packs.name) {
                CardDrawTab(
                    sets,
                    imageLoader,
                    viewModel,
                    navController
                )
            }
            composable(Screens.DrawnCards.name) {
                DrawnCardsScreen(
                    drawcards,
                    imageLoader,
                    viewModel
                )
            }
            composable(Screens.PackDetail.name) { PackDetail(selectedSet!!, setCards, viewModel,imageLoader,navController) }
        }
    }
}
@Composable
fun BottomNavBar(navController : NavController) {
    val currentRoute = navController
        .currentBackStackEntryAsState().value
        ?.destination
        ?.route
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == Screens.Collection.name,
            onClick = { navController.navigate(Screens.Collection.name)},
            icon = { Icon(imageVector = Icons.Filled.Inventory2, contentDescription = "Home") },
            label = { Text("Collection") }
        )
        NavigationBarItem(
            selected = currentRoute == Screens.Home.name,
            onClick = { navController.navigate(Screens.Home.name)},
            icon = { Icon(imageVector = Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentRoute == Screens.Packs.name,
            onClick = { navController.navigate(Screens.Packs.name)},
            icon = { Icon(imageVector = Icons.Filled.CardGiftcard, contentDescription = "Overview") },
            label = { Text("Packs") }
        )
    }
}


@Composable
fun HomeTab(
) {
    Text("This is my Main Page")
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

                    }
                    if (isCollection) {
                        Button(onClick = onCollectionToggled, modifier = Modifier.fillMaxWidth()) {
                                Text("remove")
                        }
                    }


                }
            }
        }
    }
}




