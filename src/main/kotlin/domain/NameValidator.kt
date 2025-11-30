package domain

import constant.Constant
import constant.Message

object NameValidator {
    fun parseName(input: String): List<String> {
        val names =input.split(Constant.NAME_DELIMITER).toList()
        validateNameLength(names)
        return names
    }

    private fun validateNameLength(names: List<String>) =
        names.map { name ->
            require(name.length in Constant.PLAYER_NAME_RANGE) {
                Message.INCORRECT_PLAYER_NAME_LENGTH_MESSAGE
            }
        }
}