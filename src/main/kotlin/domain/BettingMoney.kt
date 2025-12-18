package domain

import constant.Constant.BETTING_MONEY_MIN

data class BettingMoney(val amount: Int) {
    init {
        require(amount >= BETTING_MONEY_MIN) {
            "배팅 금액은 ${BETTING_MONEY_MIN}원 이상이어야 합니다."
        }
    }
    operator fun plus(int: Int): Int = amount + int
    operator fun plus(bet: BettingMoney): Int = amount + bet.amount
    operator fun minus(int: Int): Int = amount - int

    fun blackJackPrize(): Int = (amount * 1.5).toInt()
    fun winPrize(): Int = amount
    fun drawPrize(): Int = 0
    fun losePrize(): Int = -amount
}
