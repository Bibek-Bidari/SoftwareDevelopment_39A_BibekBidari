package com.example.myapplication.repository

import com.example.myapplication.model.SignupModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignupRepoImpl : SignupRepo {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val database: FirebaseDatabase by lazy { FirebaseDatabase.getInstance() }
    private val ref: DatabaseReference by lazy { database.getReference("users") }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userId = auth.currentUser?.uid
                    callback(true, "Registered successfully", userId)
                } else {
                    callback(false, task.exception?.message ?: "Registration failed", null)
                }
            }
    }

    override fun saveUserToDatabase(
        id: String,
        model: SignupModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(id).setValue(model)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "User added to database")
                } else {
                    callback(false, task.exception?.message ?: "Failed to save user data")
                }
            }
    }
}
