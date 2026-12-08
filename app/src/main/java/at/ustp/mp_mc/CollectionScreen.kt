package at.ustp.mp_mc

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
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
            CardCard(collectionCard.card, true, imageLoader,onCollectionToggled = {viewModel.deleteCardFromCollection(collectionCard.id) })
            print((collection.size).toString())
        }
    }
}