package lambda.task6

fun firstMultipleOf(list: List<Int>, divisor: Int): Int? {
    list.forEach { n ->
        if (n % divisor == 0) return n
    }
    return null
}

fun main() {
    println(firstMultipleOf(listOf(5, 7, 12, 15), 3))
    println(firstMultipleOf(listOf(5, 7), 3))
}
