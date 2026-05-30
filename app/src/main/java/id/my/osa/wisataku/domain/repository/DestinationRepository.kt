package id.my.osa.wisataku.domain.repository

import id.my.osa.wisataku.domain.model.Destination
import kotlinx.coroutines.flow.Flow

interface DestinationRepository {
    fun getAllDestinations(): Flow<List<Destination>>
    fun getDestinationById(id: String): Flow<Destination?>
    fun searchDestinations(query: String): Flow<List<Destination>>
    fun getFavoriteDestinations(): Flow<List<Destination>>
    suspend fun toggleFavorite(id: String)
}
