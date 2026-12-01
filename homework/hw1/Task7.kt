fun main() {
    print("Ввод:  ")
    val n = readln().trim().toIntOrNull()
    if (n == null || n !in 0..9999) {
        println("Ошибка: введите целое число от 0 до 9999")
        return
    }
    var x = n
    var digits = 0
    var sum = 0
    var reversed = 0
    do {
        val digit = x % 10
        digits++
        sum += digit
        reversed = reversed * 10 + digit
        x /= 10
    } while (x > 0)
    println("Вывод: Цифр: $digits | Сумма цифр: $sum | Обратное: $reversed")
}
