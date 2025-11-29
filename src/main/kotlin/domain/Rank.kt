package domain

enum class Rank(var value: Int) {
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    JACK(10),
    QUEEN(10),
    KING(10),
    ACE(1);

    operator fun plus(rank: Rank): Int = value + rank.value
    operator fun plus(number: Int): Int = value + number

    fun changeAceValue() {
        ACE.value = 11
    }
}
