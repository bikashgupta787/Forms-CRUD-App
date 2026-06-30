package com.example.formsapp.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.formsapp.ViewModel.UserViewModel
import com.example.formsapp.ui.screens.AddUserScreen
import com.example.formsapp.ui.screens.HomeScreen

object Routes{
    const val HOME_SCREEN = "home_screen"
    const val ADD_USER_SCREEN = "add_user_screen"
}

@Composable
fun AppNavigation( userViewModel: UserViewModel) {
    val navController = rememberNavController()
    val users by userViewModel.users.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME_SCREEN
    ) {
        composable(Routes.HOME_SCREEN){
            HomeScreen(
                users = users,
                onAddUserClick = {
                    navController.navigate(Routes.ADD_USER_SCREEN)
                }
            )
        }

        composable(Routes.ADD_USER_SCREEN) {
            AddUserScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveClick = { name, dob, gender, contact, address ->
                    userViewModel.addUser(
                        name = name,
                        dob = dob,
                        gender = gender,
                        contact = contact,
                        address = address,
                        onUserAdded = {
                            navController.popBackStack()
                        }
                    )
                }
            )
        }
    }
}