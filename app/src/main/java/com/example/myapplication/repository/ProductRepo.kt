package com.example.myapplication.repository

import com.example.myapplication.model.ProductModel
// ProductRepo

interface ProductRepo {
    fun addProduct(product: ProductModel, callback: (String, Boolean) -> Unit)
    // val id = ref.push().key.toString()
    fun getProductById(id: String, callback: (ProductModel?) -> Unit)
    fun getAllProducts(callback: (List<ProductModel>) -> Unit)
    fun updateProduct(product: ProductModel, callback: (String, Boolean) -> Unit)
    fun deleteProduct(id: String, callback: (String, Boolean) -> Unit)
}