package task18

data class OrderItem(val name: String, val price: Double, val qty: Int)

sealed class OrderStatus {
    data class New(val createdAt: Long) : OrderStatus()
    data class Paid(val amount: Double) : OrderStatus()
    data class Shipped(val tracking: String) : OrderStatus()
    object Cancelled : OrderStatus()
}

data class Order(val id: Long, val items: List<OrderItem>) {
    fun total(): Double = items.sumOf { it.price * it.qty }
}

interface OrderProcessor {
    fun process(order: Order): OrderStatus
}

class SimpleOrderProcessor : OrderProcessor {
    override fun process(order: Order): OrderStatus {
        val total = order.total()
        return if (total < 1000) {
            OrderStatus.New(System.currentTimeMillis())
        } else {
            OrderStatus.Paid(total)
        }
    }
}

fun describe(s: OrderStatus): String = when (s) {
    is OrderStatus.New -> "Новый заказ"
    is OrderStatus.Paid -> "Оплачен на ${s.amount}"
    is OrderStatus.Shipped -> "Отправлен, трек-номер: ${s.tracking}"
    OrderStatus.Cancelled -> "Отменён"
}

fun main() {
    val orders = listOf(
        Order(1, listOf(OrderItem("Тетрадь", 50.0, 4), OrderItem("Ручка", 30.0, 10))),
        Order(2, listOf(OrderItem("Клавиатура", 1500.0, 1), OrderItem("Мышь", 500.0, 2)))
    )
    val processor: OrderProcessor = SimpleOrderProcessor()

    for (order in orders) {
        val status = processor.process(order)
        println("Заказ ${order.id}: ${order.total()} → ${describe(status)}")
    }
}
