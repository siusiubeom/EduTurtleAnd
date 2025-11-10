package com.rise.eduturtle.screen.subscreens.sharedscreens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun GalaxyMapScreen(
    navController: NavHostController
){

}

@Preview(showBackground = true)
@Composable
fun GalaxyMapScreenPreview(){
    val navController = rememberNavController()
    GalaxyMapScreen(navController = navController)
}