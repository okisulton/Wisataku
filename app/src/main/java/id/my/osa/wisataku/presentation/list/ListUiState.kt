package id.my.osa.wisataku.presentation.list

import id.my.osa.wisataku.domain.model.Destination

data class ListUiState(
    val destinations: List<Destination> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)
