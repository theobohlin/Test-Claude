package com.pizzarestaurant.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout
import com.pizzarestaurant.app.adapters.PizzaAdapter
import com.pizzarestaurant.app.databinding.ActivityMenuBinding
import com.pizzarestaurant.app.models.Pizza

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding
    private lateinit var adapter: PizzaAdapter
    private val allPizzas = Pizza.getSamplePizzas()
    private var currentCategory = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupRecyclerView()
        setupTabLayout()
        setupCartFab()
    }

    private fun setupRecyclerView() {
        adapter = PizzaAdapter(
            pizzas = allPizzas,
            onItemClick = { pizza ->
                val intent = Intent(this, PizzaDetailActivity::class.java)
                intent.putExtra(PizzaDetailActivity.EXTRA_PIZZA, pizza)
                startActivity(intent)
            },
            onAddToCart = { pizza ->
                CartManager.addItem(pizza, "Medium", emptyList())
                Toast.makeText(this, "${pizza.name} added to cart!", Toast.LENGTH_SHORT).show()
                updateCartBadge()
            }
        )
        binding.rvPizzas.adapter = adapter
    }

    private fun setupTabLayout() {
        Pizza.CATEGORIES.forEach { category ->
            binding.tabLayout.addTab(binding.tabLayout.newTab().setText(category))
        }

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                currentCategory = tab?.text?.toString() ?: "All"
                filterPizzas(currentCategory)
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun filterPizzas(category: String) {
        val filtered = if (category == "All") {
            allPizzas
        } else {
            allPizzas.filter { it.category == category }
        }
        adapter.updateList(filtered)
    }

    private fun setupCartFab() {
        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        updateCartBadge()
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    private fun updateCartBadge() {
        val count = CartManager.getTotalItems()
        binding.tvCartCount.text = count.toString()
        binding.tvCartCount.visibility = if (count > 0) android.view.View.VISIBLE else android.view.View.GONE
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
