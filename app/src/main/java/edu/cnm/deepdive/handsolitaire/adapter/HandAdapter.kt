package edu.cnm.deepdive.handsolitaire.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import edu.cnm.deepdive.handsolitaire.R
import edu.cnm.deepdive.handsolitaire.databinding.ItemHandBinding
import edu.cnm.deepdive.handsolitaire.model.domain.Card
import edu.cnm.deepdive.handsolitaire.model.domain.Hand

class HandAdapter(private val hand: Hand, private val context: Context) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    private val cardImageUrlFormat: String = context.getString(R.string.card_image_url_format)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return CardViewHolder(ItemHandBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        (holder as CardViewHolder).bind(hand.cards[position])
    }

    override fun getItemCount(): Int = hand.cards.size

    private class CardViewHolder(
        private val binding: ItemHandBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(card: Card) {
            TODO("Implement using Coil card image")
        }

    }
}