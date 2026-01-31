package br.com.kayobass.ordersystem.app

import br.com.kayobass.ordersystem.model.Order
import br.com.kayobass.ordersystem.model.OrderStatus
import br.com.kayobass.ordersystem.model.Store
import br.com.kayobass.ordersystem.utils.Utils

class Menu {
    var option: Int? = null
    val store = Store()
    val order = Order(store)
    var storeIsOpen = false

    fun displayOptions() {
        registerProducts()

        do {
            print(
                """
                    
            +-----------------------------+
            |      Order System Menu      |
            |-----------------------------|
            | 1. Open Store               |
            | 2. ${if (order.orders.isEmpty()) "Create Order" else "Add Order   "}             |
            | 3. Edit Order               |
            | 4. Remove Order             |
            | 5. View Orders              |
            | 6. Clean Orders             |
            | 7. Place Order              |
            | 0. Exit                     |
            +-----------------------------+
            
            Please select an option: 
        """.trimIndent()
            )
            option = readlnOrNull()?.toIntOrNull() ?: -1

            when (option) {
                1 -> {
                    storeIsOpen = true
                    store.listProducts()
                    showEnterAlert(true)
                }

                2 -> {
                    if (!storeIsOpen) {
                        Utils.showBar()
                        println("Please open the store first.")
                        continue
                    }
                    addOrder()
                }

                3 -> {
                    editOrder()
                }

                4 -> {
                    removeOrder()
                }

                5 -> {
                    order.showOrderDetails()
                    showEnterAlert(true)
                }

                6 -> {
                    cleanOrders()
                }

                7 -> {
                    Utils.showBar()
                    placeOrder()
                    showEnterAlert(true)
                }

                0 -> {
                    Utils.showBar()
                    println("Exiting...")
                    break
                }

                else -> {
                    Utils.showBar()
                    println("Invalid option, please try again by entering a number between 0-6.")
                }
            }
        } while (true)
    }

    private fun showEnterAlert(showBar: Boolean) {
        if (showBar) Utils.showBar()

        print("Press ENTER to continue...")
        readln()
    }

    private fun addOrder() {
        print("Enter the product name or ID to add to your order: ")
        val input = readlnOrNull()
        if (!input.isNullOrEmpty()) {
            order.addOrder(input.trim())
        } else {
            println("Please enter a valid product name or ID.")
        }
    }

    private fun removeOrder() {
        var index: Int?

        if (!order.orders.isEmpty()) {
            if (order.orders.size == 1) {
                index = 1
            } else {
                order.showOrderDetails(false)
                print("Enter the product position in your order to remove: ")
                index = readlnOrNull()?.toIntOrNull()
            }

            val range = (1..order.orders.size)
            if (index != null && index in range) {
                val orderRemoved = order.orders[index - 1]
                order.removeOrder(index - 1)

                Utils.showBar()
                println("Product ${orderRemoved.name} removed successfully!")
            } else {
                Utils.showBar()
                println("Invalid product position, try something between ($range).")
            }
        } else {
            println("No products in the order to remove.")
        }
    }

    private fun editOrder() {
        var index: Int?

        if (!order.orders.isEmpty()) {
            if (order.orders.size == 1) {
                index = 1
            } else {
                order.showOrderDetails(false)
                print("Enter the product position in your order to remove: ")
                index = readlnOrNull()?.toIntOrNull()
            }

            val range = (1..order.orders.size)
            if (index != null && index in range) {
                order.editOrder(index - 1)
            } else {
                Utils.showBar()
                println("Invalid product position, try something between ($range).")
            }
        } else {
            println("No products in the order to edit.")
        }
    }

    private fun cleanOrders() {
        if (!order.orders.isEmpty()) {
            print("Are you sure you want to clear all orders? (Y/N): ")
            val confirmation = readlnOrNull()
            if(confirmation.equals("Y", ignoreCase = true)) {
                order.orders.clear()
                Utils.showBar()
                println("All orders have been cleared successfully!")
            } else if(confirmation.equals("N", ignoreCase = true)) {
                Utils.showBar()
                println("Operation cancelled. Orders were not cleared.")
            } else {
                Utils.showBar()
                println("Invalid input. Please enter 'Y' for Yes or 'N' for No.")
            }
        } else {
            println("No products in the order to clean.")
        }
    }

