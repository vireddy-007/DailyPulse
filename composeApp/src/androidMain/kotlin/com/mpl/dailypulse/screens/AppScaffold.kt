package com.mpl.dailypulse.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mpl.dailypulse.articles.presentation.ArticlesViewmodel

@Composable
fun AppScaffold(){
    val navController = rememberNavController()

    Scaffold {
        AppNavHost(
            navController = navController,
            modifier = Modifier.fillMaxSize().padding(it)
        )
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screens.ARTICLES.name,
        modifier = modifier
    ) {
        composable(Screens.ARTICLES.name) {
            ArticlesMainScreen(
                onAboutButtonClicked = {navController.navigate(Screens.ABOUT_DEVICE.name)},
                onSourceClicked = {navController.navigate(Screens.SOURCES.name)}
            )
        }
        composable(Screens.ABOUT_DEVICE.name) {
            AboutDevice(
                onUpButtonClicked = {navController.navigate(Screens.ARTICLES.name)},
            )
        }
        composable ( Screens.SOURCES.name ) {
            SourceScreen(
                onUpButtonClicked = {navController.navigate(Screens.ARTICLES.name)},
            )
        }
    }
}