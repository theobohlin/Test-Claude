package com.pizzarestaurant.app.models

import java.io.Serializable

data class Pizza(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val basePrice: Double,
    val emojiIcon: String = "🍕",
    val backgroundColor: Int = 0,
    val availableToppings: List<String> = DEFAULT_TOPPINGS
) : Serializable {
    companion object {
        val DEFAULT_TOPPINGS = listOf(
            "Extra Cheese",
            "Mushrooms",
            "Black Olives",
            "Green Peppers",
            "Onions",
            "Jalapeños",
            "Anchovies",
            "Sun-dried Tomatoes",
            "Roasted Garlic",
            "Spinach"
        )

        fun getSamplePizzas(): List<Pizza> = listOf(
            Pizza(
                id = 1,
                name = "Margherita",
                description = "Classic tomato sauce, fresh mozzarella, and fragrant basil on our house-made dough.",
                category = "Classic",
                basePrice = 12.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 2,
                name = "Pepperoni",
                description = "Loaded with premium pepperoni slices over zesty tomato sauce and melted mozzarella.",
                category = "Classic",
                basePrice = 14.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 3,
                name = "BBQ Chicken",
                description = "Smoky BBQ sauce, grilled chicken, red onions, and cilantro on a golden crust.",
                category = "Specialty",
                basePrice = 15.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 4,
                name = "Veggie Supreme",
                description = "A garden of bell peppers, mushrooms, olives, onions, and tomatoes on marinara.",
                category = "Vegetarian",
                basePrice = 13.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 5,
                name = "Hawaiian",
                description = "Sweet pineapple chunks, smoked ham, and mozzarella on classic tomato sauce.",
                category = "Classic",
                basePrice = 14.49,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 6,
                name = "Meat Lovers",
                description = "Pepperoni, sausage, bacon, ham, and ground beef for the ultimate carnivore feast.",
                category = "Specialty",
                basePrice = 16.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 7,
                name = "Buffalo Chicken",
                description = "Spicy buffalo sauce, tender chicken, celery, and blue cheese crumbles.",
                category = "Specialty",
                basePrice = 15.49,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 8,
                name = "Four Cheese",
                description = "A rich blend of mozzarella, parmesan, gouda, and gorgonzola on white sauce.",
                category = "Vegetarian",
                basePrice = 13.49,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 9,
                name = "Truffle Mushroom",
                description = "Truffle oil, wild mushrooms, fontina, and fresh thyme on creamy white sauce.",
                category = "Vegetarian",
                basePrice = 17.99,
                emojiIcon = "🍕"
            ),
            Pizza(
                id = 10,
                name = "Spicy Diavola",
                description = "Fiery Calabrian chiles, spicy salami, mozzarella, and a drizzle of hot honey.",
                category = "Specialty",
                basePrice = 16.49,
                emojiIcon = "🍕"
            )
        )

        val CATEGORIES = listOf("All", "Classic", "Specialty", "Vegetarian")
    }
}
