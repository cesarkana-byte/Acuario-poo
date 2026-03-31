package transporte

// Clase abstracta
abstract class Vehiculo {
    abstract val nombre: String
}

// Interfaz
interface AccionVehiculo {
    fun mover()
}

// Clase Auto
class Auto : Vehiculo(), AccionVehiculo {
    override val nombre: String = "Auto"

    override fun mover() {
        println("El auto se desplaza por la carretera.")
    }
}

// Clase Bicicleta
class Bicicleta : Vehiculo(), AccionVehiculo {
    override val nombre: String = "Bicicleta"

    override fun mover() {
        println("La bicicleta avanza pedaleando.")
    }
}