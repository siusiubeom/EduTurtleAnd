package com.rise.eduturtle.navigation

sealed class Route(val route: String) {

    data object GalaxyMapScreen: Route(route = "GalaxyMapScreen")



}