package edu.cnm.deepdive.handsolitaire.service

import edu.cnm.deepdive.handsolitaire.model.domain.Deck
import edu.cnm.deepdive.handsolitaire.model.domain.Hand
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.future.future
import java.util.concurrent.CompletableFuture
import kotlin.random.Random

class GameServiceImpl @Inject constructor(private val random: Random) : GameService {

    private val scope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default.limitedParallelism(1)
    )

    override fun newGame(): CompletableFuture<Hand> =
        scope.future {
            val deck = Deck()
            deck.shuffle(random)
            Hand(deck)
        }

    override fun draw(hand: Hand): CompletableFuture<Hand> =
        scope.future {
            hand.draw()
            hand
        }

    override fun reduce(hand: Hand): CompletableFuture<Hand> =
        scope.future {
            hand.reduce()
            hand
        }

    override fun lastPull(hand: Hand): CompletableFuture<Hand> =
        scope.future {
            hand.lastPull()
            hand
        }
}
