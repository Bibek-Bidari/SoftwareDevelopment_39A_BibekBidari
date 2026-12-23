package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.ResqLoginModel
import com.example.myapplication.repository.ResqLoginRepo
import com.example.myapplication.repository.ResqLoginRepoImpl

class ResqLoginViewModel(
    private val repo: ResqLoginRepo = ResqLoginRepoImpl()
) : ViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> get() = _loading

    fun login(
        email: String,
        password: String,
        role: String,
        rememberMe: Boolean,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.value = true
        val model = ResqLoginModel(
            email = email,
            password = password,
            role = role,
            rememberMe = rememberMe
        )
        repo.login(model) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        repo.forgetPassword(email, callback)
    }
}
