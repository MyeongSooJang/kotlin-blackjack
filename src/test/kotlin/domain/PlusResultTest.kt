package domain

import io.kotest.matchers.shouldBe
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class PlusResultTest {
    @Test
    fun 정상적인_양의_정수가_들어오면_합한_결과가_생성이_된다() {
        val input = 15

        assertThatCode {
            PlusResult(input)
        }.doesNotThrowAnyException()
    }

    @Test
    fun 정상적인_카드들의_합이_들어오면_합한_결과가_생성이_된다() {
        val heart5 = Card(shape = Shape.Heart, rank = Rank.FIVE)
        val spades6 = Card(shape = Shape.Spades, rank = Rank.SIX)
        val result = heart5 + spades6

        assertThatCode{result is  PlusResult} shouldBe true
        result.value shouldBe 11
    }

    @Test
    fun 정수_21을_초과한_숫자가_들어오면_예외를_발생시킨다() {
        val input = 22

        assertThatThrownBy {
            PlusResult(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 숫자_0이하의_숫자가_들어오면_예외를_발생시킨다() {
        val input = 0

        assertThatThrownBy {
            PlusResult(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 음수가_들어오면_예외를_발생시킨다() {
        val input = -1

        assertThatThrownBy {
            PlusResult(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 딜러와_숫자_총합을_비교해_적으면_LOSER를_반환한다() {
        val playerPlusResult = PlusResult(10)
        val dealerPlusResult = PlusResult(11)

        val result = playerPlusResult.compareToDealer(dealerPlusResult)
        result shouldBe GameResult.LOSER
    }

    @Test
    fun 딜러와_숫자_총합을_비교해_동일하면_DRAW를_반환한다() {
        val playerPlusResult = PlusResult(10)
        val dealerPlusResult = PlusResult(10)

        val result = playerPlusResult.compareToDealer(dealerPlusResult)
        result shouldBe GameResult.DRAW
    }

    @Test
    fun 딜러와_숫자_총합을_비교해_크면_WINNER를_반환한다() {
        val playerPlusResult = PlusResult(12)
        val dealerPlusResult = PlusResult(11)

        val result = playerPlusResult.compareToDealer(dealerPlusResult)
        result shouldBe GameResult.WINNER
    }

    @Test
    fun 합산결과와_카드를_더하면_카드의_숫자를_더한_합한_결과값이_나온다() {
        val playerPlusResult = PlusResult(10)
        val spadesJCard = Card(shape = Shape.Spades, rank = Rank.JACK)
        val result = playerPlusResult + spadesJCard

        playerPlusResult.value shouldBe 10
        spadesJCard.rank.value shouldBe 10
        result.value shouldBe 20
    }

    @Test
    fun 합산결과와_카드를_더했을때_21을_넘으면_예외를_발생시킨다() {
        val playerPlusResult = PlusResult(15)
        val spadesJCard = Card(shape = Shape.Spades, rank = Rank.JACK)

        playerPlusResult.value shouldBe 15
        spadesJCard.rank.value shouldBe 10

        assertThatThrownBy {
            playerPlusResult + spadesJCard
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 합산결과와_합산결과를_더하면_카드의_숫자를_더한_합한_결과값이_나온다() {
        val playerPlusResult = PlusResult(10)
        val cardPlusResult = PlusResult(11)
        val result = playerPlusResult + cardPlusResult

        playerPlusResult.value shouldBe 10
        cardPlusResult.value shouldBe 11
        result.value shouldBe 21
    }

    @Test
    fun 합산결과와_합산결과를_더했을때_21을_넘으면_예외를_발생시킨다() {
        val playerPlusResult = PlusResult(11)
        val cardPlusResult = PlusResult(11)

        playerPlusResult.value shouldBe 11
        cardPlusResult.value shouldBe 11

        assertThatThrownBy {
            playerPlusResult + cardPlusResult
        }.isInstanceOf(IllegalArgumentException::class.java)
    }
}
