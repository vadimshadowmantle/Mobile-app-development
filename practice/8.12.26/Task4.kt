package task4

import java.util.Locale
import kotlin.math.PI
import kotlin.math.sqrt

abstract class Shape {
    abstract fun area(): Double
    abstract fun perimeter(): Double

    fun info(): String =
        "${this::class.simpleName}: area=${"%.2f".format(Locale.US, area())}, perim=${"%.2f".format(Locale.US, perimeter())}"
}

class Circle(val radius: Double) : Shape() {
    init {
        require(radius > 0) { "Радиус должен быть больше нуля" }
    }

    override fun area(): Double = PI * radius * radius
    override fun perimeter(): Double = 2 * PI * radius
}

class Square(val side: Double) : Shape() {
    init {
        require(side > 0) { "Сторона должна быть больше нуля" }
    }

    override fun area(): Double = side * side
    override fun perimeter(): Double = 4 * side
}

class Triangle(val a: Double, val b: Double, val c: Double) : Shape() {
    init {
        require(a > 0 && b > 0 && c > 0) { "Стороны должны быть больше нуля" }
        require(a + b > c && a + c > b && b + c > a) { "Треугольник с такими сторонами не существует" }
    }

    override fun area(): Double {
        val p = perimeter() / 2
        return sqrt(p * (p - a) * (p - b) * (p - c))
    }

    override fun perimeter(): Double = a + b + c
}

fun main() {
    val shapes: List<Shape> = listOf(
        Circle(2.0),
        Square(3.0),
        Triangle(3.0, 4.0, 5.0)
    )

    shapes.forEach { println(it.info()) }
}
