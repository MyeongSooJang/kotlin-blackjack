package view

import constant.Message.BETTING_MONEY_VIEW_MESSAGE
import constant.Message.HIT_VIEW_MESSAGE
import constant.Message.INPUT_VIEW_MESSAGE
import domain.Action
import domain.BettingMoney
import domain.BettingMoneyParser
import domain.NameValidator

class InputView {

    fun readNames(): List<String> {
        println(INPUT_VIEW_MESSAGE)
        return NameValidator.parseName(readln())
    }

    fun readBettingMoney(names: List<String>): List<BettingMoney> =
        names.map { name ->
            println(String.format(BETTING_MONEY_VIEW_MESSAGE, name))
            BettingMoneyParser.parse(readln())
        }.toList()

    fun showStartMessage(names: List<String>) {
        println("딜러와 " + names.joinToString(", ") + "에게 2장의 카드를 나누었습니다.")
    }

    fun readWantsToHit(name: String): Action {
        println(String.format(HIT_VIEW_MESSAGE, name))
        return Action.from(readln())
    }
}


