package uvg.enyagalvez.simufinal.screens.assetslist

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assets")
data class AssetsEntity(
    @PrimaryKey(autoGenerate = false)
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float
)