package domain

import constant.Constant.PLAYER_NAME_RANGE

class Player(val name: String) {
    init {
        require(name.length in PLAYER_NAME_RANGE) {
            "이름은 ${PLAYER_NAME_RANGE.first}자 에서  ${PLAYER_NAME_RANGE.last}자 까지 가능합니다"
        }
    }
    val hand = mutableListOf<Card>()

    fun dealInitialCards(cards: MutableList<Card>) = hand.addAll(cards)

    fun hit(card: Card) = hand.add(card)

    fun showCards(): MutableList<Card> = hand

    fun showPlusResult() : PlusResult = PlusResult(hand)
}