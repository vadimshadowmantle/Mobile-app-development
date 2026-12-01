fun add(a: Int, b: Int): Int {
    return a + b
}

fun sub(a: Int, b: Int): Int {
    return a - b
}

fun mul(a: Int, b: Int): Int {
    return a * b
}

fun div(a: Int, b: Int): Int? {
    return if (b == 0) null else a / b
}

fun main() {
    println("add(3, 4) = ${add(3, 4)}")
    println("sub(10, 3) = ${sub(10, 3)}")
    println("mul(6, 7) = ${mul(6, 7)}")
    println("div(10, 2) = ${div(10, 2)}")
    println("div(10, 0) = ${div(10, 0)}")
}
