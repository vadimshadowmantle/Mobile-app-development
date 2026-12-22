package lambda.task1

val isPositive: (Int) -> Boolean = { it > 0 }

fun main() {
    println("isPositive(5)  = ${isPositive(5)}")
    println("isPositive(0)  = ${isPositive(0)}")
    println("isPositive(-3) = ${isPositive(-3)}")
}
