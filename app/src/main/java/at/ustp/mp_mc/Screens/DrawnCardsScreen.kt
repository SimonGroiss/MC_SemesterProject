package at.ustp.mp_mc.Screens

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import at.ustp.mp_mc.Entities.Card
import at.ustp.mp_mc.MainViewModel
import coil3.ImageLoader


@Composable
fun DrawnCardsScreen(
    drawcards : List<Card>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel
) {

    DrawnCardsfromSet(drawcards, imageLoader, viewModel)
}

@Composable
fun DrawnCardsfromSet(
    drawcards : List<Card>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3)
    ) {
        if(drawcards.size > 0){
            items(drawcards.size) { index ->
                val card = drawcards[index]
                CardCard(
                    card,
                    false,
                    imageLoader,
                    onCollectionToggled = { viewModel.addCardToCollection(card) })
            }
        }

    }

}