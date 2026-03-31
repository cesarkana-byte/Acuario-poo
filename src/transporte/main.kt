package transporte

fun crearVehiculos() {
    val auto = Auto()
    val bicicleta = Bicicleta()

    println("Nombre del vehículo: ${auto.nombre}")
    auto.mover()

    println("Nombre del vehículo: ${bicicleta.nombre}")
    bicicleta.mover()
}

fun main() {
    println("=== SISTEMA DE VEHÍCULOS ===")
    crearVehiculos()
}