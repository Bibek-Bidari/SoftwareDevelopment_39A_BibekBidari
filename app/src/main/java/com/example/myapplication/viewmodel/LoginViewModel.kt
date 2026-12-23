package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.repository.LoginRepo
import com.example.myapplication.repository.LoginRepoImpl

class LoginViewModel(private val repo: LoginRepo = LoginRepoImpl()) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> get() = _loading

    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        _loading.value = true
        repo.login(email, password) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        repo.forgetPassword(email) { success, msg ->
            callback(success, msg)
        }
    }
}
