package com.example.myapplication.repository

import com.google.firebase.auth.FirebaseAuth

class LoginRepoImpl : LoginRepo {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    override fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Login successfully")
                } else {
                    callback(false, task.exception?.message ?: "Login failed")
                }
            }
    }

    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Reset email sent to $email")
                } else {
                    callback(false, task.exception?.message ?: "Failed to send reset email")
                }
            }
    }
}
