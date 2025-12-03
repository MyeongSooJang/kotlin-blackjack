package domain

import constant.Constant.BETTING_MONEY_MIN

data class BettingMoney(val name: String,
                        val amount: Int)
{
    init {
        require(amount >= BETTING_MONEY_MIN) {
            "배팅 금액은 ${BETTING_MONEY_MIN}원 이상이어야 합니다."
        }
    }

    fun win(): Int = (amount * 1.5).toInt()

    fun draw(): Int = amount

    fun lose(): Int = 0
}
