package task8

abstract class Payment {
    abstract val name: String
    abstract fun pay(amount: Double): String
}

class CardPayment(val cardNumber: String) : Payment() {
    override val name: String = "Карта **** ${cardNumber.takeLast(4)}"

    override fun pay(amount: Double): String = "списано $amount"
}

class CashPayment : Payment() {
    override val name: String = "Наличные"

    override fun pay(amount: Double): String = "получено $amount"
}

fun main() {
    val payments: List<Payment> = listOf(
        CardPayment("0000000000001234"),
        CashPayment()
    )

    payments.forEach { println("${it.name}: ${it.pay(100.0)}") }
}
