package com.example.myapplication.model

data class UserModel(
    var id: String="",
    var name: String="",
    var email: String="",
    var password: String="",
    var firstName: String="",
    var lastName: String="",
)
{
    fun toMap(): Map<String, Any?>{
        return mapOf(
            "name" to  name,
            "password" to password,
            "firstName" to firstName,
            "lastName" to lastName,

        )
    }
}

