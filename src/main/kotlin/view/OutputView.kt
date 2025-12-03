package view

import constant.Message
import domain.BettingMoney
import domain.Dealer
import domain.GameResult
import domain.Player
import domain.Players

class OutputView {

    fun showInitialCards(players: Players, dealer: Dealer) {
        println("딜러: " + dealer.showOneCard())
        players.playersResult().forEach { (key, value) ->
            println("$key : $value")
        }
    }

    fun showCards(player: Player) {
        println(player.name + " : " + player.showCards())
        println()
    }

    fun showFinalPlayerCards(player: Player) =
        println(player.name + " : " + player.showCards() + " - " + player.showPlusResult().value)


    fun showFinalDealer(dealer: Dealer) =
        println("딜러 : " + dealer.showAllCards() + " - " + dealer.showDealerPlusResult().value)


    fun showDealerDraw() {
        println()
        println(Message.DEALER_DRAW_MESSAGE)
    }

    fun showCardsExceptHidden(dealer: Dealer) {
        println("딜러 : " + dealer.showCardsExceptHidden())
        println()
    }

    fun showFinalPlayers(players: Players) =
        players.playersResult().forEach { (key, value) ->
            println(
                "$key : $value - " + players.searchPlayer(key)
                    ?.showPlusResult()?.value
            )
        }

    fun showBetResult(
        dealerBetResult: Int,
        betResult: Map<String, Int>
    ) {
        println()
        println("## 최종 수익")
        println("딜러: $dealerBetResult")
        betResult.forEach { (key, value) -> println("$key: $value") }
    }

}