class Calculadora {

    var ultimoResultado: Number = 0
        private set

    fun sumar(a: Int, b: Int): Int {
        val resultado = a + b
        ultimoResultado = resultado
        return resultado
    }

    fun sumar(a: Int, b: Int, c: Int): Int {
        val resultado = a + b + c
        ultimoResultado = resultado
        return resultado
    }

    fun sumar(a: Double, b: Double): Double {
        val resultado = a + b
        ultimoResultado = resultado
        return resultado
    }

    fun main() {
        val calculadora = Calculadora()

        calculadora.sumar(3, 5)
        println(calculadora.ultimoResultado) // 8

        calculadora.sumar(3, 5, 2)
        println(calculadora.ultimoResultado) // 10

        calculadora.sumar(2.5, 3.7)
        println(calculadora.ultimoResultado) // 6.2
    }
}