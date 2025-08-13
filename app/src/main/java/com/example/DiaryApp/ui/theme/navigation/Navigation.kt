package com.example.DiaryApp.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.DiaryApp.screen.diarylist.DiaryListScreen


@Composable
fun DiaryAppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "DiaryListScreen"
    ) {
        composable("DiaryListScreen") {
            DiaryListScreen(navController)
        }
    }
}


