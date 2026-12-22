package lambda.task5

fun main() {
    val nums = listOf(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5)

    val result = nums
        .filter { it % 2 == 0 }
        .map { it * it }
        .sortedByDescending { it }
        .take(3)

    println(result)
}
