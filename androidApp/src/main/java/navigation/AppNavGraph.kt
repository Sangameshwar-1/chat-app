package com.chatapp.android.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.chatapp.android.ui.screens.auth.LoginScreen
import com.chatapp.android.ui.screens.auth.SignUpScreen
import com.chatapp.android.ui.screens.chat.ChatListScreen
import com.chatapp.android.ui.screens.chat.ChatRoomScreen
import com.chatapp.android.ui.screens.profile.ProfileScreen
import com.chatapp.android.ui.screens.users.UsersScreen
import com.chatapp.shared.viewmodels.AuthViewModel
import org.koin.androidx.compose.koinViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object ChatList : Screen("chat_list")
    object ChatRoom : Screen("chat_room/{chatId}") {
        fun createRoute(chatId: String) = "chat_room/$chatId"
    }
    object Users : Screen("users")
    object Profile : Screen("profile")
}

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = koinViewModel()
) {
    val authState by authViewModel.authState.collectAsState()
    
    val startDestination = when (authState) {
        is AuthViewModel.AuthState.Success -> Screen.ChatList.route
        else -> Screen.Login.route
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Auth Screens
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route)
                },
                onLoginSuccess = {
                    navController.navigate(Screen.ChatList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onSignUpSuccess = {
                    navController.navigate(Screen.ChatList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        // Main Screens
        composable(Screen.ChatList.route) {
            ChatListScreen(
                onChatClick = { chatId ->
                    navController.navigate(Screen.ChatRoom.createRoute(chatId))
                },
                onNewChatClick = {
                    navController.navigate(Screen.Users.route)
                },
                onProfileClick = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }
        
        composable(
            route = Screen.ChatRoom.route,
            arguments = listOf(navArgument("chatId") { type = NavType.StringType })
        ) { backStackEntry ->
            val chatId = backStackEntry.arguments?.getString("chatId") ?: return@composable
            ChatRoomScreen(
                chatId = chatId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Users.route) {
            UsersScreen(
                onUserClick = { userId ->
                    // Create private chat and navigate
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onSignOut = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
