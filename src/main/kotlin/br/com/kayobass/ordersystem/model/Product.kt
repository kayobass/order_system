package br.com.kayobass.ordersystem.model


data class Product(
    val name: String,
    val price: Double,
    val description: String,
    val id: String,
    var amount: Int = 0
) {
    val totalPrice: Double
        get() = price * amount

}