package domain

import io.kotest.matchers.shouldBe
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class BettingMoneyTest {
    @Test
    fun 정상적인_정수값을_입력하면_배팅금액이_생성이된다() {
        val input = 10000

        assertThatCode {
            BettingMoney(input)
        }.doesNotThrowAnyException()
    }

    @Test
    fun 배팅_최소_금액보다_적게_입력하면_예외를_발생시킨다() {
        val input = 100

        assertThatThrownBy {
            BettingMoney(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 배팅_금액이_음수인_경우_예외를_발생시킨다() {
        val input = -1000

        assertThatThrownBy {
            BettingMoney(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 배팅_금액이_0인_경우_예외를_발생시킨다() {
        val input = 0

        assertThatThrownBy {
            BettingMoney(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    // 경계값 테스트
    @Test
    fun 배팅_금액이_1000인_경우_정상적으로_생성이된다() {
        val input = 1000

        assertThatCode {
            BettingMoney(input)
        }.doesNotThrowAnyException()
    }

    @Test
    fun 배팅_금액이_999인_경우_예외를_발생시킨다() {
        val input = 999

        assertThatThrownBy {
            BettingMoney(input)
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun 배팅금액에다가_더하기가_가능하다() {
        val bettingMoney1 = BettingMoney(9000)
        val number = 1000

        val result = bettingMoney1 + number
        result.amount shouldBe 10000
    }

    @Test
    fun 배팅금액과_양의정수_곱하기가_가능하다() {
        val bettingMoney1 = BettingMoney(9000)
        val number = 3

        val result = bettingMoney1 * number
        result.amount shouldBe 27000
    }
}
