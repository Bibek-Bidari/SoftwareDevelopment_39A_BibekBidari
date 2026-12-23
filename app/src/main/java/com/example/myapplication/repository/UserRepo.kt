package com.example.myapplication.repository

import com.example.myapplication.model.UserModel

interface UserRepo {

    //authentication
    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    )

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String?) -> Unit
    )

    fun logout(callback: (Boolean, String) -> Unit)

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)

    fun sendResetCode(email: String, callback: (Boolean, String, String?) -> Unit)

    fun resetPasswordWithCode(
        email: String,
        code: String,
        newPassword: String,
        callback: (Boolean, String) -> Unit
    )

    //database
    fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit)

    fun getUserById(id:String,
                    callback: (Boolean, String, UserModel?) -> Unit)


    fun getAllUser(callback: (Boolean, String,List<UserModel>?) -> Unit)

    fun editProfile(id: String,model: UserModel,callback: (Boolean, String) -> Unit)

    fun updateUsername(newName: String, callback: (Boolean, String) -> Unit)

    fun changePassword(newPassword: String, callback: (Boolean, String) -> Unit)

    fun deleteUser(id: String,callback: (Boolean, String) -> Unit)

    fun getCurrentUser() : String?

}
