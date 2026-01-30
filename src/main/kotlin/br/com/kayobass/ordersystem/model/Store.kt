package br.com.kayobass.ordersystem.model

import br.com.kayobass.ordersystem.utils.Utils

class Store {
    var products = mutableListOf<Product>()

    fun addProduct(name: String, description: String, price: Double, showLog: Boolean = true) {
        if (products.any { it.name == name && it.description == description }) {
            println("Product $name already exists!")
        } else {
            Product(name, price, description, Utils.generateUniqueId()).also { products.add(it) }
            if (showLog) println("Product $name added successfully!")
        }
    }

    fun listProducts() {
        if (products.isEmpty()) {
            println("No products available.")
            return
        }

        println("-".repeat(15) + " PRODUCTS " + "-".repeat(15))

        products.forEach { product ->
            println(
                """
                Name: ${product.name}
                Description: ${product.description}
                Price: R$${"%.2f".format(product.price)}
                ID: ${product.id}
                
                """.trimIndent()
            )
        }

    }

    fun findProductById(id: String): Product? {
        return products.find { it.id == id }
    }

    fun findProductByName(name: String): Product? {
        return products.find { it.name.contains(name, true) }
    }
}