import kotlin.math.sqrt

fun main() {
    val punto1 = Punto()                 //Creo un punto con el constructor por defecto (0.0,0.0)
    println(punto1)

    val punto2 = Punto(2.0, 1.0)	
    println(punto2)
    
    // Devuelvo un punto movido a otra coordenada
    val punto2Movido = punto2.mover(1.0, 1.0)
    println("punto2Movido = $punto2Movido")
	
    //Genero la distancia entre el punto1 y el punto2
    println("Distancia entre punto1 y punto2Movido: ${punto1.distancia(punto2Movido)}")

    val punto3 = Punto(3.0, 1.0)
    //Sumo los puntos 3 y 2 y los almaceno en el punto4
    val punto4 = punto3.sumarPuntos(punto2Movido)
    //Resto los puntos 3 y 2 y los almaceno en el punto4
    val punto5 = punto3.restarPuntos(punto2Movido)
    println("punto4 = $punto4")
    println("punto5 = $punto5")
    
	//Verifico si punto6 es igual a punto1
    val punto6 = Punto(0.0,0.0)
    println("$punto6 es igual a $punto1 ? ${punto6 == punto1}")
}

class Punto(var x: Double = 0.0, var y: Double = 0.0) {

    // Devuelvo un nuevo Punto movido
    fun mover(dx: Double, dy: Double) = Punto(x + dx, y + dy)

    // Distancia a otro punto
    fun distancia(otro: Punto): Double {
        val dx = x - otro.x
        val dy = y - otro.y
        return sqrt(dx * dx + dy * dy)
    }

    // Suma de puntos
    fun sumarPuntos(otro: Punto) = Punto(x + otro.x, y + otro.y)

    // Resta de puntos
    fun restarPuntos(otro: Punto) = Punto(x - otro.x, y - otro.y)

    // Comparación por método equals
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Punto) return false
        return x == other.x && y == other.y
    }

    override fun hashCode(): Int = 31 * x.hashCode() + y.hashCode()

    override fun toString(): String = "Punto(x=$x, y=$y)"
}
