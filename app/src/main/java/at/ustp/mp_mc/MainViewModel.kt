package at.ustp.mp_mc

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * The view-model for the [MainScreen] composable.
 */
class MainViewModel : ViewModel() {

    private val _data = MutableStateFlow(0)

    /**
     * A sample field showcasing how to access view-model data from the
     * composable.
     */
    val data : StateFlow<Int> = _data

    /**
     * Increments the value stored in [data].
     */
    fun increment() {
        _data.value += 1
    }

    companion object {
        /**
         * Factory for the [MainViewModel].
         */
        class Factory : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
               return MainViewModel() as T
            }
        }
    }
}