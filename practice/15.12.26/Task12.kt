sealed class OrderStatus {
    data class New(val createdAt: Long) : OrderStatus()
    data class Paid(val amount: Double) : OrderStatus()
    data class Shipped(val tracking: String) : OrderStatus()
    object Cancelled : OrderStatus()
}

fun describe(s: OrderStatus): String = when (s) {
    is OrderStatus.New -> "Новый заказ"
    is OrderStatus.Paid -> "Оплачен на ${s.amount}"
    is OrderStatus.Shipped -> "Отправлен, трек-номер: ${s.tracking}"
    OrderStatus.Cancelled -> "Отменён"
}

fun main() {
    val statuses: List<OrderStatus> = listOf(
        OrderStatus.New(1700000000),
        OrderStatus.Paid(1500.0),
        OrderStatus.Shipped("RU123456789"),
        OrderStatus.Cancelled
    )

    statuses.forEach { println(describe(it)) }
}
