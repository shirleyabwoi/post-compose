package com.mosaic.postcompose.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument


sealed class Screen(val route: String) {
    object Posts : Screen("posts")
    object ViewPost : Screen("viewPost")

    fun createRoute(postId: Int) = "viewPost/$postId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Posts.route) {
        composable(Screen.Posts.route) {
            PostScreen(onClickPost = { postId ->
                navController.navigate(Screen.ViewPost.createRoute(postId))
            })
        }

        composable("${Screen.ViewPost.route}/{postId}") { navBackStackEntry ->
            val postId = navBackStackEntry.arguments?.getString("postId")
            if (postId != null) {
                ViewPostSCreen(postId = postId.toInt())
            }
        }
    }
}




