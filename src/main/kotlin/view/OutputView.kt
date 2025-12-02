package view

import domain.Dealer
import domain.Player
import domain.Players

class OutputView {

    fun showInitialCards(players: Players, dealer: Dealer) {
        println("딜러: " + dealer.showOneCard())
        players.initialCardsResult().forEach { (key, value) ->
            println("$key : $value")
        }
    }

    fun showFinalPlayerCards(player: Player) {
        println(player.name + " : " + player.showCards())
    }

    fun showFinalDealer(dealer: Dealer){
        println("딜러 : " + dealer.showCards())
    }
}