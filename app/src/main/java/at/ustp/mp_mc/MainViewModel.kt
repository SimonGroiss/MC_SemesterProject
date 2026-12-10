package at.ustp.mp_mc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import at.ustp.mp_mc.Entities.Card
import at.ustp.mp_mc.Entities.CollectedCard
import at.ustp.mp_mc.Entities.Set
import at.ustp.mp_mc.Repos.CardRepo
import at.ustp.mp_mc.Repos.CollectionRepo
import at.ustp.mp_mc.Repos.SetRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * The view-model for the [at.ustp.mp_mc.Screens.MainScreen] composable.
 */
class MainViewModel(val CRepo: CardRepo, val ColRepo: CollectionRepo, val SRepo: SetRepo) : ViewModel() {

    private var _collection = MutableStateFlow(listOf<CollectedCard>())
    private var _drawCards = MutableStateFlow(listOf<Card>())
    private var _setCards = MutableStateFlow(listOf<Card>())

    private var _allSets = MutableStateFlow(listOf<Set>())

    private var _selectedSet = MutableStateFlow<Set?>(null)

    /**
     * Dishes to display.
     */

    val collection: StateFlow<List<CollectedCard>> = _collection
    val drawCards: StateFlow<List<Card>> = _drawCards
    val setCards: StateFlow<List<Card>> = _setCards

    val allSets: StateFlow<List<Set>> = _allSets
    val selectedSet: StateFlow<Set?> = _selectedSet

    fun setSelectedSet(set: Set) {
        _selectedSet.value = set
    }

    init {
        viewModelScope.launch {
            //ColRepo.insertDefaults()
            _collection.value = ColRepo.getCollection()
            _allSets.value = SRepo.getAllSets()
        }


    }
    fun drawCards(set:String){
        _drawCards.value = emptyList()
        viewModelScope.launch {
            val rCards = CRepo.getRandomCards(5,set)
            (rCards ?: emptyList()).forEach {
                    c -> addCardToCollection(c)
                }
                if (rCards != null) {
                    _drawCards.value = rCards
                }
        }
    }
    fun getSetCards(set:String){
        _setCards.value = emptyList()
        viewModelScope.launch {
            val sCards = CRepo.getCardsFromSet(set)
            if (sCards != null) {
                _setCards.value = sCards
            }

        }
    }
    fun addCardToCollection(c: Card) {
        viewModelScope.launch{_collection.value = ColRepo.addCard(c)}
    }
    fun deleteCardFromCollection(id: Int) {
        //yo bigman mach diese löschung bomboclat
        //ruf eine funktion aus dem Repo auf die die lsite manipuliert
        //die liste hier muss neu geladen werden
        viewModelScope.launch{_collection.value = ColRepo.deleteCardFromCollection(id)}
    }


    companion object {
        /**
         * Factory for the [MainViewModel].
         */
        class Factory(val CRepo: CardRepo, val ColRepo: CollectionRepo, val SRepo: SetRepo) : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MainViewModel(CRepo, ColRepo, SRepo) as T
            }
        }

    }
    }
