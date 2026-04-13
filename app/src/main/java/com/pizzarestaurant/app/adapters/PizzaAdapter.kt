package com.pizzarestaurant.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pizzarestaurant.app.databinding.ItemPizzaBinding
import com.pizzarestaurant.app.models.Pizza

class PizzaAdapter(
    private var pizzas: List<Pizza>,
    private val onItemClick: (Pizza) -> Unit,
    private val onAddToCart: (Pizza) -> Unit
) : RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder>() {

    inner class PizzaViewHolder(private val binding: ItemPizzaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pizza: Pizza) {
            binding.apply {
                tvPizzaName.text = pizza.name
                tvPizzaDescription.text = pizza.description
                tvPizzaPrice.text = String.format("From $%.2f", pizza.basePrice)
                tvPizzaCategory.text = pizza.category
                tvPizzaEmoji.text = pizza.emojiIcon

                root.setOnClickListener { onItemClick(pizza) }
                btnAddToCart.setOnClickListener { onAddToCart(pizza) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PizzaViewHolder {
        val binding = ItemPizzaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PizzaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PizzaViewHolder, position: Int) {
        holder.bind(pizzas[position])
    }

    override fun getItemCount(): Int = pizzas.size

    fun updateList(newPizzas: List<Pizza>) {
        pizzas = newPizzas
        notifyDataSetChanged()
    }
}
