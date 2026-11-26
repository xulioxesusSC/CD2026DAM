class Coche {
    var marca: String? = null
    var arrancado: Boolean = false

    fun arrancar() {
        arrancado = true
        println("El coche está arrancando.")
    }

    fun parar() {
        arrancado = false
        println("El coche está parando.")
    }
}