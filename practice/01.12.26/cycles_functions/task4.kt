fun isPrime(n: Int): Boolean {
    if (n < 2) return false
    var d = 2
    while (true) {
        if (d * d > n) break
        if (n % d == 0) return false
        d++
    }
    return true
}

fun main() {
    for (n in listOf(1, 2, 17, 18, 97)) {
        println("isPrime($n) = ${isPrime(n)}")
    }
}
