package domain

enum class GameResult(val value: Int) {
    WINNER(1),
    DRAW(0),
    LOSER(-1)
}