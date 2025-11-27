package domain

enum class GameResult(val value: String) {
    WINNER("승리"),
    DRAW("무승부"),
    LOSER("패배");
}
