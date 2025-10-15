package com.swiftrates.currencyconverter.presentaion.navigation

sealed class Screens(val route: String) {
    data object HomeScreen:Screens("HomeScreen")
    data object ListScreen:Screens("ListScreen")
}