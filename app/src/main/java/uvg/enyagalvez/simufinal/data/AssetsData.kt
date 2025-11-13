package uvg.enyagalvez.simufinal.data

import androidx.annotation.DrawableRes

data class AssetsData(
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float
)