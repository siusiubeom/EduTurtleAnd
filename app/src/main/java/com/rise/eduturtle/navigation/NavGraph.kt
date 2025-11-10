package com.rise.eduturtle.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.rise.eduturtle.screen.subscreens.sharedscreens.GalaxyMapScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController,
        startDestination = Route.GalaxyMapScreen.route
    ){
        composable(Route.GalaxyMapScreen.route) {
            GalaxyMapScreen(
                navController = navController
            )
        }
    }
}