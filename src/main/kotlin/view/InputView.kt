package view

import constant.Message.BETTING_MONEY_VIEW_MESSAGE
import constant.Message.HIT_VIEW_MESSAGE
import constant.Message.INPUT_VIEW_MESSAGE

class InputView {
    fun readNames(): String {
        println(INPUT_VIEW_MESSAGE)
        return readln()
    }

    fun readBettingMoney(name: String): String {
        println(String.format(BETTING_MONEY_VIEW_MESSAGE, name))
        return readln()
    }

    fun readWantsToHit(name: String): String {
        println(String.format(HIT_VIEW_MESSAGE, name))
        return readln()
    }
}