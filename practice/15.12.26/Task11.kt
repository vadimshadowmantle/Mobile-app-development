import java.util.Locale
import kotlin.math.PI

interface Shape {
    fun area(): Double

    fun describe(): String = "Фигура: ${"%.2f".format(Locale.US, area())}"
}

interface Named {
    val name: String
}

class Circle(val radius: Double) : Shape, Named {
    override val name: String = "Круг"

    override fun area(): Double = PI * radius * radius
}

fun main() {
    val circle = Circle(2.0)

    println("name = ${circle.name}")
    println("area = ${"%.2f".format(Locale.US, circle.area())}")
    println("describe = ${circle.describe()}")
}
