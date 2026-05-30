package id.my.osa.wisataku.domain.model

data class Destination(
    val id: String,
    val name: String,
    val imageUrl: String,
    val location: String,
    val category: String,
    val rating: Float,
    val description: String,
    val price: String,
    val isFavorite: Boolean = false
)
