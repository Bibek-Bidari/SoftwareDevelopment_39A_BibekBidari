package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.ProductModel
import com.example.myapplication.repository.ProductRepo
import com.example.myapplication.repository.ProductRepoImpl

class ProductViewModel(val repo: ProductRepo = ProductRepoImpl()) : ViewModel() {

    private val _products = MutableLiveData<List<ProductModel>>(emptyList())
    val products: LiveData<List<ProductModel>> get() = _products

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> get() = _loading

    fun addProduct(product: ProductModel, callback: (String, Boolean) -> Unit) {
        _loading.value = true
        repo.addProduct(product) { message, success ->
            _loading.value = false
            callback(message, success)
        }
    }

    fun getAllProducts() {
        _loading.value = true
        repo.getAllProducts { list ->
            _products.value = list
            _loading.value = false
        }
    }

    fun updateProduct(product: ProductModel, callback: (String, Boolean) -> Unit) {
        _loading.value = true
        repo.updateProduct(product) { message, success ->
            _loading.value = false
            callback(message, success)
        }
    }

    fun deleteProduct(id: String, callback: (String, Boolean) -> Unit) {
        _loading.value = true
        repo.deleteProduct(id) { message, success ->
            _loading.value = false
            callback(message, success)
        }
    }
}
