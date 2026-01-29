package br.com.kayobass.ordersystem.model

class Order(val store: Store) {

    val orders = mutableListOf<Product>()
    var status: OrderStatus = OrderStatus.PROCESSING

    fun addOrder(input: String) {
        val product = store.findProductById(input) ?: store.findProductByName(input)
        if (product != null) {
            print("Enter quantity: ")
            val quantity = readLine()?.toIntOrNull() ?: 1
            product.amount = quantity
            println("Product ${product.name} (${product.amount} un) added to the order.")
            orders.add(product)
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

        val newQuantity = readLine()?.toIntOrNull()
        if(newQuantity != null && newQuantity > 0) {
            productToEdit.amount = newQuantity
            println("Product ${productToEdit.name} quantity updated to ${productToEdit.amount} ${if(productToEdit.amount > 1) "units" else "unit"}.")
        } else if (newQuantity == productToEdit.amount) {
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
                Price: ${if(product.amount == 1) "R$${"%.2f".format(product.price)}" else "R$${"%.2f".format(product.price)} [R$${"%.2f".format(product.totalPrice)}]"}
                Amount: ${product.amount}
                
                """.trimIndent()
            )
        }

        val total = orders.sumOf { it.totalPrice }
        if (showPrice) println("Total Price: R$${"%.2f".format(total)}")
    }

}