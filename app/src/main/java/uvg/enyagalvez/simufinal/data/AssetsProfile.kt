package uvg.enyagalvez.simufinal.data

import androidx.annotation.DrawableRes

data class AssetsProfile(
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float,
    val supply: Int,
    val maxSupply: Int,
    val marketCap: Int,
    val dataFormat: Boolean
)
