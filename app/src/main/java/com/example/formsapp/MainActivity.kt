package com.example.formsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.formsapp.Data.UserDatabase
import com.example.formsapp.Navigation.AppNavigation
import com.example.formsapp.Repository.UserRepository
import com.example.formsapp.ViewModel.UserViewModel
import com.example.formsapp.ViewModel.UserViewModelFactory
import com.example.formsapp.ui.theme.FormsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = UserDatabase.getDatabase(applicationContext)
        val repository = UserRepository(database.userDao())
        val factory = UserViewModelFactory(repository)

        setContent {
            FormsAppTheme {
                val userViewModel: UserViewModel = viewModel(
                    factory = factory
                )

                AppNavigation(
                    userViewModel = userViewModel
                )
            }
        }
    }
}
