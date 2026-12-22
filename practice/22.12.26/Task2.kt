package lambda.task2

fun applyTwice(x: Int, f: (Int) -> Int): Int = f(f(x))

fun main() {
    println("applyTwice(3) { it * 2 } = ${applyTwice(3) { it * 2 }}")
    println("applyTwice(5) { it + 1 } = ${applyTwice(5) { it + 1 }}")
}
