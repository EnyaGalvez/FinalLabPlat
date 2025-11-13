package uvg.enyagalvez.simufinal.data

import androidx.annotation.DrawableRes
import uvg.enyagalvez.simufinal.R


data class Crypto(
    val name: String,
    @DrawableRes val symbol: Int,
    val price: Float,
    val perChange: Float
)

class CryptoDb {
    private val cryptos: List<Crypto> = listOf(
        Crypto("Bitcoin", R.drawable.bitcoin_btc_logo, 100898.37f, -0.87f),
        Crypto("Ethereum", R.drawable.ethereum_eth_logo, 3333.91f, -2.62f),
        Crypto("Tether USDT", R.drawable.tether, 0.99f, -0.02f),
        Crypto("XRP", R.drawable.xrp, 2.41f, 2.76f),
        Crypto("BNB", R.drawable.bnb, 947.97f, 0.20f),
        Crypto("Solana", R.drawable.solana, 151.07f, -1.45f),
        Crypto("USDC", R.drawable.usd_bitcoin, 1.00f, 0.02f),
        Crypto("Lido Staked ETH", R.drawable.lido, 3333.19f, -2.64f),
        Crypto("TRON", R.drawable.tron, 0.29f, 0.17f),
        Crypto("Dogecoin", R.drawable.dogecoin, 0.17f, 0.06f),
        Crypto("Cardano", R.drawable.cardano, 0.54f, -1.44f),
        Crypto("Lido wstETH", R.drawable.lido, 4059.48f, -2.88f),
        Crypto("Wrapped Bitcoin", R.drawable.wrapped_bitcon, 100777.92f, -1.05f),
        Crypto("Hyperliquid", R.drawable.hyperliquid, 37.92f, -1.67f),
        Crypto("WETH", R.drawable.weth, 3348.77f, -2.75f),
        Crypto("Metadium", R.drawable.metadium, 6.52f, -1.73f),
        Crypto("Chainlink", R.drawable.chainlink, 15.05f, -1.73f),
        Crypto("Bitcoin Cash", R.drawable.bitcoin_cash, 513.70f, 1.04f),
        Crypto("Stellar", R.drawable.stellar, 0.27f, -0.80f),
        Crypto("Wrapped eETH", R.drawable.wrapped_e_eth, 3599.18f, -2.93f)
    )

    fun getAllCryptos(): List<Crypto> {
        return cryptos
    }

    fun getCryptoByName(name: String): Crypto {
        return cryptos.first { it.name == name }
    }
}
