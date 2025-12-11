package service

import constant.Constant
import constant.Message.NO_SEARCH_PLAYER_MESSAGE
import domain.BettingMoney
import domain.Dealer
import domain.Deck
import domain.GameResult
import domain.Player
import domain.Players
import domain.PlusResult
import view.InputView

class BlackJackService {
    private val view = InputView()

    fun createBettingMoney(
        players: Players,
        betting: List<Int>
    ): List<BettingMoney> =
        players.names().zip(betting)
            .map { (name, amount) -> BettingMoney(name, amount) }

    fun createPlayers(names: List<String>,
                      bets: List<BettingMoney>)
    : Players {
        val playerList = names.zip(bets){name, bet -> Player(name,bet)}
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
    ) =
        players.searchPlayer(name)
            ?: throw IllegalArgumentException(String.format(NO_SEARCH_PLAYER_MESSAGE, name))


    fun continuePlayerDrawTurn(
        dealer: Dealer,
        player: Player
    ): PlusResult {
        player.receiveCard(dealer.drawCard())
        return player.showPlusResult()
    }

    fun checkBust(cardsResult: PlusResult): Boolean =
        cardsResult > Constant.BLACKJACK_BUST_NUMBER

    fun checkDealerResult(dealer: Dealer): Boolean = dealer.showDealerPlusResult() <= Constant.DEALER_HIT_NUMBER

    fun dealerDraw(dealer: Dealer) = dealer.receiveCard(dealer.drawCard())

    fun checkWinners(players: Players, dealer: Dealer): Map<String, GameResult> = players.compareToDealer(dealer)

    fun calculateBets(
        gameResult: Map<String, GameResult>,
        playerBets: List<BettingMoney>
    ): Map<String, Int> =
        gameResult.mapValues { (name, result) ->
            playerBets
                .filter { it.name == name }
                .sumOf { result.calculateBets(it) }
        }

    fun calculateDealer(betResult: Map<String, Int>) =
        betResult.values.sum()


}