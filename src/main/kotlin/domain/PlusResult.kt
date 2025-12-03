package domain

data class PlusResult(var value: Int) {
    init {
        require(value > 0) {
            "Value must be positive"
        }
    }

    companion object {

    }

    constructor(cards: MutableList<Card>) : this( cards.sumOf { it.rank.value }) {}

    fun compareToDealer(dealerResult: PlusResult): GameResult =
        when {
            value < dealerResult.value -> GameResult.LOSER
            value > dealerResult.value -> GameResult.WINNER
            else -> GameResult.DRAW
        }

    operator fun plus(input: Card): PlusResult = PlusResult(this.value + input.rank.value)
    operator fun plus(input: PlusResult): PlusResult = PlusResult(this.value + input.value)
    operator fun compareTo(input: Int) = value.compareTo(input)
}
