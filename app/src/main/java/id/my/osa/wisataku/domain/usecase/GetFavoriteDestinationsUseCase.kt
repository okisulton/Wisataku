package id.my.osa.wisataku.domain.usecase

import id.my.osa.wisataku.domain.model.Destination
import id.my.osa.wisataku.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.Flow

class GetFavoriteDestinationsUseCase(
    private val repository: DestinationRepository
) {
    operator fun invoke(): Flow<List<Destination>> = repository.getFavoriteDestinations()
}
