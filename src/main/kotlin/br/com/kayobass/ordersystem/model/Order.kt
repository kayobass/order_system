package br.com.kayobass.ordersystem.model

import br.com.kayobass.ordersystem.utils.Utils

class Order(val store: Store) {

    val orders = mutableListOf<Product>()
    var status: OrderStatus = OrderStatus.PROCESSING

    fun addOrder(input: String) {
        val product = if(input.length < 3) store.findProductById(input) else store.findProductByName(input)
        val productIndex = orders.indexOf(product)
        if (product != null) {

            print("Enter quantity for ${product.name}: ")
            val quantity = readlnOrNull()?.toIntOrNull() ?: 1

            if (quantity >= 1) {
                if (orders.contains(product)) {
                    product.quantity += quantity
                    orders[productIndex] = product
                } else {
                    product.quantity = quantity
                    orders.add(product)
                }
                Utils.showBar()
                println("Product ${product.name} (${quantity} un) added to the order.")
            } else {
                println("Invalid quantity. Please enter a number greater than 0.")
            }

        } else {
            println("Product not found.")
        }
    }

    fun removeOrder(index: Int) {
        orders.removeAt(index)
    }

    fun editOrder(index: Int) {
        val productToEdit = orders[index]

        print("Enter new quantity for ${productToEdit.name}: ")

        val newQuantity = readlnOrNull()?.toIntOrNull()
        if (newQuantity != null && newQuantity >= 0) {
            if (newQuantity == 0) {
                println("Product ${productToEdit.name} removed successfully!")
                removeOrder(index)
            } else {
                productToEdit.quantity = newQuantity
                println(
                    "Product ${productToEdit.name} quantity updated to ${productToEdit.quantity}" +
                            " ${if (productToEdit.quantity > 1) "units" else "unit"}."
                )
            }
        } else if (newQuantity == productToEdit.quantity) {
            println("Quantity remains the same.")
        } else {
            println("Invalid quantity.")
        }
    }

    fun showOrderDetails(showPrice: Boolean = true) {
        if (orders.isEmpty()) {
            println("No products in the order.")
            return
        }

        println("-".repeat(15) + " ORDER DETAILS " + "-".repeat(15))

        orders.forEachIndexed { index, product ->
            println(
                """
                ${index + 1}# ${product.name}
                ${product.description}
                Price: ${
                    if (product.quantity == 1) "R$${"%.2f".format(product.price)}"
                    else "R$${"%.2f".format(product.price)} [R$${
                        "%.2f".format(
                            product.totalPrice
                        )
                    }]"
                }
                Quantity: ${product.quantity}
                
                """.trimIndent()
            )
        }

        val total = orders.sumOf { it.totalPrice }
        if (showPrice) println("Total Price: R$${"%.2f".format(total)}")
    }

    private fun editQuantity() {

    }

}