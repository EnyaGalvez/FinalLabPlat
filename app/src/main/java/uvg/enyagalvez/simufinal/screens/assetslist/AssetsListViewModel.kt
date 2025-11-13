package uvg.enyagalvez.simufinal.screens.assetslist

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import uvg.enyagalvez.simufinal.data.Crypto
import uvg.enyagalvez.simufinal.data.CryptoDb

class AssetsListViewModel : ViewModel() {

    private val cryptoDb = CryptoDb()

    private val _uiState = MutableStateFlow<AssetsListUiState>(AssetsListUiState.Loading)
    val uiState: StateFlow<AssetsListUiState> = _uiState.asStateFlow()

    init {
        loadAssets()
    }

    private fun loadAssets() {
        try {
            val cryptos = cryptoDb.getAllCryptos()
            if (cryptos.isEmpty()) {
                _uiState.value = AssetsListUiState.Empty
            } else {
                _uiState.value = AssetsListUiState.Success(cryptos)
            }
        } catch (e: Exception) {
            _uiState.value = AssetsListUiState.Error(e.message ?: "Error al cargar assets")
        }
    }

    fun refreshAssets() {
        _uiState.value = AssetsListUiState.Loading
        loadAssets()
    }

    fun getAssetByName(name: String): Crypto? {
        return try {
            cryptoDb.getCryptoByName(name)
        } catch (e: Exception) {
            null
        }
    }
}

sealed interface AssetsListUiState {
    data object Loading : AssetsListUiState
    data class Success(val assets: List<Crypto>) : AssetsListUiState
    data object Empty : AssetsListUiState
    data class Error(val message: String) : AssetsListUiState
}