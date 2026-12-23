package com.example.myapplication.model


data class ProductModel(
    var id: String = "",
    var productName: String = "",
    var price: Double = 0.0,
    var desc: String = "",
    var image: String = "",
){
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "id" to id,
            "productName" to productName,
            "price" to price,
            "desc" to desc,
            "image" to image
        )
    }
}
