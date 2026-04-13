package com.pizzarestaurant.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pizzarestaurant.app.databinding.ItemCartBinding
import com.pizzarestaurant.app.models.CartItem

class CartAdapter(
    private var items: List<CartItem>,
    private val onIncrement: (CartItem) -> Unit,
    private val onDecrement: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartItem) {
            binding.apply {
                tvItemName.text = item.displayName()
                tvItemPrice.text = String.format("$%.2f", item.totalPrice())
                tvQuantity.text = item.quantity.toString()
                tvItemEmoji.text = item.pizza.emojiIcon

                if (item.extraToppings.isNotEmpty()) {
                    tvExtraToppings.text = "+ ${item.extraToppings.joinToString(", ")}"
                    tvExtraToppings.visibility = android.view.View.VISIBLE
                } else {
                    tvExtraToppings.visibility = android.view.View.GONE
                }

                btnIncrement.setOnClickListener { onIncrement(item) }
                btnDecrement.setOnClickListener { onDecrement(item) }
                btnRemove.setOnClickListener { onRemove(item) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<CartItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
