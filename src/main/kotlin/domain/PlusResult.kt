package domain

data class PlusResult(var value: Int) {
    init {
        require(value > 0) {
            "Value must be positive"
        }
    }

    companion object {
        private fun calculateValue(cards: MutableList<Card>): Int {
            var sum = cards.sumOf { it.rank.value }
            val aceCount = cards.count { it.rank == Rank.ACE }

            var acesToChange = aceCount
            while (sum > 21 && acesToChange > 0) {
                sum -= 10
                acesToChange--
            }
            return sum
        }
    }

    constructor(cards: MutableList<Card>) : this(calculateValue(cards))

    fun compareToDealer(dealerResult: PlusResult): GameResult =
        when {
            value < dealerResult.value -> GameResult.LOSER
            value > dealerResult.value -> GameResult.WINNER
            else -> GameResult.DRAW
        }

    fun checkBlackJack(cards: MutableList<Card>): Boolean = calculateValue(cards) == 21


    operator fun plus(input: Card): PlusResult = PlusResult(this.value + input.rank.value)
    operator fun plus(input: PlusResult): PlusResult = PlusResult(this.value + input.value)
    operator fun compareTo(input: Int) = value.compareTo(input)
}
