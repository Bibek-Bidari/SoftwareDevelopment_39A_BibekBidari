package com.example.myapplication.repository

import com.example.myapplication.model.SignupModel

interface SignupRepo {
    fun register(email: String, password: String, callback: (Boolean, String, String?) -> Unit)
    fun saveUserToDatabase(id: String, model: SignupModel, callback: (Boolean, String) -> Unit)
}
