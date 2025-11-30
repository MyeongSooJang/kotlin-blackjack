package controller

import domain.BettingMoneyParser
import service.BlackJackService
import view.InputView
import view.OutputView

class BlackJackController {
    private val service = BlackJackService()
    private val inputView = InputView()
    private val outputView = OutputView()

    fun run() {
        val names = inputView.readNames()
        val players = service.createPlayers(names)

        val moneyAmounts = BettingMoneyParser(view = inputView, names = names).parseBettingMoney()
        val playerBets = service.createBettingMoney(moneyAmounts)
        val dealer = service.createDealer()

        inputView.showStartMessage(names)
        service.shareInitialCards(players = players, dealer = dealer)

        outputView.showInitialCards(players = players, dealer = dealer)


    }
}