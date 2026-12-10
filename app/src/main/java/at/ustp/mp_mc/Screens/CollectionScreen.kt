package at.ustp.mp_mc.Screens

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import at.ustp.mp_mc.Entities.CollectedCard
import at.ustp.mp_mc.MainViewModel
import coil3.ImageLoader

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
            CardCard(
                collectionCard.card,
                true,
                imageLoader,
                onCollectionToggled = { viewModel.deleteCardFromCollection(collectionCard.id) })
            print((collection.size).toString())
        }
    }
}