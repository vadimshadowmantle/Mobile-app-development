import java.util.Locale

fun main() {
    print("Введите сумму покупки: ")
    val amount = readln().trim().replace(',', '.').toDoubleOrNull()
    if (amount == null) {
        println("Ошибка: введите число")
        return
    }
    val vat = amount * 0.2
    val total = amount + vat
    println("Сумма: ${"%.2f".format(Locale.US, amount)} ₽")
    println("НДС:   ${"%.2f".format(Locale.US, vat)} ₽")
    println("Итого: ${"%.2f".format(Locale.US, total)} ₽")
}
