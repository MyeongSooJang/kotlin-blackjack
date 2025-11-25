package domain

class Deck() {
    val deck = makeDeck()

    fun makeDeck(): MutableList<Card> =
        Rank.entries.flatMap { rank ->
            Shape.entries.map { shape ->
                Card(shape = shape, rank = rank)
            }
        }.shuffled().toMutableList()

    fun giveCard(): Card {
        return deck.removeAt(0)
    }
}


