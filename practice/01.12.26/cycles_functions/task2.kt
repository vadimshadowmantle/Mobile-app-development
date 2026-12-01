fun main() {
    for (i in 1..20) {
        if (i % 2 != 0) continue
        if (i % 3 == 0 || i % 5 == 0) print("$i ")
    }
    println()
}
