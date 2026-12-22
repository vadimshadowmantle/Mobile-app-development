package task17

class Box<T>(var value: T) {
    fun get(): T = value

    fun set(v: T) {
        value = v
    }

    fun <R> map(f: (T) -> R): Box<R> = Box(f(value))
}

fun main() {
    val number = Box(5)
    println("Box(5).map { it * 2 }.get() → ${number.map { it * 2 }.get()}")

    val text = Box("Kotlin")
    println("Box(\"Kotlin\").get() → ${text.get()}")

    text.set("Java")
    println("После set(\"Java\") → ${text.get()}")
}
