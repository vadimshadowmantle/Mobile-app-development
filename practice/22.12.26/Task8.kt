package lambda.task8

fun <T> T.myAlso(block: (T) -> Unit): T {
    block(this)
    return this
}

fun main() {
    val result = "hello".myAlso { println("Длина: ${it.length}") }
    println(result)

    val numbers = mutableListOf(1, 2, 3)
        .myAlso { println("До: $it") }
        .myAlso { it.add(4) }
    println("После: $numbers")
}
