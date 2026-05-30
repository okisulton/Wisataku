package id.my.osa.wisataku.presentation.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import id.my.osa.wisataku.WisatakuApp
import id.my.osa.wisataku.domain.usecase.GetAllDestinationsUseCase
import id.my.osa.wisataku.domain.usecase.SearchDestinationsUseCase
import id.my.osa.wisataku.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class ListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as WisatakuApp).repository
    private val getAllDestinationsUseCase = GetAllDestinationsUseCase(repository)
    private val searchDestinationsUseCase = SearchDestinationsUseCase(repository)
    private val toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _uiState = MutableStateFlow(ListUiState())
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    init {
        observeDestinations()
    }

    private fun observeDestinations() {
        _searchQuery
            .flatMapLatest { query ->
                if (query.isBlank()) {
                    getAllDestinationsUseCase()
                } else {
                    searchDestinationsUseCase(query)
                }
            }
            .onStart { _uiState.value = _uiState.value.copy(isLoading = true) }
            .onEach { destinations ->
                _uiState.value = _uiState.value.copy(
                    destinations = destinations,
                    isLoading = false
                )
            }
            .catch { _uiState.value = _uiState.value.copy(isLoading = false) }
            .launchIn(viewModelScope)
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun toggleFavorite(destinationId: String) {
        viewModelScope.launch {
            toggleFavoriteUseCase(destinationId)
        }
    }
}
