open class Animal(val name: String) {
    open fun sound(): String = "..."

    open val description: String
        get() = "Животное по имени $name"
}

class Dog(name: String) : Animal(name) {
    override fun sound(): String = "Гав"

    override val description: String
        get() = "Собака $name"
}

class Cat(name: String) : Animal(name) {
    override fun sound(): String = "Мяу"

    override val description: String
        get() = "Кошка $name"
}

fun main() {
    val animals: List<Animal> = listOf(
        Dog("Рекс"),
        Cat("Мурка"),
        Dog("Рыжик"),
        Cat("Сяма")
    )

    animals.forEach { animal ->
        println("${animal.name}: ${animal.sound()} — ${animal.description}")
    }
}
