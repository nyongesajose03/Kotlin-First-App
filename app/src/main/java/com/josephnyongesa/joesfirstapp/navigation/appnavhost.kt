package com.josephnyongesa.joesfirstapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.josephnyongesa.joesfirstapp.ui.theme.screens.arsenal.ArsenalScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.custom.CustomLItScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.dashboard.DashboardScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.home.HomeScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.intent.IntentScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.login.LoginScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.register.RegisterScreen
import com.josephnyongesa.joesfirstapp.ui.theme.screens.simplelist.SimpleListView

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController: NavHostController= rememberNavController(),
               startDestination: String=ROUTE_HOME) {
    NavHost(navController=navController,
        modifier = modifier,
        startDestination = startDestination){

        composable(ROUTE_HOME){
            HomeScreen(navController)
        }
        composable(ROUTE_LOGIN){
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER){
            RegisterScreen(navController)
        }
        composable (ROUTE_INTENT){
            IntentScreen(navController)
        }
        composable(ROUTE_CUSTOM){
            CustomLItScreen(navController)
        }
        composable(ROUTE_SIMPLEST){
            SimpleListView(navController)
        }
        composable(ROUTE_DASHBOARD){
            DashboardScreen(navController)
        }
        composable(ROUTE_ARSENAL){
            ArsenalScreen(navController)
        }
    }

}