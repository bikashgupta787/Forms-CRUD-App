package com.example.formsapp.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val name: String,
    val dob: String,
    val gender: String,
    val contact: String,
    val address: String
)
