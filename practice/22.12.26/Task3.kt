package lambda.task3

fun makeAccumulator(start: Int): (Int) -> Int {
    var sum = start
    return { value ->
        sum += value
        sum
    }
}

fun main() {
    val acc = makeAccumulator(10)
    println("acc(5)  = ${acc(5)}")
    println("acc(3)  = ${acc(3)}")
    println("acc(10) = ${acc(10)}")
}
