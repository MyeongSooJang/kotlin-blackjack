package controller

import domain.BettingMoneyParser
import domain.PlayerAction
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
        val playerBets = service.createBettingMoney(players, moneyAmounts)
        val dealer = service.createDealer()

        inputView.showStartMessage(names)
        service.shareInitialCards(players = players, dealer = dealer)
        outputView.showInitialCards(players = players, dealer = dealer)

        names.map { name ->
            val player = service.searchPlayerByName(players, name)
            var action = inputView.readWantsToHit(player.name)
            while (PlayerAction.HIT == action) {
                val cardsResult =
                    service.continuePlayerDrawTurn(player = player, dealer = dealer)

                outputView.showCards(player)

                if (service.checkBust(cardsResult)) break
                if (cardsResult.value == 21) break
                action = inputView.readWantsToHit(player.name)
            }
        }
        var dealerDrawCheck = service.checkDealerResult(dealer)

        while (dealerDrawCheck) {
            outputView.showDealerDraw();
            service.dealerDraw(dealer)
            outputView.showCardsExceptHidden(dealer)
            dealerDrawCheck = service.checkDealerResult(dealer)
        }
        outputView.showFinalDealer(dealer)
        outputView.showFinalPlayers(players)

        val gameResult = service.checkWinners(players = players,dealer = dealer)
        val betResult = service.calculateBets(gameResult, playerBets)
        val dealerBetResult = service.calculateDealer(betResult)
        outputView.showBetResult(dealerBetResult, betResult)
    }

}