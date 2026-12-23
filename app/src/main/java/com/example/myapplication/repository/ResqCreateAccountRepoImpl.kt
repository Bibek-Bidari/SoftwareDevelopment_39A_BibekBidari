package com.example.myapplication.repository

import com.example.myapplication.model.ResqCreateAccountModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class ResqCreateAccountRepoImpl : ResqCreateAccountRepo {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val database: FirebaseDatabase by lazy { FirebaseDatabase.getInstance() }
    private val ref: DatabaseReference by lazy { database.getReference("resq_users") }

    override fun createAccount(
        model: ResqCreateAccountModel,
        callback: (Boolean, String) -> Unit
    ) {
        if (model.fullName.isBlank() || model.phoneNumber.isBlank() || model.email.isBlank() || model.password.isBlank()) {
            callback(false, "Please fill in all fields")
            return
        }

        if (!model.agreedToTerms) {
            callback(false, "You must agree to the Terms of Service and Privacy Policy")
            return
        }

        auth.createUserWithEmailAndPassword(model.email.trim(), model.password)
            .addOnCompleteListener { authTask ->
                if (authTask.isSuccessful) {
                    val userId = auth.currentUser?.uid ?: ref.push().key ?: ""
                    model.id = userId
                    ref.child(userId).setValue(model)
                        .addOnCompleteListener { dbTask ->
                            if (dbTask.isSuccessful) {
                                callback(true, "Account created successfully")
                            } else {
                                callback(false, dbTask.exception?.message ?: "Failed to save user data")
                            }
                        }
                } else {
                    callback(false, authTask.exception?.message ?: "Authentication registration failed")
                }
            }
    }
}
