package com.example.myapplication.repository

import com.example.myapplication.model.ResqCreateAccountModel

interface ResqCreateAccountRepo {
    fun createAccount(
        model: ResqCreateAccountModel,
        callback: (Boolean, String) -> Unit
    )
}
