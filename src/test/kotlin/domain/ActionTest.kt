package domain

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals

class ActionTest {
//   정상 케이스 5개

    @Test
    fun y를_매개변수로_받게_되면_정상적으로_생성이된다() {
        val actionHit = Action.from("y")
        assertEquals(Action.HIT, actionHit)
    }

    @Test
    fun n를_매개변수로_받게_되면_정상적으로_생성이된다() {
        val actionStand = Action.from("n")
        assertEquals(Action.STAND, actionStand)
    }

    @Test
    fun Y를_매개변수로_받게_되면_정상적으로_생성이된다() {
        val actionHit = Action.from("Y")
        assertEquals(Action.HIT, actionHit)
    }

    @Test
    fun N를_매개변수로_받게_되면_정상적으로_생성이된다() {
        val actionStand = Action.from("N")
        assertEquals(Action.STAND, actionStand)
    }

    @Test
    fun 공백이_존재해도_매개변수가_올바르면_정상적으로_생성이_된다() {
        val actionHit = Action.from(" Y ")
        assertEquals(Action.HIT, actionHit)
    }

    //  에러 케이스 9개
    @Test
    fun yes를_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val actionHit = Action.from("yes")
        }
    }

    @Test
    fun no를_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val actionStand = Action.from("no")
        }
    }

    @Test
    fun 공백을_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val action = Action.from(" ")
        }
    }
    @Test
    fun x를_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val actionStand = Action.from("x")
        }
    }

    @Test
    fun o를_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val actionStand = Action.from("o")
        }
    }


    @Test
    fun hit_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val action = Action.from("hit")
        }
    }

    @Test
    fun stand_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val action = Action.from("stand")
        }
    }

    @Test
    fun true를_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val action = Action.from("true")
        }
    }

    @Test
    fun 숫자1을_매개변수로_받게_되면_예외를_발생시킨다() {
        assertThrows<IllegalArgumentException> {
            val action = Action.from("1")
        }
    }

    // ========== 예외 메시지 검증 1개 ==========
    @Test
    fun IllegalArgumentException_발생시_올바른_메시지_포함() {
        val exception = assertThrows<IllegalArgumentException> {
            Action.from("invalid")
        }
        assertTrue(exception.message?.contains("옳지 않은 값입니다 : y/n 중에서 입력해주세요") ?: false)
    }

}