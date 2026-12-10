package edu.cnm.deepdive.handsolitaire.service

import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import java.util.concurrent.CompletableFuture

/**
 * Declares functions for creating and manipulating hands in HandSolitaire.
 */
interface GameService {
    /**
     * Creates a new hand.
     *
     * @return a [CompletableFuture] that will eventually contain the new hand.
     */
    fun newGame(): CompletableFuture<Hand>

    /**
     * Draws a card from the deck and adds it to the hand.
     *
     * @param hand the [Hand] to which the card will be added.
     * @return a [CompletableFuture] that will eventually contain the updated hand.
     */
    fun draw(hand: Hand): CompletableFuture<Hand>

    /**
     * Applies the hand reduction rules to the specified [Hand], removing eligible cards when the
     * last card and the fourth card from the end have matching rank or suit.
     *
     * @param hand the [Hand] to reduce.
     * @return a [CompletableFuture] that will eventually contain the reduced hand.
     */
    fun reduce(hand: Hand): CompletableFuture<Hand>

    /**
     * Performs one of the final pulls after the deck is empty, moving the left-most card in the hand to the
     * right of the hand.
     *
     * @param hand the [Hand] on which the final pull will be performed.
     * @return a [CompletableFuture] that will eventually contain the updated hand.
     */
    fun lastPull(hand: Hand): CompletableFuture<Hand>
}