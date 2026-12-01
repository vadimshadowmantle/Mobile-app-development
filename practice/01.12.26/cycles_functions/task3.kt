fun digitSum(n: Int): Int {
    var x = Math.abs(n)
    var sum = 0
    while (x > 0) {
        sum += x % 10
        x /= 10
    }
    return sum
}

fun main() {
    for (n in listOf(12345, -9001, 0)) {
        println("digitSum($n) = ${digitSum(n)}")
    }
}
