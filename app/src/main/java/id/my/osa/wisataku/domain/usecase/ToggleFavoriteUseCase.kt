package id.my.osa.wisataku.domain.usecase

import id.my.osa.wisataku.domain.repository.DestinationRepository

class ToggleFavoriteUseCase(
    private val repository: DestinationRepository
) {
    suspend operator fun invoke(id: String) = repository.toggleFavorite(id)
}
