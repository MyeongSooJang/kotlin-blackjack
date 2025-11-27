package domain

class Deck() {
    private var cards = createShuffledDeck()

    private fun createShuffledDeck(): MutableList<Card> =
        Rank.entries.flatMap { rank ->
            Shape.entries.map { shape ->
                Card(shape = shape, rank = rank)
            }
        }.shuffled().toMutableList()

    fun giveCard(): Card {
        return cards.removeAt(0)
    }

    fun resetDeck() {
        cards = createShuffledDeck()
    }

    fun size(): Int = cards.size

    fun contain(card: Card): Boolean = cards.contains(card)
}
