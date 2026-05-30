package id.my.osa.wisataku.presentation.favorite

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import id.my.osa.wisataku.WisatakuApp
import id.my.osa.wisataku.domain.usecase.GetFavoriteDestinationsUseCase
import id.my.osa.wisataku.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as WisatakuApp).repository
    private val getFavoriteDestinationsUseCase = GetFavoriteDestinationsUseCase(repository)
    private val toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)

    private val _uiState = MutableStateFlow(FavoriteUiState())
    val uiState: StateFlow<FavoriteUiState> = _uiState.asStateFlow()

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        getFavoriteDestinationsUseCase()
            .onEach { favorites ->
                _uiState.value = FavoriteUiState(
                    favorites = favorites,
                    isLoading = false
                )
            }
            .launchIn(viewModelScope)
    }

    fun removeFavorite(destinationId: String) {
        viewModelScope.launch {
            toggleFavoriteUseCase(destinationId)
        }
    }
}
