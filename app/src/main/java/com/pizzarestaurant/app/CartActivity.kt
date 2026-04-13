package com.pizzarestaurant.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.pizzarestaurant.app.adapters.CartAdapter
import com.pizzarestaurant.app.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupRecyclerView()
        setupCheckoutButton()
        setupContinueShopping()
        refreshCart()
    }

    override fun onResume() {
        super.onResume()
        refreshCart()
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(
            items = CartManager.items,
            onIncrement = { item ->
                CartManager.incrementQuantity(item)
                refreshCart()
            },
            onDecrement = { item ->
                CartManager.decrementQuantity(item)
                refreshCart()
            },
            onRemove = { item ->
                CartManager.removeItem(item)
                refreshCart()
            }
        )
        binding.rvCartItems.adapter = adapter
    }

    private fun refreshCart() {
        adapter.updateList(CartManager.items)
        updateSummary()
        updateEmptyState()
    }

    private fun updateSummary() {
        val subtotal = CartManager.getTotalPrice()
        val deliveryFee = if (subtotal > 0) 3.99 else 0.0
        val tax = subtotal * 0.08
        val total = subtotal + deliveryFee + tax

        binding.tvSubtotal.text = String.format("$%.2f", subtotal)
        binding.tvDeliveryFee.text = String.format("$%.2f", deliveryFee)
        binding.tvTax.text = String.format("$%.2f", tax)
        binding.tvTotal.text = String.format("$%.2f", total)
    }

    private fun updateEmptyState() {
        if (CartManager.isEmpty()) {
            binding.emptyCartLayout.visibility = android.view.View.VISIBLE
            binding.cartContentLayout.visibility = android.view.View.GONE
            binding.btnCheckout.isEnabled = false
        } else {
            binding.emptyCartLayout.visibility = android.view.View.GONE
            binding.cartContentLayout.visibility = android.view.View.VISIBLE
            binding.btnCheckout.isEnabled = true
        }
    }

    private fun setupCheckoutButton() {
        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, OrderConfirmationActivity::class.java))
        }
    }

    private fun setupContinueShopping() {
        binding.btnContinueShopping.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
