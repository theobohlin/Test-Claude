package com.pizzarestaurant.app

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.pizzarestaurant.app.databinding.ActivityOrderConfirmationBinding

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderConfirmationBinding
    private val orderNumber = (100000..999999).random()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val itemCount = CartManager.getTotalItems()
        val total = CartManager.getTotalPrice()
        val deliveryFee = 3.99
        val tax = total * 0.08
        val grandTotal = total + deliveryFee + tax

        binding.apply {
            tvOrderNumber.text = "Order #$orderNumber"
            tvItemCount.text = "$itemCount item${if (itemCount != 1) "s" else ""}"
            tvOrderTotal.text = String.format("$%.2f", grandTotal)
            tvEstimatedTime.text = "25–40 minutes"
        }

        CartManager.clear()

        binding.btnTrackOrder.setOnClickListener {
            // Simulate order tracking — navigate back to home
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        binding.btnBackToMenu.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        // Animate the checkmark after a short delay
        Handler(Looper.getMainLooper()).postDelayed({
            binding.tvCheckmark.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(400)
                .start()
        }, 300)
    }

    override fun onBackPressed() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
