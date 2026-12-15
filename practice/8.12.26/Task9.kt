package task9

import java.util.Locale

data class Category(val id: Long, val title: String)

data class Product(
    val id: Long,
    val name: String,
    val price: Double,
    val category: Category?
)

class Catalog {
    private val products = mutableListOf<Product>()

    val size: Int
        get() = products.size

    fun add(p: Product) {
        products.add(p)
    }

    fun byCategory(category: Category): List<Product> = products.filter { it.category == category }

    fun averagePrice(): Double = if (products.isEmpty()) 0.0 else products.map { it.price }.average()

    fun cheapest(): Product? = products.minByOrNull { it.price }
}

fun money(value: Double): String = "%.2f".format(Locale.US, value)

fun main() {
    val drinks = Category(1, "Напитки")
    val kitchen = Category(2, "Посуда")

    val catalog = Catalog()
    println("Пустой каталог: средняя цена ${money(catalog.averagePrice())}, самый дешёвый: ${catalog.cheapest()}")

    catalog.add(Product(1, "Чай", 99.0, drinks))
    catalog.add(Product(2, "Кофе", 599.0, drinks))
    catalog.add(Product(3, "Чайник", 3500.0, kitchen))
    catalog.add(Product(4, "Подарочная карта", 802.0, null))

    println("Всего товаров: ${catalog.size}")
    println("В категории ${drinks.title}: ${catalog.byCategory(drinks).size}")
    println("Средняя цена: ${money(catalog.averagePrice())}")
    catalog.cheapest()?.let { println("Самый дешёвый: ${it.name} (${money(it.price)})") }
}
