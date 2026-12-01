fun main() {
    print("Ввод:  ")
    val total = readln().trim().toIntOrNull()
    if (total == null || total < 0) {
        println("Ошибка: введите неотрицательное целое число")
        return
    }
    val hours = total / 60
    val minutes = total % 60
    if (minutes == 0) {
        println("Вывод: $hours ч")
    } else {
        println("Вывод: $hours ч $minutes мин")
    }
}
