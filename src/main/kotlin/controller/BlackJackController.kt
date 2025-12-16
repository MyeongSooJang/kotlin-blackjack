package controller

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
        val bets = inputView.readBettingMoney(names)
        val players = service.createPlayers(names, bets)
        val dealer = service.createDealer()
        inputView.showStartMessage(names)

        service.shareInitialCards(players = players, dealer = dealer)
        outputView.showInitialCards(players = players, dealer = dealer)

        names.map { name ->
            val player = service.searchPlayerByName(players, name)
            val isBlackJack = service.checkBlackJack(player)
            if (!isBlackJack) {
                var action = inputView.readWantsToHit(player.name)
                while (PlayerAction.HIT == action) {
                    service.playerDraw(player = player, dealer = dealer)
                    outputView.showCards(player)

                    val plusResult = service.calculateHand(player)

                    if (service.checkBust(plusResult)) break

                    action = inputView.readWantsToHit(player.name)
                }
            }
        }






//
//                if (cardsResult.value == 21) break
//                action = inputView.readWantsToHit(player.name)
//            }
//        }
//        var dealerDrawCheck = service.checkDealerResult(dealer)
//
//        while (dealerDrawCheck) {
//            outputView.showDealerDraw();
//            service.dealerDraw(dealer)
//            outputView.showCardsExceptHidden(dealer)
//            dealerDrawCheck = service.checkDealerResult(dealer)
//        }
//        outputView.showFinalDealer(dealer)
//        outputView.showFinalPlayers(players)
//
//        val gameResult = service.checkWinners(players = players,dealer = dealer)
//        val betResult = service.calculateBets(gameResult, bets)
//        val dealerBetResult = service.calculateDealer(betResult)
//        outputView.showBetResult(dealerBetResult, betResult)
//    }

            }
        }
