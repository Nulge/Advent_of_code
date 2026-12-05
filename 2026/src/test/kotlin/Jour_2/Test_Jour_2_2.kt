package Jour_2

import aventofcode.Jour_2.Jour_2_2
import kotlin.test.Test
import kotlin.test.assertEquals

class Test_Jour_2_2 {

    @Test
    fun test_1() {
        val oracle = 33
        val actual = Jour_2_2("src/test/kotlin/Jour_2/src/Jour_2_2/1.txt").rep()
        assertEquals( oracle, actual)
    }

    @Test
    fun test_2() {
        val oracle = 55
        val actual = Jour_2_2("src/test/kotlin/Jour_2/src/Jour_2_2/2.txt").rep()
        assertEquals( oracle, actual)
    }

    @Test
    fun test_3() {
        val oracle = 103
        val actual = Jour_2_2("src/test/kotlin/Jour_2/src/Jour_2_2/3.txt").rep()
        assertEquals( oracle, actual)
    }
}