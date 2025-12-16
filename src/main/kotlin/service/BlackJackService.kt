package service

import constant.Constant
import constant.Message.NO_SEARCH_PLAYER_MESSAGE
import domain.*

class BlackJackService {
    fun createPlayers(
        names: List<String>,
        bets: List<BettingMoney>
    ): Players {
        val playerList = names.zip(bets) { name, bet -> Player(name, bet) }
        return Players(playerList)
    }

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
    ) = players.searchPlayer(name)
        ?: throw IllegalArgumentException(String.format(NO_SEARCH_PLAYER_MESSAGE, name))


    fun playerDraw(
        dealer: Dealer,
        player: Player
    ) {
        val newCard = dealer.drawCard()
        player.receiveCard(newCard)
    }

    fun checkBlackJack(player: Player): Boolean = player.checkBlackJack()

    fun checkBust(cardsResult: PlusResult): Boolean = cardsResult > Constant.BLACKJACK_NUMBER

    fun checkDealerResult(dealer: Dealer): Boolean = dealer.calculateHand() <= Constant.DEALER_HIT_NUMBER

    fun dealerDraw(dealer: Dealer) = dealer.receiveCard(dealer.drawCard())

    fun checkWinners(players: Players, dealer: Dealer): Map<Player, GameResult> = players.compareToDealer(dealer)

    fun calculateHand(player: Player) = player.calculateHand()

    fun calculateBets(gameResult: Map<Player, GameResult>): Map<Player, Int> =
        gameResult.map { (player, gameResult) ->
            player to gameResult.calculateBets(player.bettingMoney)
        }.toMap()

    fun calculateDealer(betResult: Map<Player, Int>): Int = -betResult.values.sum()
}