package com.example.myapplication.repository

interface LoginRepo {
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit)
    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)
}
