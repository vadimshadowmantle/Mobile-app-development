package task10

import java.util.Locale
import kotlin.math.PI
import kotlin.math.sqrt

sealed class Figure {
    abstract fun area(): Double
}

data class Circle(val radius: Double) : Figure() {
    override fun area(): Double = PI * radius * radius
}

data class Rectangle(val w: Double, val h: Double) : Figure() {
    override fun area(): Double = w * h
}

data class Triangle(val a: Double, val b: Double, val c: Double) : Figure() {
    init {
        require(a + b > c && a + c > b && b + c > a) { "Треугольник с такими сторонами не существует" }
    }

    override fun area(): Double {
        val p = (a + b + c) / 2
        return sqrt(p * (p - a) * (p - b) * (p - c))
    }
}

class FigureCollection {
    private val figures = mutableListOf<Figure>()

    val size: Int
        get() = figures.size

    fun add(f: Figure) {
        figures.add(f)
    }

    fun totalArea(): Double = figures.sumOf { it.area() }

    fun largest(): Figure? = figures.maxByOrNull { it.area() }
}

fun main() {
    val collection = FigureCollection()
    collection.add(Circle(5.0))
    collection.add(Circle(1.0))
    collection.add(Rectangle(4.0, 6.0))
    collection.add(Rectangle(2.0, 3.0))
    collection.add(Triangle(3.0, 4.0, 5.0))

    println("Фигур: ${collection.size}")
    println("Суммарная площадь: ${"%.2f".format(Locale.US, collection.totalArea())}")
    println("Самая большая: ${collection.largest()}")
}
