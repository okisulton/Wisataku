package id.my.osa.wisataku.presentation.favorite

import id.my.osa.wisataku.domain.model.Destination

data class FavoriteUiState(
    val favorites: List<Destination> = emptyList(),
    val isLoading: Boolean = true
)
