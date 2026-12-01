import java.util.Locale

fun formatPrice(
    value: Double,
    currency: String = "₽",
    decimals: Int = 2
): String {
    return "%.${decimals}f %s".format(Locale.US, value, currency)
}

fun main() {
    println(formatPrice(1999.0))
    println(formatPrice(1999.0, "$"))
    println(formatPrice(1999.0, decimals = 0))
    println(formatPrice(decimals = 1, currency = "€", value = 1999.0))
}
