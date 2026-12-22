package lambda.task7

fun main() {
    val words = listOf("kotlin", "is", "fun", "and", "powerful", "language")

    val result = words
        .filter { it.length > 3 }
        .map { it.uppercase() }
        .groupBy { it.first() }

    println(result)
}
