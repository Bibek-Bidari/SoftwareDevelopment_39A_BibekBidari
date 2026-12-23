package com.example.myapplication.repository

import com.example.myapplication.model.ResqLoginModel

interface ResqLoginRepo {
    fun login(
        model: ResqLoginModel,
        callback: (Boolean, String) -> Unit
    )

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    )
}
