package br.com.kayobass.ordersystem.utils

object Utils {
    private val usedIds = mutableSetOf<String>()

    private fun generateId(): String {
        val chars = "abcdefghijklmnopqrstuvwxyz0123456789"
        return (1..2)
            .map { chars.random() }
            .joinToString("")
    }

    fun generateUniqueId(): String {
        var id: String
        do {
            id = generateId()
        } while (usedIds.contains(id))
        usedIds.add(id)
        return id
    }

    fun showBar() {
        val bar = "-".repeat(40)
        println(bar)
    }
}