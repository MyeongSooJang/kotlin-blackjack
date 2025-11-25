package domain

import constant.Constant.BETTING_MONEY_MIN

data class BettingMoney(val amount: Int) {

    init {
        require(amount >= BETTING_MONEY_MIN) {
            "배팅 금액은 ${BETTING_MONEY_MIN}원 이상이어야 합니다."
        }
    }

    operator fun plus(other: BettingMoney) = BettingMoney(amount + other.amount)
    operator fun minus(other: BettingMoney) = BettingMoney(amount - other.amount)
    operator fun times(other: Int) = BettingMoney(amount * other)
}