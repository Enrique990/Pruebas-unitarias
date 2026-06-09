package ni.edu.uam.pruebasunitarias

class Calculadora {
    fun sumar(a: Int, b: Int): Int = a + b
    fun restar(a: Int, b: Int): Int = a - b
    fun multiplicar(a: Int, b: Int): Int = a * b
    fun dividir(a: Int, b: Int): Double {
        if (b == 0) return 0.0
        return a.toDouble() / b.toDouble()
    }
}
