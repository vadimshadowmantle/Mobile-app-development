# Kotlin: ООП. Занятие 2

## Задание 11. Интерфейсы Shape + Named

**Задание:**

```text
Условие. Объявите интерфейсы:
Shape с fun area(): Double;
Named с val name: String.
Класс Circle(radius) реализует оба. Также добавьте в Shape метод по умолчанию
fun describe(): String = "Фигура: ${area()}". В main создайте круг и вызовите area, name, describe.
```

**Код:**

```kotlin
import java.util.Locale
import kotlin.math.PI

interface Shape {
    fun area(): Double

    fun describe(): String = "Фигура: ${"%.2f".format(Locale.US, area())}"
}

interface Named {
    val name: String
}

class Circle(val radius: Double) : Shape, Named {
    override val name: String = "Круг"

    override fun area(): Double = PI * radius * radius
}

fun main() {
    val circle = Circle(2.0)

    println("name = ${circle.name}")
    println("area = ${"%.2f".format(Locale.US, circle.area())}")
    println("describe = ${circle.describe()}")
}
```

**Вывод:**

```text
name = Круг
area = 12.57
describe = Фигура: 12.57
```

---

## Задание 12. sealed class — статус заказа

**Задание:**

```text
Условие. Объявите sealed class OrderStatus с вариантами:
data class New(val createdAt: Long);
data class Paid(val amount: Double);
data class Shipped(val tracking: String);
object Cancelled.
Функция describe(s: OrderStatus): String возвращает текст по варианту. Используйте when без else.
```

**Код:**

```kotlin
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
```

**Вывод:**

```text
Новый заказ
Оплачен на 1500.0
Отправлен, трек-номер: RU123456789
Отменён
```

---

## Задание 13. Конфликт default-методов

**Задание:**

```text
Условие. Объявите два интерфейса A и B, оба с методом fun hello(): String (разные строки по умолчанию).
Класс C реализует оба, а в hello() возвращает "A + B" через super<A>.hello() + " + " + super<B>.hello().
```

**Код:**

```kotlin
interface A {
    fun hello(): String = "A"
}

interface B {
    fun hello(): String = "B"
}

class C : A, B {
    override fun hello(): String = super<A>.hello() + " + " + super<B>.hello()
}

fun main() {
    println("C().hello() → ${C().hello()}")
}
```

**Вывод:**

```text
C().hello() → A + B
```
