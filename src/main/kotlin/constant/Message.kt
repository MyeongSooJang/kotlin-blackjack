package constant

object Message {
    const val INPUT_VIEW_MESSAGE = "게임에 참여할 사람의 이름을 입력하세요.(쉼표 기준으로 분리)"
    const val BETTING_MONEY_VIEW_MESSAGE = "%s의 배팅 금액은?"
    const val HIT_VIEW_MESSAGE = "%s는 한장의 카드를 더 받겠습니까?(예는 y, 아니오는 n)"
    const val INVALID_BETTING_MONEY_ERROR_MESSAGE = "올바른 양의 정수값을 입력하세요"

    val INCORRECT_PLAYER_NAME_LENGTH_MESSAGE = "플레이어의 이름은 ${Constant.PLAYER_NAME_RANGE.first}에서 " +
            "${Constant.PLAYER_NAME_RANGE.last}까지 가능합니다"
    val INCORRECT_BETTING_MONEY_MESSAGE = "올바른 베팅금액을 입력해주세요(최소 금액 : ${Constant.BETTING_MONEY_MIN}원)"
    const val NO_SEARCH_PLAYER_MESSAGE = "해당하는 이름의 Player가 존재하지 않습니다"
    const val DEALER_DRAW_MESSAGE = "딜러는 16이하라 한장의 카드를 더 받았습니다."
}