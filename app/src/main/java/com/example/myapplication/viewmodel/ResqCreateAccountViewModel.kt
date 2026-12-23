package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.ResqCreateAccountModel
import com.example.myapplication.repository.ResqCreateAccountRepo
import com.example.myapplication.repository.ResqCreateAccountRepoImpl

class ResqCreateAccountViewModel(
    private val repo: ResqCreateAccountRepo = ResqCreateAccountRepoImpl()
) : ViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> get() = _loading

    fun createAccount(
        model: ResqCreateAccountModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.value = true
        repo.createAccount(model) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }
}
