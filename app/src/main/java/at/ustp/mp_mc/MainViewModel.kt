package at.ustp.mp_mc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * The view-model for the [MainScreen] composable.
 */
class MainViewModel : ViewModel() {

    private val _dishes = MutableStateFlow(listOf<Dish>())

    /**
     * Dishes to display.
     */
    val data: StateFlow<List<Dish>> = _dishes

    init {
        _dishes.value = listOf(
            Dish(
                name = "Curry",
                tags = listOf(DietTag.VEGAN),
                glutenHint = "No gluten"
            ),
            Dish(
                name = "Beef Soup",
                tags = listOf(DietTag.BEEF),
                glutenHint = "A lot of gluten"
            )
        )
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