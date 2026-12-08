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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import at.ustp.mp_mc.Screens
import coil3.ImageLoader
import coil3.compose.AsyncImage



@Composable
fun PackDetail(
    set: Set,
    viewModel: MainViewModel,
    imageLoader: ImageLoader,
    navController: NavHostController,
    modifier: Modifier = Modifier


) {
        Column(modifier = Modifier.fillMaxSize()){
            Row(
                Modifier.weight(2f).background(Red).fillMaxSize()
            ){
                Button(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Text("<-")
                }
            }
            Row(
                Modifier.weight(3f).background(Blue).fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = set.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
            }
            Row(
                Modifier.weight(20f).background(White).fillMaxWidth()
            ){
                Column(Modifier.weight(1f).background(Green).fillMaxHeight()){}
                Column(Modifier.weight(8f).background(Red).fillMaxHeight())
                {
                    AsyncImage(
                        model = set.icon_uri,
                        imageLoader = imageLoader,
                        contentDescription = set.name,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Column(Modifier.weight(1f).background(Green).fillMaxHeight()){}

            }
            Row(
                Modifier.weight(5f).background(Blue).fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {
                    viewModel.drawCards(set.set_code)
                    navController.navigate(Screens.DrawnCards.name)
                }) {
                    Text("Draw Now", Modifier)

                }
            }
        }
        /*Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = set.name,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 3,
                minLines = 3
            )
            Button(onClick = {
                viewModel.drawCards(set.set_code)
                navController.navigate(Screens.DrawnCards.name)
            }) {
                Text("Draw Cards")

            }

        }*/

}

