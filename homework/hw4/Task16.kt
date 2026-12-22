package task16

class Outer(val x: Int) {
    class Nested {
        fun hello(): String = "Nested"
    }

    inner class Inner {
        fun getX(): Int = x
    }
}

fun main() {
    val nested = Outer.Nested()
    println(nested.hello())

    val inner = Outer(42).Inner()
    println(inner.getX())
}
