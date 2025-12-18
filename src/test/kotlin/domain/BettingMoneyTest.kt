package domain

import constant.Constant
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test

class BettingMoneyTest {
    @Test
    fun 배팅금액이_정상적으로_생성이_된다() {
        val money = 2000;
        assertDoesNotThrow {
            BettingMoney(money)
        }
    }

    @Test
    fun 배팅금액이_최소금액_1000이상이면_정상적으로_생성이_된다() {
        val money = Constant.BETTING_MONEY_MIN;
        assertDoesNotThrow {
            BettingMoney(money)
        }
    }

    @Test
    fun 배팅금액이_최소금액_1000보다_작으면_예외를_발생시킨다() {
        val money = 999;
        assertThrows<IllegalArgumentException> {
            BettingMoney(money)
        }
    }

    @Test
    fun 배팅금액이_0이면_예외를_발생시킨다() {
        val money = -1000;
        assertThrows<IllegalArgumentException> {
            BettingMoney(money)
        }
    }

    @Test
    fun 배팅금액이_음수이면_예외를_발생시킨다() {
        val money = -1000;
        assertThrows<IllegalArgumentException> {
            BettingMoney(money)
        }
    }

    @Test
    fun 배팅금액과_정수를_더하게_되면_값을_더한_값이_반환된다() {
        val bettingMoney = BettingMoney(Constant.BETTING_MONEY_MIN);
        val money = 1000;

        assertEquals(bettingMoney + money, 2000)
    }

    @Test
    fun 배팅금액과_배팅금액을_더하게_되면_값을_더한_정수형이_반횐된다() {
        val bettingMoney = BettingMoney(7000);
        val bettingMoney2 = BettingMoney(3000);

        assertEquals(bettingMoney + bettingMoney2, 10000)
    }

    @Test
    fun 배팅금액과_정수를_빼게_되면_값을_뺀_값이_반환된다() {
        val bettingMoney = BettingMoney(6000);
        val money = 1000;

        assertEquals(bettingMoney - money, 5000)
    }

    @Test
    fun 블랙잭을_달성하게_되면_배팅금액의_150퍼센트를_수익금으로_얻게_된다() {
        val bettingMoney = BettingMoney(6000);
        val blackJackPrize = bettingMoney.blackJackPrize();

        assertEquals(blackJackPrize, 9000)
    }

    @Test
    fun 딜러에게_승리하게_되면_배팅금액의_100퍼센트를_수익금으로_얻게_된다() {
        val bettingMoney = BettingMoney(6000);
        val winPrize = bettingMoney.winPrize();

        assertEquals(winPrize, 6000)
    }

    @Test
    fun 딜러와_무승부하게_되면_배팅금액의_수익금은_없다() {
        val bettingMoney = BettingMoney(6000);
        val drawPrize = bettingMoney.drawPrize();

        assertEquals(drawPrize, 0)
    }

    @Test
    fun 딜러에게_패배하게_되면_배팅금액의_마이너스_100퍼센트를_손해를_보게_된다() {
        val bettingMoney = BettingMoney(6000);
        val losePrize = bettingMoney.losePrize();

        assertEquals(losePrize, -6000)
    }

}