package uvg.enyagalvez.simufinal.ui.model

import androidx.annotation.DrawableRes

data class AssetDataUi(
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float
)
