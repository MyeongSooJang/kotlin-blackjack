package domain

enum class PlayerAction(val value: String) {
    HIT("y"),
    STAND("n");

    companion object {
        fun from(value: String): PlayerAction {
            return entries.find { it.value == value }
                ?: throw IllegalArgumentException("옳지 않은 값입니다 : y/n 중에서 입력해주세요")
        }
    }
}