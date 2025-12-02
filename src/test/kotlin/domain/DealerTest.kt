package domain

import io.kotest.matchers.shouldBe
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import kotlin.test.Test

class DealerTest {

    @Test
    fun 딜러는_정상적인_덱을_받아_정상적으로_생성이_된다() {
        val normalDeck = Deck()

        assertThatCode {
            Dealer(normalDeck)
        }.doesNotThrowAnyException()
    }

    @Test
    fun 정상적인_덱을_받지_못하면_예외를_발생시킨다() {
        val weirdDeck = Deck()
        weirdDeck.giveCard()

        assertThatThrownBy {
            Dealer(weirdDeck)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

//    @Test
//    fun 딜러는_카드를_2장씩_나누어_줄수_있다() {
//        val dealer = Dealer(Deck())
//        val cards = dealer.dealToPlayer()
//
//        assertThat(cards).hasSize(2)
//    }

//    @Test
//    fun 딜러는_자신에게_카드를_2장_줄수_있다() {
//        val dealer = Dealer(Deck())
//
//        dealer.cards.size shouldBe 0
//
//        dealer.dealToSelf()
//
//        dealer.cards.size shouldBe 2
//    }

    @Test
    fun 딜러는_자신이_받은_카드들의_합을_보여줄수있다() {
        val dealer = Dealer(Deck())
        val dealerCard = listOf(
            Card(shape = Shape.Heart, rank = Rank.SIX),
            Card(shape = Shape.Spades, rank = Rank.SIX)
        ).toMutableList()

        dealer.cards = dealerCard

        dealer.showDealerPlusResult().value shouldBe 12
    }

    @Test
    fun 딜러는_자신이_가진_카드들을_보여줄수_있다() {
        val dealer = Dealer(Deck())
        val dealerCard = listOf(
            Card(shape = Shape.Heart, rank = Rank.SIX),
            Card(shape = Shape.Spades, rank = Rank.SIX)
        ).toMutableList()

        dealer.cards = dealerCard

        val hasCards = dealer.showCards()
        hasCards.containsAll(dealerCard) shouldBe true
    }

//    @Test
//    fun 딜러는_플래이어들에게_카드를_한장씩_주기가_가능하다(){
//        val dealer = Dealer(Deck())
//        val player =  Player("명수")
//
//        player.dealInitialCards(dealer.dealToPlayer())
//        player.hit(dealer.hit())
//
//        player.showCards().size shouldBe 3
//    }

//    @Test
//    fun 딜러는_딜러에게_카드를_한장_주는_것이_가능하다(){
//        val dealer = Dealer(Deck())
//        dealer.dealToSelf()
//        dealer.receiveCard(dealer.hit())
//
//        dealer.showCards().size shouldBe 3
//    }
}