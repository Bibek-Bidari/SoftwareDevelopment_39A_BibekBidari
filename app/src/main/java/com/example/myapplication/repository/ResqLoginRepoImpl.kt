package com.example.myapplication.repository

import com.example.myapplication.model.ResqLoginModel
import com.google.firebase.auth.FirebaseAuth

class ResqLoginRepoImpl : ResqLoginRepo {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    override fun login(model: ResqLoginModel, callback: (Boolean, String) -> Unit) {
        if (model.email.isBlank() || model.password.isBlank()) {
            callback(false, "Please fill in all fields")
            return
        }

        auth.signInWithEmailAndPassword(model.email.trim(), model.password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Login successful as ${model.role}")
                } else {
                    callback(false, task.exception?.message ?: "Login failed")
                }
            }
    }

    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        if (email.isBlank()) {
            callback(false, "Please enter your email address")
            return
        }

        auth.sendPasswordResetEmail(email.trim())
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Reset link sent to $email")
                } else {
                    callback(false, task.exception?.message ?: "Failed to send reset email")
                }
            }
    }
}
