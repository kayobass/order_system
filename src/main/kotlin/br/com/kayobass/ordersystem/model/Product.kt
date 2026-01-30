package br.com.kayobass.ordersystem.model


data class Product(
    val name: String,
    val price: Double,
    val description: String,
    val id: String,
    var quantity: Int = 0
) {
    val totalPrice: Double
        get() = price * quantity

}