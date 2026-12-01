import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CalculadoraTest {

    private val calculadora = Calculadora()

    @Test
    fun resultadoInicial() {
        assertEquals(0, calculadora.ultimoResultado)
    }

    @Test
    fun sumarDousEnteiros() {
        assertEquals(8, calculadora.sumar(3, 5))
        assertEquals(8, calculadora.ultimoResultado)
    }

    @Test
    fun sumarTresEnteiros() {
        assertEquals(10, calculadora.sumar(3, 5, 2))
        assertEquals(10, calculadora.ultimoResultado)
    }

    @Test
    fun sumarDousDecimais() {
        assertEquals(6.2, calculadora.sumar(2.5, 3.7), 0.001)
        assertEquals(6.2, calculadora.ultimoResultado.toDouble(), 0.001)
    }

    @Test
    fun actualizarUltimoResultado() {
        calculadora.sumar(3, 5)
        calculadora.sumar(10, 20)

        assertEquals(30, calculadora.ultimoResultado)
    }
}