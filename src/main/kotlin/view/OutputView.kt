package view

import constant.Message
import domain.Dealer
import domain.Player
import domain.Players

class OutputView {

    fun showInitialCards(players: Players, dealer: Dealer) {
        println("딜러: " + dealer.showOneCard())
        players.playersResult().forEach { (key, value) ->
            println("$key : $value")
        }
    }

    fun showFinalPlayerCards(player: Player) =
        println(player.name + " : " + player.showCards() + " - " + player.showPlusResult().value)


    fun showFinalDealer(dealer: Dealer) =
        println("딜러 : " + dealer.showAllCards() + " - " + dealer.showDealerPlusResult().value)


    fun showDealerDraw() =
        println(Message.DEALER_DRAW_MESSAGE)


    fun showCardsExceptHidden(dealer: Dealer) =
        println("딜러 : " + dealer.showCardsExceptHidden())


    fun showFinalPlayers(players: Players) =
        players.playersResult().forEach { (key, value) -> println("$key : $value") }

}