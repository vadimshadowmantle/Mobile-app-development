import java.util.Locale

fun main() {
    print("Ввод: ")
    val rubles = readln().trim().replace(',', '.').toDoubleOrNull()
    print("Курс: ")
    val usdRate = readln().trim().replace(',', '.').toDoubleOrNull()
    if (rubles == null || usdRate == null || rubles <= 0 || usdRate <= 0) {
        println("Ошибка: сумма и курс должны быть положительными числами")
        return
    }
    val eurRate = usdRate * 1.08
    val dollars = rubles / usdRate
    val euros = rubles / eurRate
    println()
    println("Сумма в ₽:   ${"%.2f".format(Locale.US, rubles)}")
    println("В долларах:  ${"%.2f".format(Locale.US, dollars)} $")
    println("В евро:      ${"%.2f".format(Locale.US, euros)} €")
}
