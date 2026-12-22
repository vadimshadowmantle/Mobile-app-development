package task20

sealed class LibraryItem {
    abstract val title: String
}

data class Book(override val title: String, val author: String, val pages: Int) : LibraryItem()

data class Magazine(override val title: String, val issue: Int) : LibraryItem()

abstract class Person(val name: String) {
    abstract fun role(): String
}

class Reader(name: String) : Person(name) {
    override fun role(): String = "Читатель"
}

class Librarian(name: String) : Person(name) {
    override fun role(): String = "Библиотекарь"
}

class Library {
    private val items = mutableListOf<LibraryItem>()

    fun add(item: LibraryItem) {
        items.add(item)
    }

    fun count(): Int = items.size

    fun titles(): List<String> = items.map { it.title }

    fun find(predicate: (LibraryItem) -> Boolean): List<LibraryItem> = items.filter(predicate)
}

fun main() {
    val library = Library()
    library.add(Book("Мастер и Маргарита", "Михаил Булгаков", 480))
    library.add(Book("Война и мир", "Лев Толстой", 1300))
    library.add(Book("Преступление и наказание", "Фёдор Достоевский", 670))
    library.add(Magazine("Наука и жизнь", 5))
    library.add(Magazine("Вокруг света", 12))

    println("Всего: ${library.count()}")
    println("Названия: ${library.titles().map { "«$it»" }}")

    val found = library.find { it is Book && it.pages > 500 }
    println("Найдено по filter: ${found.size}")
    found.forEach { println(it) }

    val people = listOf(Reader("Анна"), Librarian("Иван"))
    people.forEach { println("${it.name} — ${it.role()}") }
}
