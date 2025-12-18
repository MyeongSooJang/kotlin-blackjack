package domain

enum class GameResult(val value: String) {
    BLACKJACK("블랙잭"),
    WINNER("승리"),
    DRAW("무승부"),
    LOSER("패배");

    fun calculateBets(bettingMoney: BettingMoney): Int =
        when (this) {
            BLACKJACK -> bettingMoney.blackJackPrize()
            WINNER -> bettingMoney.winPrize()
            DRAW -> bettingMoney.drawPrize()
            LOSER -> bettingMoney.losePrize()
        }
}
