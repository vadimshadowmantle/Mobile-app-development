import java.util.Locale

const val WIDTH = 32

fun money(value: Double): String = "%.2f".format(Locale.US, value)

fun line(left: String, right: String, width: Int = WIDTH): String {
    val dots = width - left.length - right.length - 1
    return left + ".".repeat(maxOf(dots, 1)) + " " + right
}

fun main() {
    print("Название напитка: ")
    val rawName = readln().trim()
    if (rawName.isEmpty()) {
        println("Ошибка: название не может быть пустым")
        return
    }

    print("Цена за чашку: ")
    val price = readln().trim().replace(',', '.').toDoubleOrNull()
    if (price == null || price <= 0) {
        println("Ошибка: цена должна быть положительным числом")
        return
    }

    print("Количество чашек: ")
    val count = readln().trim().toIntOrNull()
    if (count == null || count <= 0) {
        println("Ошибка: количество должно быть целым положительным числом")
        return
    }

    print("Чаевые (%): ")
    val tipsPercent = readln().trim().toIntOrNull()
    if (tipsPercent == null || tipsPercent !in 0..30) {
        println("Ошибка: чаевые должны быть целым числом от 0 до 30")
        return
    }

    val name = if (rawName.length > 20) rawName.take(18) + ".." else rawName
    val sum = price * count
    val tips = sum * tipsPercent / 100
    val total = sum + tips
    val separator = "=".repeat(WIDTH)

    println()
    println(separator)
    println(line(name, money(sum)))
    println("Чашек: $count x ${money(price)}")
    println(line("Сумма: ", money(sum)))
    println(line("Чаевые ($tipsPercent%): ", money(tips)))
    println(separator)
    println(line("ИТОГО: ", money(total)))
    println(separator)
}
