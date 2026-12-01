const val CURRENT_YEAR = 2024

fun yearsWord(n: Int): String {
    val lastTwo = n % 100
    val last = n % 10
    return when {
        lastTwo in 11..14 -> "лет"
        last == 1 -> "год"
        last in 2..4 -> "года"
        else -> "лет"
    }
}

fun main() {
    print("Имя: ")
    val name = readln().trim()
    if (name.isEmpty()) {
        println("Ошибка: имя обязательно")
        return
    }

    print("Год рождения: ")
    val year = readln().trim().toIntOrNull()
    if (year == null || year !in 1900..CURRENT_YEAR) {
        println("Ошибка: некорректный год")
        return
    }

    print("Город: ")
    val city = readln().trim()
    if (city.isEmpty()) {
        println("Ошибка: город обязателен")
        return
    }

    val age = CURRENT_YEAR - year
    println()
    println("=== АНКЕТА ===")
    println("Имя:     $name")
    println("Возраст: $age ${yearsWord(age)} ($year г.)")
    println("Город:   $city")
}
