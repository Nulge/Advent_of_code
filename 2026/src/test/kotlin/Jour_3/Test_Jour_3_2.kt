package Jour_3

import aventofcode.Jour_3.Jour_3
import aventofcode.Jour_3.Jour_3_2
import kotlin.test.Test
import kotlin.test.assertEquals

class Test_Jour_3_2 {

    @Test
    fun arbre_1_1() {
        val oracle = 1
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_1/1.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_2() {
        val oracle = 1
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_1/2.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_3() {
        val oracle = 1
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_1/3.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_4() {
        val oracle = 1
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_1/4.txt").rep()
        assertEquals(oracle, actual)
    }


    @Test
    fun arbre_6_1() {
        val oracle = 6
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_6/1.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_6_2() {
        val oracle = 6
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/Arbre_6/2.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_5() {
        val oracle = 5
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/arbre_5.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_196() {
        val oracle = 196
        val actual = Jour_3_2("src/test/kotlin/Jour_3/src/Etape_2/arbre_196.txt").rep()
        assertEquals(oracle, actual)
    }
}