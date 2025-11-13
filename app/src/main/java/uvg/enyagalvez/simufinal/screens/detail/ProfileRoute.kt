package uvg.enyagalvez.simufinal.screens.detail

import kotlinx.serialization.Serializable

@Serializable
data class ProfileRoute(
    val assetName: String,
    val symbol: Int,
    val price: Float,
    val perChange: Float
)