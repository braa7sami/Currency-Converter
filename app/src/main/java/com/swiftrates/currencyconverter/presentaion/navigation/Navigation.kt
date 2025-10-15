package com.swiftrates.currencyconverter.presentaion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.swiftrates.currencyconverter.presentaion.component.ErrorScreen
import com.swiftrates.currencyconverter.presentaion.component.LoadingScreen
import com.swiftrates.currencyconverter.presentaion.component.MenuViewModel
import com.swiftrates.currencyconverter.presentaion.homeScrren.CurrenciesViewModel
import com.swiftrates.currencyconverter.presentaion.homeScrren.HomeScreen
import com.swiftrates.currencyconverter.presentaion.homeScrren.UiState
import com.swiftrates.currencyconverter.presentaion.listScrren.ListScreen


@Composable
fun Navigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: CurrenciesViewModel,
    menuViewModel: MenuViewModel
) {

    NavHost(navController = navController, startDestination = Screens.HomeScreen.route) {

        composable(
            route = Screens.HomeScreen.route
        ) {
            val state = viewModel.state.collectAsState()

            when (state.value) {
                is UiState.Error -> {

                    ErrorScreen((state.value as UiState.Error).message) { viewModel.prepareAppDataInFirstLaunch() }
                }

                UiState.Loading -> {
                    LoadingScreen()
                }

                is UiState.Success -> {
                    HomeScreen(
                        modifier = modifier,
                        viewModel = viewModel,
                        navController = navController,
                        menuViewModel = menuViewModel
                    )
                }
            }

        }
        composable(
            route = Screens.ListScreen.route + "/{name}", arguments = listOf(
                navArgument("name") {
                    type = NavType.StringType
                }
            )
        ) { entry ->
            ListScreen(
                name = entry.arguments?.getString("name"),
                navController = navController,
                viewModel = viewModel,
                modifier = modifier
            )
        }
    }

}
