package com.example.formsapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.formsapp.Data.UserEntity
import com.example.formsapp.Repository.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository
) : ViewModel() {

    val users: StateFlow<List<UserEntity>> = repository.getAllUsers()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    fun addUser(
        name: String,
        dob: String,
        gender: String,
        contact: String,
        address: String,
        onUserAdded: () -> Unit
    ) {
        viewModelScope.launch {
            val user = UserEntity(
                name = name,
                dob = dob,
                gender = gender,
                contact = contact,
                address = address
            )

            repository.insertUser(user)

            onUserAdded()
        }
    }

}