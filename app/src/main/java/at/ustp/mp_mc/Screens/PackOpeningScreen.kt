package at.ustp.mp_mc.Screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import at.ustp.mp_mc.MainViewModel
import at.ustp.mp_mc.Entities.Set
import coil3.ImageLoader
import coil3.compose.AsyncImage



@Composable
fun CardDrawTab(
    allSets : List<Set>,
    imageLoader: ImageLoader,
    viewModel: MainViewModel,
    navController : NavHostController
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
                    imageLoader,
                    navController
                )
            }
        }

    }

}
@Composable
fun SetCard(
    set: Set,
    viewModel: MainViewModel,
    imageLoader: ImageLoader,
    navController: NavHostController,
    modifier: Modifier = Modifier


) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = {
            viewModel.setSelectedSet(set)
            viewModel.getSetCards(set.set_code)
            navController.navigate(Screens.PackDetail.name)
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

