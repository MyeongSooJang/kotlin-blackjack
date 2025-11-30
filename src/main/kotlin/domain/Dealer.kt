package domain

import constant.Constant.DECK_CARD_COUNT

class Dealer
    (
    var deck: Deck,
) {
    var cards = mutableListOf<Card>()

    init{
        require(deck.size() == DECK_CARD_COUNT){
            "정상적인 댁을 받지 못했습니다"
        }
    }
    fun drawCard():Card = deck.giveCard()

    fun dealToSelf() = cards.add(deck.giveCard())

    fun showDealerPlusResult(): PlusResult {
        return PlusResult(cards)
    }

    fun showCards():List<Card> = cards

    fun hit(): Card = deck.giveCard()

    fun receiveCard(card: Card) = cards.add(card)
}