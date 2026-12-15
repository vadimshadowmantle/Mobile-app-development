package task5

data class Product(
    val id: Long,
    val name: String,
    val price: Double
)

fun main() {
    val p1 = Product(1, "Кофе", 599.0)
    val p2 = Product(1, "Кофе", 599.0)
    val p3 = p1.copy(price = 699.0)

    println("p1 == p2     → ${p1 == p2}")
    println("p1 == p3     → ${p1 == p3}")
    println("копия        → $p3")

    val (id, name, price) = p1
    println("unpack       → id=$id, name=$name, price=$price")
}
