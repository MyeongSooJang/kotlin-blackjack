package domain

import io.kotest.matchers.shouldBe
import org.assertj.core.api.Assertions.assertThatCode
import kotlin.test.Test

class CardTest {

    @Test
    fun 카드는_정상적인_Shape와_Rank들로_정상적으로_생성이_된다() {
        val shape = Shape.Heart
        val rank = Rank.SIX

        assertThatCode {
            Card(shape, rank)
        }.doesNotThrowAnyException()
    }

    @Test
    fun 카드객체끼리_더하기가_가능하다() {
        val card1 = Card(Shape.Spades, Rank.TWO)
        val card2 = Card(Shape.Spades, Rank.THREE)

        val result = card1 + card2

        result.value shouldBe 5
    }
}