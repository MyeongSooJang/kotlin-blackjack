package view

import constant.Message.BETTING_MONEY_VIEW_MESSAGE
import constant.Message.HIT_VIEW_MESSAGE
import constant.Message.INPUT_VIEW_MESSAGE
import domain.NameValidator
import domain.PlayerAction

class InputView {

    fun readNames(): List<String> {
        println(INPUT_VIEW_MESSAGE)
        return NameValidator.parseName(readln())
    }

    fun readBettingMoney(name: String): String {
        println(String.format(BETTING_MONEY_VIEW_MESSAGE, name))
        return readln()
    }

    fun showStartMessage(names: List<String>) {
        println("딜러와 " + names.joinToString(", ") + "에게 2장의 카드를 나누었습니다.")
    }

    fun readWantsToHit(name: String): PlayerAction {
        println(String.format(HIT_VIEW_MESSAGE, name))
        return PlayerAction.from(readln())
    }
}