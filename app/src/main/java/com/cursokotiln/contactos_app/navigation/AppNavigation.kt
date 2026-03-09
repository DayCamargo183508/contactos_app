package com.cursokotiln.contactos_app.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cursokotiln.contactos_app.ui.screens.ContactDetailScreen
import com.cursokotiln.contactos_app.ui.screens.ContactFormScreen
import com.cursokotiln.contactos_app.ui.screens.ContactListScreen
import com.cursokotiln.contactos_app.viewmodel.ContactViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: ContactViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ContactListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate("form") },
                onContactClick = { id -> navController.navigate("detail/$id") }
            )
        }

        composable(
            route = "detail/{contactId}",
            arguments = listOf(navArgument("contactId") { type = NavType.IntType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt("contactId") ?: 0
            ContactDetailScreen(
                contactId = contactId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onEditClick = { id -> navController.navigate("form/$id") },
                onDeleteFinish = {
                    navController.popBackStack()
                }
            )
        }

        composable("form") {
            ContactFormScreen(
                contactId = null,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onSaveFinish = { navController.popBackStack() }
            )
        }

        composable(
            route = "form/{contactId}",
            arguments = listOf(navArgument("contactId") { type = NavType.IntType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt("contactId")
            ContactFormScreen(
                contactId = contactId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onSaveFinish = { navController.popBackStack() }
            )
        }
    }
}