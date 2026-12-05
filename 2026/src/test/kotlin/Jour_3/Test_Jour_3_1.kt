package Jour_3

import aventofcode.Jour_3.Jour_3
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Test_Jour_3_1 {


    @Test
    fun arbre_1_1() {
        val oracle = 1
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_1/1.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_2() {
        val oracle = 1
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_1/2.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_3() {
        val oracle = 1
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_1/3.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_1_4() {
        val oracle = 1
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_1/4.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_2_1() {
        val oracle = 2
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_2/1.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_2_2() {
        val oracle = 2
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_2/2.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_2_3() {
        val oracle = 2
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_2/3.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_2_4() {
        val oracle = 2
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/Arbre_2/4.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_5() {
        val oracle = 5
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/arbre_5.txt").rep()
        assertEquals(oracle, actual)
    }

    @Test
    fun arbre_30() {
        val oracle = 30
        val actual = Jour_3("src/test/kotlin/Jour_3/src/Etape_1/arbre_30.txt").rep()
        assertEquals(oracle, actual)
    }
}