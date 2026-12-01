import java.util.Locale

fun readDouble(prompt: String): Double? {
    print(prompt)
    return readln().trim().replace(',', '.').toDoubleOrNull()
}

fun main() {
    val distance = readDouble("Расстояние (км): ")
    val consumption = readDouble("Расход (л на 100 км): ")
    val price = readDouble("Цена литра (₽): ")
    if (distance == null || consumption == null || price == null || distance <= 0 || consumption <= 0 || price <= 0) {
        println("Ошибка: введите положительные числа")
        return
    }
    val liters = distance * consumption / 100
    val cost = liters * price
    val costPerKm = cost / distance
    println()
    println("Потребуется: ${"%.2f".format(Locale.US, liters)} л")
    println("Стоимость:   ${"%.2f".format(Locale.US, cost)} ₽")
    println("За 1 км:     ${"%.2f".format(Locale.US, costPerKm)} ₽")
}
