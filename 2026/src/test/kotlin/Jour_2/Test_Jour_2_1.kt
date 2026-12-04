package Jour_2

import aventofcode.Jour_2.Jour_2_1
import aventofcode.ReadFile.ReadFile
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Test_Jour_2_1 {

    @Test
    fun test_1() {
        val oracle = 11
        val actual = Jour_2_1("src/test/kotlin/Jour_2/src/Jour_2_1/test_1.txt").full_distance()
        assertEquals(oracle, actual)

    }

    @Test
    fun test_2() {
        val oracle = 30
        val actual = Jour_2_1("src/test/kotlin/Jour_2/src/Jour_2_1/test_2.txt").full_distance()
        assertEquals(oracle, actual)

    }

    @Test
    fun test_3() {
        val oracle = 35
        val actual = Jour_2_1("src/test/kotlin/Jour_2/src/Jour_2_1/test_3.txt").full_distance()
        assertEquals(oracle, actual)

    }

}