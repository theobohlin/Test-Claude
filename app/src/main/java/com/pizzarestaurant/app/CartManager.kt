package com.pizzarestaurant.app

import com.pizzarestaurant.app.models.CartItem
import com.pizzarestaurant.app.models.Pizza

object CartManager {
    private val _items = mutableListOf<CartItem>()
    val items: List<CartItem> get() = _items.toList()

    fun addItem(pizza: Pizza, size: String, toppings: List<String>) {
        val existing = _items.find { it.pizza.id == pizza.id && it.size == size && it.extraToppings == toppings }
        if (existing != null) {
            val index = _items.indexOf(existing)
            _items[index] = existing.copy(quantity = existing.quantity + 1)
        } else {
            _items.add(CartItem(pizza, 1, size, toppings))
        }
    }

    fun removeItem(item: CartItem) {
        _items.remove(item)
    }

    fun incrementQuantity(item: CartItem) {
        val index = _items.indexOf(item)
        if (index >= 0) {
            _items[index] = item.copy(quantity = item.quantity + 1)
        }
    }

    fun decrementQuantity(item: CartItem) {
        val index = _items.indexOf(item)
        if (index >= 0) {
            if (item.quantity <= 1) {
                _items.removeAt(index)
            } else {
                _items[index] = item.copy(quantity = item.quantity - 1)
            }
        }
    }

    fun getTotalPrice(): Double = _items.sumOf { it.totalPrice() }

    fun getTotalItems(): Int = _items.sumOf { it.quantity }

    fun clear() = _items.clear()

    fun isEmpty(): Boolean = _items.isEmpty()
}
