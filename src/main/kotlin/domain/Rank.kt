package domain

enum class Rank(
    var value: Int,
    val korean: String
) {
    TWO(2,"2"),
    THREE(3,"3"),
    FOUR(4,"4"),
    FIVE(5,"5"),
    SIX(6,"6"),
    SEVEN(7,"7"),
    EIGHT(8,"8"),
    NINE(9,"9"),
    TEN(10,"10"),
    JACK(10,"J"),
    QUEEN(10,"Q"),
    KING(10,"K"),
    ACE(1,"A");

    operator fun plus(rank: Rank): Int = value + rank.value
    operator fun plus(number: Int): Int = value + number

    fun changeAceValue() {
        ACE.value = 11
    }
}
