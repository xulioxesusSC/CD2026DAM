import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class CocheTest {

    @Test
    fun testEstadoInicial() {
        val coche = Coche()

        assertNull(coche.marca)
        assertFalse(coche.arrancado)
    }

    @Test
    fun testMarca() {
        val coche = Coche()
        coche.marca = "Toyota"

        assertEquals("Toyota", coche.marca)
    }

    @Test
    fun testArrancar() {
        val coche = Coche()
        coche.arrancar()

        assertTrue(coche.arrancado)
    }

    @Test
    fun testParar() {
        val coche = Coche()
        coche.arrancar()
        coche.parar()

        assertFalse(coche.arrancado)
    }
}