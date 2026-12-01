package at.ustp.mp_mc

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.room3.util.TableInfo
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import org.w3c.dom.Text
import kotlin.collections.get
import kotlin.math.log

/**
 * Root composable for the main screen.
 * Should be wrapped with a theme.
 */
@Composable
fun MainScreen(vmFactory: ViewModelProvider.Factory, imageLoader: ImageLoader) {
    val viewModel: MainViewModel = viewModel(factory = vmFactory)
    //val favoriteDishes by viewModel.favdishse.collectAsStateWithLifecycle()
    val collection by viewModel.collection.collectAsStateWithLifecycle()
    val drawcards by viewModel.drawCards.collectAsStateWithLifecycle()


    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            SecondaryTabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("My collection") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Draw a card") }
                    )
            }

            when (selectedTab) {
                0 -> LazyColumn {
                    item{
                        CollectionTab(collection, imageLoader, viewModel)
                    }
                }
                1 -> LazyColumn {
                    item{
                        CardDrawTab(drawcards, imageLoader, viewModel)
                        Column {
                            PackCard(
                                setCode = "blb",
                                packName = "Bloomburrow",
                                viewModel = viewModel
                            )

                            PackCard(
                                setCode = "fdn",
                                packName = "Foundations",
                                viewModel = viewModel
                            )

                            PackCard(
                                setCode = "otj",
                                packName = "Outlaws of Thunder Junction",
                                viewModel = viewModel
                            )
                        }
                        /*Button(onClick = { viewModel.drawCards("blb") }) {Text("blb")}
                        Button(onClick = { viewModel.drawCards("spg") }) {Text("spg")}
                        Button(onClick = { viewModel.drawCards("mor") }) {Text("mor")}
                        Button(onClick = { viewModel.drawCards("cmd") }) {Text("cmd")}
                        Button(onClick = { viewModel.drawCards("msh") }) {Text("msh")}
                        Button(onClick = { viewModel.drawCards("3ed") }) {Text("3ed")}*/
                        }
                        }
                    }
                }
            }
        }
@Composable
fun PackCard(
    setCode: String,
    packName: String,
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = {
            viewModel.drawCards(setCode)
        }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = packName,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Open a booster from $packName"
            )

            Spacer(modifier = Modifier.height(12.dp))

            AsyncImage(
                model = "data:image/jpeg;base64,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",
                contentDescription = packName,
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Button(
                onClick = {
                    viewModel.drawCards(setCode)
                }
            ) {
                Text("Open Pack")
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
    collection.forEach {
        collecionCard ->
        CardCard(collecionCard.card, true, imageLoader,onCollectionToggled = {viewModel.deleteCardFromCollection(collecionCard.id) })
        print((collection.size).toString())
    }
}

@Composable
fun CardDrawTab(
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
            Row() {
                Column(modifier = Modifier.weight(1f)) {
                    Text(card.name, fontWeight = FontWeight.Bold)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = card.mana_cost ?: "No Mana Cost"
                    )
                }
            }
            Row() {
                Column(modifier = Modifier.weight(1f)) {
                    if(isCollection){
                        AsyncImage(
                            model = card.image_url,
                            imageLoader = imageLoader,
                            contentDescription = card.name
                        )
                        Text(
                            text = if (card.keywords.isEmpty())
                                " "
                            else
                                card.keywords.joinToString(", ")
                        )
                    }
                    else {
                        AsyncImage(
                            model = card.image_url,
                            imageLoader = imageLoader,
                            contentDescription = card.name
                        )
                        Text(card.oracle_text)

                    }
                    Button(onClick = onCollectionToggled , modifier = Modifier.fillMaxWidth()) {
                        if(isCollection){
                            Text("remove")
                        }
                        else{
                            Text("claim")
                        }

                    }

                }
            }
        }
    }
}


