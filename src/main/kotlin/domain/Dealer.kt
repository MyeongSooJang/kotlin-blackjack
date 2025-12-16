package domain

import constant.Constant
import constant.Constant.DECK_CARD_COUNT

class Dealer
    (
    var deck: Deck,
) {
    var hand = mutableListOf<Card>()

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

    fun dealToSelf() = hand.add(drawCard())

    fun calculateHand(): PlusResult {
        return PlusResult(hand)
    }

    fun showOneCard() = hand[1]

    fun showCardsExceptHidden(): List<Card> = hand.subList(1, hand.size)

    fun showAllCards(): List<Card> = hand

    fun checkBlackJack(): Boolean = calculateHand() == PlusResult(Constant.BLACKJACK_NUMBER)

    fun receiveCard(card: Card) = hand.add(card)

    fun compareToPlayer(player: Player): GameResult {
        val playerResult = player.calculateHand()
        val dealerResult = calculateHand()

        val playerBust = playerResult > Constant.BLACKJACK_NUMBER
        val dealerBust = dealerResult > Constant.BLACKJACK_NUMBER

        val playerBlackjack = player.checkBlackJack()
        val dealerBlackjack = checkBlackJack()

        return when {
            playerBust -> GameResult.LOSER
            dealerBust -> GameResult.WINNER
            playerBlackjack && dealerBlackjack -> GameResult.DRAW
            playerBlackjack -> GameResult.BLACKJACK
            dealerBlackjack -> GameResult.LOSER
            playerResult > dealerResult -> GameResult.WINNER
            playerResult < dealerResult -> GameResult.LOSER
            else -> GameResult.DRAW
        }
    }

}