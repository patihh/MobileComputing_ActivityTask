package com.example.activitytask

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

object AppRoutes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val ADD_ITEM = "add_item"
}

@Composable
fun AppNavHost(
    vm: AppViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = AppRoutes.LOGIN) {

        composable(AppRoutes.LOGIN) {
            LoginScreen(
                onLogin = { user, pass ->
                    vm.username.value = user
                    navController.navigate(AppRoutes.DASHBOARD) {
                        popUpTo(AppRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(AppRoutes.DASHBOARD) {
            DashboardScreen(
                username = vm.username.value,
                items = vm.items,
                onAddClick = {
                    navController.navigate(AppRoutes.ADD_ITEM)
                }
            )
        }

        composable(AppRoutes.ADD_ITEM) {
            AddItemScreen(
                onBack = { navController.popBackStack() },
                onSave = { name, qty ->
                    vm.addItem(name, qty)
                    navController.popBackStack()
                }
            )
        }
    }
}