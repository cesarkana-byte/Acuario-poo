package acuario

fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()

    println("El color del tiburón es: ${tiburon.color}")
    tiburon.comer()

    println("El color del pez payaso es: ${pezPayaso.color}")
    pezPayaso.comer()
}

fun main() {
    crearPeces()
}