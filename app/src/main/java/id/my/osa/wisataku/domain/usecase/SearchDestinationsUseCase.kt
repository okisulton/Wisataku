package id.my.osa.wisataku.domain.usecase

import id.my.osa.wisataku.domain.model.Destination
import id.my.osa.wisataku.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.Flow

class SearchDestinationsUseCase(
    private val repository: DestinationRepository
) {
    operator fun invoke(query: String): Flow<List<Destination>> =
        repository.searchDestinations(query)
}
