package id.my.osa.wisataku.presentation.detail

import id.my.osa.wisataku.domain.model.Destination

data class DetailUiState(
    val destination: Destination? = null,
    val isLoading: Boolean = true
)
