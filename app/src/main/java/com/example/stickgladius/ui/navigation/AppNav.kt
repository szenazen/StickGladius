package com.example.stickgladius.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.stickgladius.ui.screens.FightPlaceholderScreen
import com.example.stickgladius.ui.screens.HubScreen
import com.example.stickgladius.ui.screens.TrainingPlaceholderScreen

object Routes {
    const val Hub = "hub"
    const val Training = "training"
    const val Fight = "fight"
}

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Hub) {
        composable(Routes.Hub) {
            HubScreen(
                onTrain = { navController.navigate(Routes.Training) },
                onFight = { navController.navigate(Routes.Fight) }
            )
        }
        composable(Routes.Training) {
            TrainingPlaceholderScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.Fight) {
            FightPlaceholderScreen(onBack = { navController.popBackStack() })
        }
    }
}
