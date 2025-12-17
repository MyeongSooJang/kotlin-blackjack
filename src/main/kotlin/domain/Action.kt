package domain

enum class Action(val value: String) {
    HIT("y"),
    STAND("n");

    companion object {
        fun from(value: String): Action {
            return entries.find { it.value == value.trim().lowercase() }
                ?: throw IllegalArgumentException("옳지 않은 값입니다 : y/n 중에서 입력해주세요")
        }
    }
}