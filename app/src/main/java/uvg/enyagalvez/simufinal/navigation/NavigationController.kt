package uvg.enyagalvez.simufinal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import uvg.enyagalvez.simufinal.screens.assetslist.AssetsListRoute
import uvg.enyagalvez.simufinal.screens.assetslist.AssetsListScreen
import uvg.enyagalvez.simufinal.screens.detail.ProfileRoute
import uvg.enyagalvez.simufinal.screens.detail.DetailScreen

@Composable
fun NavigationController() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AssetsListRoute
    ) {
        composable<AssetsListRoute> {
            AssetsListScreen(
                onAssetClick = { assetName ->
                    navController.navigate(ProfileRoute(assetName = assetName))
                }
            )
        }

        composable<ProfileRoute> { backStackEntry ->
            val detailRoute = backStackEntry.toRoute<ProfileRoute>()
            DetailScreen(
                assetName = detailRoute.assetName,
                onBackClick = {
                    navController.navigateUp()
                }
            )
        }
    }
}