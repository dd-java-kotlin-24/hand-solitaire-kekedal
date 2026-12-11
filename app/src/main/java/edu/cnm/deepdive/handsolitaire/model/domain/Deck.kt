package edu.cnm.deepdive.handsolitaire.model.domain

import java.util.Collections
import java.util.random.RandomGenerator
import kotlin.collections.take
import kotlin.collections.toMutableList
import kotlin.random.Random
import kotlin.random.asJavaRandom

class Deck {

    private val cards: MutableList<Card> = mutableListOf()

    val size: Int
        get() = cards.size

    val isEmpty: Boolean
        get() = cards.isEmpty()

    init{
        for (suit in Suit.entries) {
            for (rank in Rank.entries) {
                cards.add(Card(rank, suit))
            }
        }
    }

    fun shuffle(rng: Random) {
        cards.shuffle(rng)
    }

    fun draw(): Card {
        return cards.removeFirst()
    }


}