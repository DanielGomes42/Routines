package com.dgx.rotinadgx.Presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dgx.rotinadgx.Presentation.Home.HomeScreen
import com.dgx.rotinadgx.Presentation.Objetivos.AddGoalScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val goals = remember {
        mutableStateListOf<String>()
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable(route = "home") {
            HomeScreen(
                goals = goals,
                onAddGoalClick = {
                    navController.navigate("add_goal")
                }
            )
        }

        composable(route = "add_goal") {
            AddGoalScreen(
                onGoalAdded = { goal ->
                    goals.add(goal)
                    navController.popBackStack()
                }
            )
        }
    }
}