package edu.cnm.deepdive.handsolitaire.model.domain


class Hand(val deck: Deck) {

    private val _cards: MutableList<Card> = mutableListOf()
    val cards: List<Card>
        get() = _cards.toList()
    private var lastPullCount: Int = 3

    val isDeckEmpty: Boolean
        get() = deck.isEmpty

    val isLastPullDone: Boolean
        get() = lastPullCount <= 0

    init {
        repeat(4) {
            _cards.add(deck.draw())
        }
    }

    fun draw() {
        check(!isDeckEmpty) { "Cannot draw from empty deck" }
        _cards.addLast(deck.draw())
    }

    fun reduce() {
        if (_cards.size >= 4) {
            val firstCard = _cards.last()
            val fourthCard = _cards[_cards.size - 4]
            if (firstCard.rank == fourthCard.rank) {
                _cards.subList(_cards.size - 4, _cards.size).clear()
            } else if (firstCard.suit == fourthCard.suit) {
                _cards.subList(_cards.size - 3, _cards.size - 1).clear()
            }
        }
    }

    fun lastPull() {
        check(!isLastPullDone && isDeckEmpty) { "Only three pulls valid at end of deck" }
        _cards.addLast(_cards.removeFirst())
        lastPullCount--
    }

    override fun toString(): String {
        return _cards.joinToString(" ")
    }


}