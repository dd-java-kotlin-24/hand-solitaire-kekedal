package edu.cnm.deepdive.handsolitaire.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import edu.cnm.deepdive.handsolitaire.R
import edu.cnm.deepdive.handsolitaire.databinding.ItemHandBinding
import edu.cnm.deepdive.handsolitaire.model.domain.Card
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import edu.cnm.deepdive.handsolitaire.model.domain.Rank
import edu.cnm.deepdive.handsolitaire.model.domain.Suit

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

    private inner class CardViewHolder(
        private val binding: ItemHandBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(card: Card) {
            binding.cardImage.load(buildImageUrl(card))
        }

        private fun buildImageUrl(card: Card): String {
            return cardImageUrlFormat.format(rankCharacterMap[card.rank], suitCharacterMap[card.suit])
        }
    }
}

private val suitCharacterMap: Map<Suit, Char> = mapOf(
    Suit.CLUBS to 'C',
    Suit.DIAMONDS to 'D',
    Suit.HEARTS to 'H',
    Suit.SPADES to 'S',
)

private val rankCharacterMap: Map<Rank, Char> = mapOf(
    Rank.ACE to 'A',
    Rank.KING to 'K',
    Rank.QUEEN to 'Q',
    Rank.JACK to 'J',
    Rank.TEN to '0',
    Rank.NINE to '9',
    Rank.EIGHT to '8',
    Rank.SEVEN to '7',
    Rank.SIX to '6',
    Rank.FIVE to '5',
    Rank.FOUR to '4',
    Rank.THREE to '3',
    Rank.TWO to '2',
)