package id.antasari.p4appnavigation_230104040055.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import id.antasari.p4appnavigation_230104040055.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        // Home Screen
        composable(Routes.HOME) {
            HomeScreen(
                onStartActivity = { navController.navigate(Routes.ACTIVITY_A) },
                onSendData = { navController.navigate(Routes.ACTIVITY_C) },
                onBackStack = { navController.navigate(Routes.BACKSTACK_STEP1) },
                onFragment = { navController.navigate(Routes.HUB) }
            )
        }

        // Explicit Intent Demo - Activity A & B
        composable(Routes.ACTIVITY_A) {
            ActivityAScreen(
                onOpenDetail = { navController.navigate(Routes.ACTIVITY_B) },
                onBack = { navController.navigateUp() }
            )
        }
        composable(Routes.ACTIVITY_B) {
            ActivityBScreen(
                onBack = { navController.navigateUp() }
            )
        }

        // Data Passing Demo - Activity C & D
        composable(Routes.ACTIVITY_C) {
            ActivityCScreen(
                onSendData = { name, studentId ->
                    navController.navigate("activity_d/$name/$studentId")
                },
                onBack = { navController.navigateUp() }
            )
        }
        composable(
            route = Routes.ACTIVITY_D,
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("studentId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            ActivityDScreen(
                name = name,
                studentId = studentId,
                onResend = { navController.navigateUp() },
                onBack = { navController.navigateUp() }
            )
        }

        // Back Stack Demo - 3 Steps
        composable(Routes.BACKSTACK_STEP1) {
            BackStackStep1(
                onNext = { navController.navigate(Routes.BACKSTACK_STEP2) },
                onBack = { navController.navigateUp() }
            )
        }
        composable(Routes.BACKSTACK_STEP2) {
            BackStackStep2(
                onNext = { navController.navigate(Routes.BACKSTACK_STEP3) },
                onBack = { navController.navigateUp() }
            )
        }
        composable(Routes.BACKSTACK_STEP3) {
            BackStackStep3(
                onClearToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onBack = { navController.navigateUp() }
            )
        }

        // Fragment-based Hub
        composable(Routes.HUB) {
            HubScreen(onBack = { navController.navigateUp() })
        }
    }
}
