package ni.edu.uam.pruebasunitarias

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {
    private val calculadora = Calculadora()

    @Test
    fun pruebaSumar() {
        assertEquals(5, calculadora.sumar(2, 3))
    }

    @Test
    fun pruebaRestar() {
        assertEquals(-1, calculadora.restar(2, 3))
    }

    @Test
    fun pruebaMultiplicar() {
        assertEquals(6, calculadora.multiplicar(2, 3))
    }

    @Test
    fun pruebaDividir() {
        assertEquals(2.0, calculadora.dividir(4, 2), 0.001)
    }

    @Test
    fun pruebaDividirPorCero() {
        assertEquals(0.0, calculadora.dividir(4, 0), 0.001)
    }
}
