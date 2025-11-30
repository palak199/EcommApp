package com.example.allinone

import ProductList
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.allinone.presentation.screens.CartList

@Composable
fun AppNavHost(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "productList") {
        composable(route = "productList") {
            ProductList(navController, modifier = modifier)
        }
        composable(route = "cartList") {
            CartList(navController)
        }


    }
}