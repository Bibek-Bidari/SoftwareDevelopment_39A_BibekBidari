package com.example.myapplication.repository

import com.example.myapplication.model.ProductModel
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
// ProductRepoImpl
import com.google.firebase.database.*

class ProductRepoImpl : ProductRepo {

    val database: FirebaseDatabase by lazy { FirebaseDatabase.getInstance() }

    val ref: DatabaseReference by lazy { database.getReference("products") }

    // Add Product
    override fun addProduct(
        product: ProductModel,
        callback: (String, Boolean) -> Unit
    ) {
        val id = ref.push().key

        if (id == null) {
            callback("Failed to generate product ID", false)
            return
        }

        product.id = id

        ref.child(id)
            .setValue(product)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback("Product added successfully", true)
                } else {
                    callback("${it.exception?.message}", false)
                }
            }
    }

    // Get Product By ID
    override fun getProductById(
        id: String,
        callback: (ProductModel?) -> Unit
    ) {
        ref.child(id).addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val product = snapshot.getValue(ProductModel::class.java)
                    callback(product)
                } else {
                    callback(null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(null)
            }
        })
    }

    // Get All Products
    override fun getAllProducts(
        callback: (List<ProductModel>) -> Unit
    ) {
        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                val allProducts = mutableListOf<ProductModel>()

                for (product in snapshot.children) {
                    val data = product.getValue(ProductModel::class.java)

                    if (data != null) {
                        allProducts.add(data)
                    }
                }

                callback(allProducts)
            }

            override fun onCancelled(error: DatabaseError) {
                callback(emptyList())
            }
        })
    }

    // Update Product
    override fun updateProduct(
        product: ProductModel,
        callback: (String, Boolean) -> Unit
    ) {
        // Assumes ProductModel has an id property
        ref.child(product.id)
            .updateChildren(product.toMap())
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback("Product updated successfully", true)
                } else {
                    callback("${it.exception?.message}", false)
                }
            }
    }

    // Delete Product
    override fun deleteProduct(
        id: String,
        callback: (String, Boolean) -> Unit
    ) {
        ref.child(id)
            .removeValue()
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback("Product deleted successfully", true)
                } else {
                    callback("${it.exception?.message}", false)
                }
            }
    }
}