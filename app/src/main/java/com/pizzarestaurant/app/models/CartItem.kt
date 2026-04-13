package com.pizzarestaurant.app.models

import java.io.Serializable

data class CartItem(
    val pizza: Pizza,
    var quantity: Int,
    val size: String,
    val extraToppings: List<String> = emptyList()
) : Serializable {

    fun itemPrice(): Double {
        val sizeMultiplier = when (size) {
            "Small" -> 0.80
            "Medium" -> 1.00
            "Large" -> 1.30
            "XL" -> 1.55
            else -> 1.00
        }
        val toppingsCost = extraToppings.size * 1.50
        return pizza.basePrice * sizeMultiplier + toppingsCost
    }

    fun totalPrice(): Double = itemPrice() * quantity

    fun displayName(): String = "${pizza.name} ($size)"
}
