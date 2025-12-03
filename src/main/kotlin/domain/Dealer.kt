package domain

import constant.Constant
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
        val dealerResult = showDealerPlusResult()

        val playerBust = playerResult > Constant.BLACKJACK_BUST_NUMBER
        val dealerBust = dealerResult > Constant.BLACKJACK_BUST_NUMBER

        val playerBlackjack = player.showCards().size == 2 && playerResult.value == Constant.BLACKJACK_BUST_NUMBER
        val dealerBlackjack = cards.size == 2 && dealerResult.value == Constant.BLACKJACK_BUST_NUMBER

        return when {
            playerBust -> GameResult.LOSER
            dealerBust -> GameResult.WINNER
            playerBlackjack && dealerBlackjack -> GameResult.DRAW
            playerBlackjack -> GameResult.BLACKJACK
            dealerBlackjack -> GameResult.LOSER
            else -> playerResult.compareToDealer(dealerResult)
        }
    }

}