package uvg.enyagalvez.simufinal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import uvg.enyagalvez.simufinal.data.Crypto
import uvg.enyagalvez.simufinal.screens.assetslist.AssetsListRoute
import uvg.enyagalvez.simufinal.screens.assetslist.AssetsListScreen
import uvg.enyagalvez.simufinal.screens.detail.DetailScreen
import uvg.enyagalvez.simufinal.screens.detail.ProfileRoute

@Composable
fun NavigationController() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AssetsListRoute
    ) {
        composable<AssetsListRoute> {
            AssetsListScreen(
                onAssetClick = { crypto ->
                    navController.navigate(
                        ProfileRoute(
                            assetName = crypto.name,
                            symbol = crypto.symbol,
                            price = crypto.price,
                            perChange = crypto.perChange
                        )
                    )
                }
            )
        }

        composable<ProfileRoute> { backStackEntry ->
            val profileRoute = backStackEntry.toRoute<ProfileRoute>()

            val crypto = Crypto(
                name = profileRoute.assetName,
                symbol = profileRoute.symbol,
                price = profileRoute.price,
                perChange = profileRoute.perChange
            )

            DetailScreen(
                assetDataInfo = crypto,
                onBackClick = {
                    navController.navigateUp()
                }
            )
        }
    }
}