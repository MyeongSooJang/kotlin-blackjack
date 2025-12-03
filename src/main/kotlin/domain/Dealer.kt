package domain

import constant.Constant.DECK_CARD_COUNT

class Dealer
    (
    var deck: Deck,
) {
    var cards = mutableListOf<Card>()

    init {
        require(deck.size() == DECK_CARD_COUNT) {
            "정상적인 댁을 받지 못했습니다"
        }
    }

    fun drawCard(): Card = deck.giveCard()

    fun drawCards(count: Int): List<Card> {
        val cards = mutableListOf<Card>()
        repeat(count) {
            cards.add(deck.giveCard())
        }
        return cards
    }

    fun dealToSelf() = cards.add(drawCard())

    fun showDealerPlusResult(): PlusResult {
        return PlusResult(cards)
    }

    fun showOneCard() = cards[1]

    fun showCardsExceptHidden(): List<Card> = cards.subList(1, cards.size)

    fun showAllCards(): List<Card> = cards

    fun hit(): Card = deck.giveCard()

    fun receiveCard(card: Card) = cards.add(card)

    fun compareToPlayer(player: Player): GameResult {
        val playerResult = player.showPlusResult()
        return playerResult.compareToDealer(showDealerPlusResult())
    }

}