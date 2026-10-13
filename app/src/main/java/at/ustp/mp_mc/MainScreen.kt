package at.ustp.mp_mc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Root composable for the main screen.
 * Should be wrapped with a theme.
 */
@Composable
fun MainScreen(vmFactory: ViewModelProvider.Factory) {
    val viewModel : MainViewModel = viewModel(factory = vmFactory)
    val favoriteDishes by viewModel.data.collectAsStateWithLifecycle()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column (modifier = Modifier.padding(innerPadding)){
            // TODO: Add Tab View in which "Favorite Dishes" is a tab
            Text("Favorite dishes")
            LazyColumn {
                items(favoriteDishes.size) { i ->
                    val dish = favoriteDishes[i]

                    // TODO: Add a better dish composable
                    Text(dish.name)
                }
            }
        }
    }
}