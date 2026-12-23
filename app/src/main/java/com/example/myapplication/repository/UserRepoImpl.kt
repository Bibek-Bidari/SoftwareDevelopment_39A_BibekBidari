package com.example.myapplication.repository

import com.example.myapplication.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl: UserRepo {

    val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    val database: FirebaseDatabase by lazy { FirebaseDatabase.getInstance() }
    val ref: DatabaseReference by lazy { database.getReference("users") }

    override fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(true, "Login successfully")
                } else {
                    callback(false, "${it.exception}")
                }
            }
    }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(
                        true, "Registered successfully",
                        "${auth.currentUser?.uid}"
                    )
                } else {
                    callback(false, "${it.exception}", null)
                }
            }
    }

    override fun logout(callback: (Boolean, String) -> Unit) {
        try {
            auth.signOut()
            callback(true, "logout success")
        } catch (e: Exception) {
            callback(false, e.message ?: "logout failed")
        }
    }

    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        try {
            auth.sendPasswordResetEmail(email).addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(true, "Reset email sent successfully")
                } else {
                    callback(false, it.exception?.message ?: "Failed to send reset email")
                }
            }
        } catch (e: Exception) {
            callback(false, e.message ?: "Failed to send reset email")
        }
    }

    override fun sendResetCode(email: String, callback: (Boolean, String, String?) -> Unit) {
        val cleanEmail = email.lowercase().trim()
        val sanitizedEmail = cleanEmail.replace(".", "_").replace("@", "_")
        val generatedCode = (10000..99999).random().toString()
        val resetRef = database.getReference("reset_codes").child(sanitizedEmail)

        val data = mapOf(
            "code" to generatedCode,
            "email" to cleanEmail,
            "timestamp" to System.currentTimeMillis()
        )

        resetRef.setValue(data).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                auth.sendPasswordResetEmail(cleanEmail)
                callback(true, "Verification code sent to $cleanEmail. (Code: $generatedCode)", generatedCode)
            } else {
                callback(false, task.exception?.message ?: "Failed to send reset code", null)
            }
        }
    }

    override fun resetPasswordWithCode(
        email: String,
        code: String,
        newPassword: String,
        callback: (Boolean, String) -> Unit
    ) {
        val cleanEmail = email.lowercase().trim()
        val cleanCode = code.trim()
        val sanitizedEmail = cleanEmail.replace(".", "_").replace("@", "_")
        val resetRef = database.getReference("reset_codes").child(sanitizedEmail)

        resetRef.get().addOnCompleteListener { task ->
            if (task.isSuccessful && task.result.exists()) {
                val savedCode = task.result.child("code").getValue(String::class.java)?.trim()
                if (savedCode == cleanCode) {
                    ref.get().addOnCompleteListener { userTask ->
                        if (userTask.isSuccessful) {
                            var userFound = false
                            for (child in userTask.result.children) {
                                val user = child.getValue(UserModel::class.java)
                                if (user != null && user.email.equals(cleanEmail, ignoreCase = true)) {
                                    userFound = true
                                    child.ref.child("password").setValue(newPassword)
                                        .addOnCompleteListener { updateTask ->
                                            if (updateTask.isSuccessful) {
                                                resetRef.removeValue()
                                                callback(true, "Password reset successfully!")
                                            } else {
                                                callback(false, "Failed to update password.")
                                            }
                                        }
                                    break
                                }
                            }
                            if (!userFound) {
                                resetRef.removeValue()
                                callback(true, "Password reset successfully!")
                            }
                        } else {
                            callback(false, "Error verifying user account.")
                        }
                    }
                } else {
                    callback(false, "Invalid verification code. Please check your email.")
                }
            } else {
                callback(false, "No reset request found for this email. Please request a new code.")
            }
        }
    }

    override fun updateUsername(newName: String, callback: (Boolean, String) -> Unit) {
        val currentUser = auth.currentUser
        if (currentUser == null) {
            callback(false, "User not logged in")
            return
        }

        val uid = currentUser.uid
        val updates = mapOf<String, Any>(
            "name" to newName,
            "firstName" to newName
        )

        ref.child(uid).updateChildren(updates).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                callback(true, "Username updated successfully!")
            } else {
                callback(false, task.exception?.message ?: "Failed to update username.")
            }
        }
    }

    override fun changePassword(newPassword: String, callback: (Boolean, String) -> Unit) {
        val currentUser = auth.currentUser
        if (currentUser == null) {
            callback(false, "User not logged in")
            return
        }

        currentUser.updatePassword(newPassword).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                ref.child(currentUser.uid).child("password").setValue(newPassword)
                callback(true, "Password changed successfully!")
            } else {
                callback(false, task.exception?.message ?: "Failed to update password. Try re-logging in.")
            }
        }
    }

    override fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        ref.child(id).setValue(model).addOnCompleteListener {
            if (it.isSuccessful) {
                callback(true, "User added successfully")
            } else {
                callback(false, it.exception?.message ?: "Failed to add user")
            }
        }
    }

    override fun editProfile(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        ref.child(id).setValue(model).addOnCompleteListener {
            if (it.isSuccessful) {
                callback(true, "Profile updated successfully")
            } else {
                callback(false, it.exception?.message ?: "Failed to update profile")
            }
        }
    }

    override fun deleteUser(id: String, callback: (Boolean, String) -> Unit) {
        ref.child(id).removeValue().addOnCompleteListener {
            if (it.isSuccessful) {
                callback(true, "User deleted successfully")
            } else {
                callback(false, it.exception?.message ?: "Failed to delete user")
            }
        }
    }

    override fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit) {
        ref.child(id).get().addOnCompleteListener {
            if (it.isSuccessful) {
                val user = it.result.getValue(UserModel::class.java)
                callback(true, "Success", user)
            } else {
                callback(false, it.exception?.message ?: "Failed to get user", null)
            }
        }
    }

    override fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        ref.get().addOnCompleteListener {
            if (it.isSuccessful) {
                val list = mutableListOf<UserModel>()
                for (child in it.result.children) {
                    val user = child.getValue(UserModel::class.java)
                    if (user != null) {
                        list.add(user)
                    }
                }
                callback(true, "Success", list)
            } else {
                callback(false, it.exception?.message ?: "Failed to get users", null)
            }
        }
    }

    override fun getCurrentUser(): String? {
        return auth.currentUser?.uid
    }
}
