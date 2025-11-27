package domain

import constant.Constant.BLACKJACK_BUST_NUMBER

data class PlusResult(var value: Int) {
    init {
        require(value > 0) {
            "Value must be positive"
        }

        require(value <= BLACKJACK_BUST_NUMBER) {
            "총 합이 21을 넘어 Bust 되었습니다"
        }
    }

    fun compareToDealer(dealerResult: PlusResult): GameResult =
        when {
            value < dealerResult.value -> GameResult.LOSER
            value > dealerResult.value -> GameResult.WINNER
            else -> GameResult.DRAW
        }

    operator fun plus(input: Card): PlusResult = PlusResult(this.value + input.rank.value)

    operator fun plus(input: PlusResult): PlusResult = PlusResult(this.value + input.value)
}
