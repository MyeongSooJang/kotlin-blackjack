package domain

import constant.Constant.NAME_DELIMITER

class Parser {
    fun parseName(input: String): List<String> = input.split(NAME_DELIMITER).toList()
}