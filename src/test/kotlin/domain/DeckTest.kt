package domain

import io.kotest.matchers.collections.shouldBeIn
import io.kotest.matchers.shouldBe
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatCode
import org.junit.jupiter.api.Test

class DeckTest {

    @Test
    fun 정상적으로_덱이_생성이된다() {

        assertThatCode {
            Deck()
        }.doesNotThrowAnyException()
    }

    @Test
    fun 정상적으로_생성된_덱은_52장이다() {
        val deck = Deck()

        deck.size() shouldBe 52
    }

    @Test
    fun 댁에서_카드를_나눠주면_한장의_카드를_받는다() {
        val deck = Deck()
        val card = deck.giveCard()

        assertThat(card is Card).isTrue()
    }

    @Test
    fun 덱에서_카드_한장을_주면_덱의_카드_숫자가_51로_줄어든다() {
        val deck = Deck()
        val card = deck.giveCard()

        deck.size() shouldBe 51
    }

    @Test
    fun 댁에서_나온_카드는_52장의_카드중_한장이다() {
        val deck = Deck()
        val card = deck.giveCard()
        val newDeck = Deck()

        assertThat(newDeck.contain(card)).isTrue()
    }

    @Test
    fun 새로운_덱으로_리셋하면_다시_52장의_카드들로_이루어진_덱이_생긴다() {
        val deck = Deck()
        repeat(10) {
            deck.giveCard()
        }
        deck.size() shouldBe 42

        deck.resetDeck()

        deck.size() shouldBe 52
    }
}