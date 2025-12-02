package service

import constant.Message.NO_SEARCH_PLAYER_MESSAGE
import domain.BettingMoney
import domain.Dealer
import domain.Deck
import domain.Player
import domain.PlayerAction
import domain.Players
import view.InputView

class BlackJackService {
    private val view = InputView()

    fun createBettingMoney(bettings: List<Int>): List<BettingMoney> =
        bettings.map { money ->
            BettingMoney(money)
        }.toList()

    fun createPlayers(names: List<String>): Players =
        Players(names.map { name -> Player(name) }.toList())

    fun createDealer(): Dealer {
        val newDeck = Deck()
        return Dealer(newDeck)
    }

    fun shareInitialCards(
        players: Players,
        dealer: Dealer
    ) {
        repeat(2) {
            val cards = dealer.drawCards(players.size())
            players.dealCard(cards)
            dealer.dealToSelf()
        }
    }

    fun searchPlayerByName(
        players: Players,
        name: String
    ) =
        players.searchPlayer(name)
            ?: throw IllegalArgumentException(String.format(NO_SEARCH_PLAYER_MESSAGE, name))


    fun continueDrawTurn(
        dealer: Dealer,
        player: Player
    ) = player.receiveCard(dealer.drawCard())
}