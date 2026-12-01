fun main() {
    var x = 5
    var y = 12
    println("До:    x=$x, y=$y")
    x = y.also { y = x }
    println("После: x=$x, y=$y")
}
