package domain

import constant.Message
import view.InputView
import kotlin.text.toInt
import kotlin.text.toIntOrNull

class BettingMoneyParser(
    val view: InputView,
    val names: List<String>
) {
    fun parseBettingMoney(): List<Int> =
        names.map { name ->
            val input = view.readBettingMoney(name)
            validateBettingMoney(input)
            input.toInt()
        }.toList()

    private fun validateBettingMoney(name: String) {
        name.toIntOrNull() ?: throw IllegalArgumentException(Message.INCORRECT_BETTING_MONEY_MESSAGE)
    }
}