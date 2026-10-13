package at.ustp.mp_mc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Root composable for the main screen.
 * Should be wrapped with a theme.
 */
@Composable
fun MainScreen(vmFactory: ViewModelProvider.Factory) {
    val viewModel : MainViewModel = viewModel(factory = vmFactory)
    val data by viewModel.data.collectAsStateWithLifecycle()

    fun onMainButtonPressed() {
        viewModel.increment()
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Button(onClick = ::onMainButtonPressed) {
                Text(data.toString())
            }
        }
    }
}