package id.my.osa.wisataku.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object ListRoute : NavKey

@Serializable
data object FavoriteRoute : NavKey

@Serializable
data object AboutRoute : NavKey

@Serializable
data class DetailRoute(val destinationId: String) : NavKey
