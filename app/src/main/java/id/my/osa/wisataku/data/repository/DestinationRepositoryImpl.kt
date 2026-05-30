package id.my.osa.wisataku.data.repository

import id.my.osa.wisataku.data.local.LocalDataSource
import id.my.osa.wisataku.domain.model.Destination
import id.my.osa.wisataku.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class DestinationRepositoryImpl(
    private val localDataSource: LocalDataSource
) : DestinationRepository {

    private val favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    override fun getAllDestinations(): Flow<List<Destination>> = favoriteIds.map { favIds ->
        localDataSource.getAllDestinations().map { dest ->
            dest.copy(isFavorite = favIds.contains(dest.id))
        }
    }

    override fun getDestinationById(id: String): Flow<Destination?> = favoriteIds.map { favIds ->
        localDataSource.getDestinationById(id)?.let { dest ->
            dest.copy(isFavorite = favIds.contains(dest.id))
        }
    }

    override fun searchDestinations(query: String): Flow<List<Destination>> = favoriteIds.map { favIds ->
        localDataSource.getAllDestinations()
            .filter { it.name.contains(query, ignoreCase = true) }
            .map { dest -> dest.copy(isFavorite = favIds.contains(dest.id)) }
    }

    override fun getFavoriteDestinations(): Flow<List<Destination>> = favoriteIds.map { favIds ->
        localDataSource.getAllDestinations()
            .filter { favIds.contains(it.id) }
            .map { dest -> dest.copy(isFavorite = true) }
    }

    override suspend fun toggleFavorite(id: String) {
        val current = favoriteIds.value.toMutableSet()
        if (current.contains(id)) {
            current.remove(id)
        } else {
            current.add(id)
        }
        favoriteIds.value = current
    }
}
