package com.pizzarestaurant.app

import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pizzarestaurant.app.databinding.ActivityPizzaDetailBinding
import com.pizzarestaurant.app.models.Pizza

class PizzaDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPizzaDetailBinding
    private lateinit var pizza: Pizza
    private var selectedSize = "Medium"
    private val toppingCheckboxes = mutableListOf<CheckBox>()

    companion object {
        const val EXTRA_PIZZA = "extra_pizza"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPizzaDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        @Suppress("DEPRECATION")
        pizza = intent.getSerializableExtra(EXTRA_PIZZA) as Pizza
        supportActionBar?.title = pizza.name

        bindPizzaData()
        setupSizeSelector()
        setupToppings()
        setupAddToCartButton()
    }

    private fun bindPizzaData() {
        binding.apply {
            tvDetailPizzaEmoji.text = pizza.emojiIcon
            tvDetailPizzaName.text = pizza.name
            tvDetailPizzaCategory.text = pizza.category
            tvDetailPizzaDescription.text = pizza.description
            tvBasePrice.text = String.format("Base price: $%.2f", pizza.basePrice)
        }
        updatePriceDisplay()
    }

    private fun setupSizeSelector() {
        binding.rgSize.setOnCheckedChangeListener { _, checkedId ->
            selectedSize = when (checkedId) {
                binding.rbSmall.id -> "Small"
                binding.rbMedium.id -> "Medium"
                binding.rbLarge.id -> "Large"
                binding.rbXL.id -> "XL"
                else -> "Medium"
            }
            updatePriceDisplay()
        }
        binding.rbMedium.isChecked = true
    }

    private fun setupToppings() {
        pizza.availableToppings.forEach { topping ->
            val checkbox = CheckBox(this).apply {
                text = topping
                textSize = 14f
                setTextColor(resources.getColor(R.color.text_primary, theme))
                setOnCheckedChangeListener { _, _ -> updatePriceDisplay() }
            }
            binding.llToppings.addView(checkbox)
            toppingCheckboxes.add(checkbox)
        }
    }

    private fun getSelectedToppings(): List<String> {
        return toppingCheckboxes
            .filter { it.isChecked }
            .map { it.text.toString() }
    }

    private fun updatePriceDisplay() {
        val sizeMultiplier = when (selectedSize) {
            "Small" -> 0.80
            "Medium" -> 1.00
            "Large" -> 1.30
            "XL" -> 1.55
            else -> 1.00
        }
        val toppingsCost = getSelectedToppings().size * 1.50
        val totalPrice = pizza.basePrice * sizeMultiplier + toppingsCost
        binding.btnAddToCart.text = String.format("Add to Cart  •  $%.2f", totalPrice)
    }

    private fun setupAddToCartButton() {
        binding.btnAddToCart.setOnClickListener {
            val toppings = getSelectedToppings()
            CartManager.addItem(pizza, selectedSize, toppings)
            Toast.makeText(this, "${pizza.name} ($selectedSize) added to cart!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, CartActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