    private fun placeOrder() {
        if (!order.orders.isEmpty()) {
            for (i in 1..10) {
                println("Loading order...")
                println()
            }
            val chanceList = listOf(true, true, true, false)
            val fullOrder = order.orders.map { it.name }.joinToString(" + ")

            if (chanceList.random()) {
                order.status = OrderStatus.APPROVED
                println(
                    """
                Olá! O seu pedido foi aprovado com sucesso!
                Status do pedido: ${order.status}
                Pedido: $fullOrder
                Valor pago: R$${"%.2f".format(order.orders.sumOf { it.totalPrice })}
                Agradecemos pela preferência e esperamos vê-lo novamente em breve!
            """.trimIndent()
                )
                order.orders.clear()
            } else {
                order.status = OrderStatus.DENIED
                println(
                    """
                Olá! Infelizmente, o seu pedido foi negado.
                Status do pedido: ${order.status}
                Pedido: $fullOrder
                Lamentamos o inconveniente e esperamos poder atendê-lo melhor no futuro.
            """.trimIndent()
                )
            }
        } else {
            println("No products in the order to place.")
        }
    }

    private fun registerProducts() {
        with(store) {
            addProduct(
                name = "Hambúrguer Clássico",
                description = "Pão brioche artesanal, hambúrguer bovino 160g grelhado, queijo mussarela derretido, alface americana, tomate fresco e molho especial da casa",
                price = 24.90,
                false
            )
            addProduct(
                name = "Hambúrguer Bacon Supreme",
                description = "Pão brioche, hambúrguer bovino 180g, queijo cheddar cremoso, bacon crocante em tiras, cebola caramelizada e molho barbecue",
                price = 29.90,
                false
            )
            addProduct(
                name = "X-Burguer Simples",
                description = "Pão tradicional, hambúrguer bovino 120g, queijo prato derretido e maionese",
                price = 18.50,
                false
            )
            addProduct(
                name = "Batata Frita Tradicional 400g",
                description = "Batata frita palito, crocante por fora e macia por dentro, porção individual de 400g",
                price = 14.90,
                false
            )
            addProduct(
                name = "Batata Frita com Cheddar e Bacon 400g",
                description = "Batata frita palito 400g coberta com cheddar cremoso e bacon crocante",
                price = 19.90,
                false
            )
            addProduct(
                name = "Combo Hambúrguer + Batata + Refrigerante",
                description = "Hambúrguer clássico, batata frita 300g e refrigerante lata 350ml",
                price = 34.90,
                false
            )
            addProduct(
                name = "Hot Dog Completo",
                description = "Pão de hot dog, salsicha tradicional, purê de batata, vinagrete, milho, ervilha, batata palha e ketchup",
                price = 16.90,
                false
            )
            addProduct(
                name = "Pizza Brotinho Calabresa",
                description = "Massa artesanal, molho de tomate, queijo mussarela, calabresa fatiada e cebola",
                price = 22.90,
                false
            )
            addProduct(
                name = "Pizza Brotinho Marguerita",
                description = "Massa artesanal, molho de tomate, queijo mussarela, tomate fresco e manjericão",
                price = 21.90,
                false
            )
            addProduct(
                name = "Refrigerante Lata 350ml",
                description = "Refrigerante gelado (Coca-Cola, Guaraná ou Fanta)",
                price = 6.00,
                false
            )
            addProduct(
                name = "Suco Natural de Laranja 500ml",
                description = "Suco natural feito na hora, sem adição de açúcar",
                price = 9.50,
                false
            )
            addProduct(
                name = "Milkshake de Chocolate 500ml",
                description = "Milkshake cremoso de chocolate feito com sorvete artesanal",
                price = 16.90,
                false
            )
            addProduct(
                name = "Milkshake de Morango 500ml",
                description = "Milkshake cremoso de morango feito com sorvete artesanal",
                price = 16.90,
                false
            )
            addProduct(
                name = "Brownie com Sorvete",
                description = "Brownie de chocolate quente servido com uma bola de sorvete de creme",
                price = 14.90,
                false
            )
            addProduct(
                name = "Açaí na Tigela 500ml",
                description = "Açaí cremoso acompanhado de granola, banana e leite condensado",
                price = 17.90,
                false
            )

        }
    }

}