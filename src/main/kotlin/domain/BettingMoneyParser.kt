package domain

import constant.Message

class BettingMoneyParser {
    companion object {
        fun parse(amount: String): BettingMoney {
            val value = amount.toIntOrNull()
                ?: throw IllegalArgumentException(Message.INVALID_BETTING_MONEY_ERROR_MESSAGE)
            return BettingMoney(value)
        }
    }
}