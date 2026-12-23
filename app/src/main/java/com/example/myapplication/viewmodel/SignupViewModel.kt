package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.SignupModel
import com.example.myapplication.repository.SignupRepo
import com.example.myapplication.repository.SignupRepoImpl

class SignupViewModel(private val repo: SignupRepo = SignupRepoImpl()) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> get() = _loading

    fun register(email: String, password: String, callback: (Boolean, String, String?) -> Unit) {
        _loading.value = true
        repo.register(email, password) { success, msg, userId ->
            _loading.value = false
            callback(success, msg, userId)
        }
    }

    fun saveUserToDatabase(id: String, model: SignupModel, callback: (Boolean, String) -> Unit) {
        _loading.value = true
        repo.saveUserToDatabase(id, model) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }
}
