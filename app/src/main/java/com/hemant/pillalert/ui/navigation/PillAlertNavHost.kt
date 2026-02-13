package com.hemant.pillalert.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hemant.pillalert.ui.screens.AddMedicineScreen
import com.hemant.pillalert.ui.screens.EditMedicineScreen
import com.hemant.pillalert.ui.screens.HistoryScreen
import com.hemant.pillalert.ui.screens.HomeScreen
import com.hemant.pillalert.ui.screens.SettingsScreen
import com.hemant.pillalert.ui.viewmodel.PillAlertViewModel

sealed class AppRoute(val value: String) {
    data object Home : AppRoute("home")
    data object AddMedicine : AppRoute("add_medicine")
    data object EditMedicine : AppRoute("edit_medicine")
    data object History : AppRoute("history")
    data object Settings : AppRoute("settings")
}

@Composable
fun PillAlertNavHost(
    viewModel: PillAlertViewModel,
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Home.value,
        modifier = modifier,
    ) {
        composable(AppRoute.Home.value) {
            HomeScreen(
                uiState = viewModel.uiState,
                onTakenClick = viewModel::markAsTaken,
                onMissedClick = viewModel::markAsMissed,
                onAddMedicine = { navController.navigate(AppRoute.AddMedicine.value) },
                onHistory = { navController.navigate(AppRoute.History.value) },
                onSettings = { navController.navigate(AppRoute.Settings.value) },
                onEdit = { navController.navigate("${AppRoute.EditMedicine.value}/$it") },
            )
        }
        composable(AppRoute.AddMedicine.value) {
            AddMedicineScreen(
                onSave = {
                    viewModel.addMedicine(it)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable("${AppRoute.EditMedicine.value}/{medicineId}") { backStackEntry ->
            val medicineId = backStackEntry.arguments?.getString("medicineId")?.toLongOrNull() ?: 0
            EditMedicineScreen(
                medicine = viewModel.uiState.medicines.firstOrNull { it.id == medicineId },
                onSave = {
                    viewModel.updateMedicine(it)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable(AppRoute.History.value) {
            HistoryScreen(
                medicines = viewModel.uiState.medicines,
                onBack = { navController.popBackStack() },
            )
        }
        composable(AppRoute.Settings.value) {
            SettingsScreen(
                settings = viewModel.uiState.settings,
                onUpdateSettings = viewModel::updateSettings,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
