package uvg.enyagalvez.simufinal.screens.assetslist

import androidx.annotation.DrawableRes
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

data class CryptoInfo(
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float
)

@Dao
interface AssetsDao {
    @Upsert suspend fun upsert(asset: AssetsEntity)

    @Upsert suspend fun upsertAll(assets: List<AssetsEntity>)

    @Delete suspend fun delete(asset: AssetsEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(assets: List<AssetsEntity>)

    @Query("SELECT * FROM assets") fun getAll(): Flow<List<AssetsEntity>>

    @Query("SELECT * FROM assets") suspend fun getAllOnce(): List<AssetsEntity>

    @Query("SELECT * FROM assets WHERE name = :name") suspend fun getAssetByName(name: String): AssetsEntity?

    @Query("DELETE FROM assets") suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM assets") suspend fun getAssetsCount(): Int

    @Query("SELECT * FROM assets ORDER BY price DESC") fun getAssetsByPriceDesc(): Flow<List<AssetsEntity>>

    @Query("SELECT * FROM assets ORDER BY perChange DESC") fun getAssetsByPerChangeDesc(): Flow<List<AssetsEntity>>
}