package domain

enum class GameResult(val value: String) {
    WINNER("승리"),
    DRAW("무승부"),
    LOSER("패배");

    fun calculateBets(bettingMoney: BettingMoney): Int =
        when (this) {
            WINNER -> bettingMoney.win()
            DRAW -> bettingMoney.draw()
            LOSER -> bettingMoney.lose()
        }

}
