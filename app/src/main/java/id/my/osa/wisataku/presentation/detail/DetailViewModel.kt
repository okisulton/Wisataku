package id.my.osa.wisataku.presentation.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import id.my.osa.wisataku.WisatakuApp
import id.my.osa.wisataku.domain.usecase.GetDestinationByIdUseCase
import id.my.osa.wisataku.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class DetailViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as WisatakuApp).repository
    private val getDestinationByIdUseCase = GetDestinationByIdUseCase(repository)
    private val toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadDestination(id: String) {
        getDestinationByIdUseCase(id)
            .onEach { destination ->
                _uiState.value = DetailUiState(
                    destination = destination,
                    isLoading = false
                )
            }
            .launchIn(viewModelScope)
    }

    fun toggleFavorite() {
        val currentId = _uiState.value.destination?.id ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(currentId)
        }
    }
}
