package domain

class Dealer
    (
    var deck: Deck,
) {
    var cards = mutableListOf<Card>()

    fun dealToPlayer(): MutableList<Card> {
        val firstCards = mutableListOf<Card>()
        repeat(2) {
            firstCards.add(deck.giveCard())
        }
        return firstCards
    }

    fun dealToSelf() {
        repeat(2) {
            cards.add(deck.giveCard())
        }
    }

    fun showDealerPlusResult(): PlusResult {
        return PlusResult(cards)
    }

    fun showCards():List<Card> = cards

    fun hit(): Card = deck.giveCard()
}