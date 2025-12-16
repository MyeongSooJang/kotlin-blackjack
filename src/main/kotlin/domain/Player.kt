package domain

import constant.Constant
import constant.Constant.PLAYER_NAME_RANGE

class Player(
    val name: String,
    val bettingMoney: BettingMoney
) {
    private val hand = mutableListOf<Card>()

    init {
        require(name.length in PLAYER_NAME_RANGE) {
            "이름은 ${PLAYER_NAME_RANGE.first}자 에서  ${PLAYER_NAME_RANGE.last}자 까지 가능합니다"
        }
    }

    fun dealInitialCards(cards: MutableList<Card>) = hand.addAll(cards)

    fun hit(card: Card) = hand.add(card)

    fun showCards(): List<Card> = hand

    fun receiveCard(card: Card) = hand.add(card)

    fun showPlusResult() : PlusResult = PlusResult(hand)

    fun calculateHand() : PlusResult = PlusResult(hand)

    fun checkBlackJack() : Boolean =  calculateHand() ==  PlusResult(Constant.BLACKJACK_NUMBER)
}