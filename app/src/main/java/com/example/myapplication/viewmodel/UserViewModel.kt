package com.example.myapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.UserModel
import com.example.myapplication.repository.UserRepo
import com.example.myapplication.repository.UserRepoImpl

class UserViewModel(val repo: UserRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _user = MutableLiveData<UserModel?>()
    val user: MutableLiveData<UserModel?> get() = _user

    private val _allUser = MutableLiveData<List<UserModel>?>()
    val allUser: MutableLiveData<List<UserModel>?> get() = _allUser


    //authentication
    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true);
        try {
            repo.login(email, password) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }

    }

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        _loading.postValue(true);
        try {
            repo.register(email, password) { success, msg, userId ->
                callback(success, msg, userId)
            }
        } finally {
            _loading.postValue(false)
        }


    }

    fun logout(callback: (Boolean, String) -> Unit) {
        _loading.postValue(true);
        try {
            repo.logout { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        try {
            repo.forgetPassword(email) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun sendResetCode(email: String, callback: (Boolean, String, String?) -> Unit) {
        _loading.postValue(true)
        try {
            repo.sendResetCode(email) { success, msg, code ->
                callback(success, msg, code)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun resetPasswordWithCode(
        email: String,
        code: String,
        newPassword: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.resetPasswordWithCode(email, code, newPassword) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun updateUsername(newName: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        try {
            repo.updateUsername(newName) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun changePassword(newPassword: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        try {
            repo.changePassword(newPassword) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }


    //database
    fun addUserToDatabase(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        try {
            repo.addUserToDatabase(id, model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun editProfile(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        try {
            repo.editProfile(id, model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun deleteUser(id: String, callback: (Boolean, String) -> Unit) {
        try {
            repo.deleteUser(id) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getUserById(
        id: String,
    ) {
        _loading.postValue(true)
        try {
            repo.getUserById(id) { success, message, data ->
                if (success) {
                    _user.postValue(data)
                } else {
                    _user.postValue(null)
                }
            }
        }finally {
            _loading.postValue(false)
        }
    }


    fun getAllUser() {
        _loading.postValue(true)
        try {
            repo.getAllUser  { success, message, data ->
                if (success) {
                    _allUser.postValue(data)
                } else {
                    _allUser.postValue(null)
                }
            }
        }finally {
            _loading.postValue(false)
        }
    }

}