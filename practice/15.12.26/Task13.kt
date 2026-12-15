interface A {
    fun hello(): String = "A"
}

interface B {
    fun hello(): String = "B"
}

class C : A, B {
    override fun hello(): String = super<A>.hello() + " + " + super<B>.hello()
}

fun main() {
    println("C().hello() → ${C().hello()}")
}
