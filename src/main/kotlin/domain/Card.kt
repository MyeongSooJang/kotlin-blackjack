package domain

data class Card(
    val shape: Shape,
    val rank: Rank
) {
    operator fun plus(other: Card): PlusResult = PlusResult(other.rank.value + this.rank.value)

    override fun toString(): String {
        return "${rank.korean}${shape.value}"
    }
}
