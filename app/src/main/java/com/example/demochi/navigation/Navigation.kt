package com.example.demochi.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.demochi.screens.CapturingScreen
import com.example.demochi.screens.MomentReviewScreen
import com.example.demochi.screens.SceneSelectionScreen

object Destinations {
    const val SCENE_SELECTION = "scene_selection"
    const val CAPTURING = "capturing/{sceneId}"
    const val MOMENT_REVIEW = "moment_review/{sceneId}"

    fun capturingRoute(sceneId: String): String {
        return "capturing/$sceneId"
    }
    
    fun momentReviewRoute(sceneId: String): String {
        return "moment_review/$sceneId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val actions = remember(navController) { NavigationActions(navController) }

    NavHost(
        navController = navController,
        startDestination = Destinations.SCENE_SELECTION
    ) {
        composable(Destinations.SCENE_SELECTION) {
            SceneSelectionScreen(onSceneSelected = actions.navigateToCapturing)
        }
        
        composable(
            route = Destinations.CAPTURING,
            arguments = listOf(
                navArgument("sceneId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val sceneId = backStackEntry.arguments?.getString("sceneId") ?: "default"
            CapturingScreen(
                sceneId = sceneId,
                onViewCapturedMoments = actions.navigateToMomentReview,
                onEndSession = actions.navigateToSceneSelection
            )
        }
        
        composable(
            route = Destinations.MOMENT_REVIEW,
            arguments = listOf(
                navArgument("sceneId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val sceneId = backStackEntry.arguments?.getString("sceneId") ?: "default"
            MomentReviewScreen(
                sceneId = sceneId,
                onBackClick = actions.navigateBack
            )
        }
    }
}

class NavigationActions(private val navController: NavHostController) {
    val navigateToCapturing: (String) -> Unit = { sceneId ->
        navController.navigate(Destinations.capturingRoute(sceneId))
    }
    
    val navigateToMomentReview: (String) -> Unit = { sceneId ->
        navController.navigate(Destinations.momentReviewRoute(sceneId))
    }
    
    val navigateToSceneSelection: () -> Unit = {
        navController.navigate(Destinations.SCENE_SELECTION) {
            popUpTo(Destinations.SCENE_SELECTION) {
                inclusive = true
            }
        }
    }
    
    val navigateBack: () -> Unit = {
        navController.popBackStack()
    }
}
