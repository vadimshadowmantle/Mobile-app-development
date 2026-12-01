# Практическая работа: Циклы и функции

## Задание 1. Функции-калькуляторы

**Задание:**

```text
Условие. Реализуйте четыре функции без ООП:
add(a: Int, b: Int): Int — сумма;
sub(a: Int, b: Int): Int — разность;
mul(a: Int, b: Int): Int — произведение;
div(a: Int, b: Int): Int? — целочисленное деление; если b == 0, вернуть null.
Выведите результаты в main.
```

**Код:**

```kotlin
fun add(a: Int, b: Int): Int {
    return a + b
}

fun sub(a: Int, b: Int): Int {
    return a - b
}

fun mul(a: Int, b: Int): Int {
    return a * b
}

fun div(a: Int, b: Int): Int? {
    return if (b == 0) null else a / b
}

fun main() {
    println("add(3, 4) = ${add(3, 4)}")
    println("sub(10, 3) = ${sub(10, 3)}")
    println("mul(6, 7) = ${mul(6, 7)}")
    println("div(10, 2) = ${div(10, 2)}")
    println("div(10, 0) = ${div(10, 0)}")
}
```

**Вывод:**

![Вывод задания 1](images/task1.png)

---

## Задание 2. Чётные числа

**Задание:**

```text
Условие. Выведите все чётные числа от 1 до 20, которые кратны 3 или 5. Используйте for и continue.
```

**Код:**

```kotlin
fun main() {
    for (i in 1..20) {
        if (i % 2 != 0) continue
        if (i % 3 == 0 || i % 5 == 0) print("$i ")
    }
    println()
}
```

**Вывод:**

![Вывод задания 2](images/task2.png)

---

## Задание 3. Сумма цифр

**Задание:**

```text
Условие. Реализуйте digitSum(n: Int): Int, которая возвращает сумму цифр числа без использования String.
Работайте с остатком и целочисленным делением. Отрицательные числа обрабатывайте через Math.abs.
```

**Код:**

```kotlin
fun digitSum(n: Int): Int {
    var x = Math.abs(n)
    var sum = 0
    while (x > 0) {
        sum += x % 10
        x /= 10
    }
    return sum
}

fun main() {
    for (n in listOf(12345, -9001, 0)) {
        println("digitSum($n) = ${digitSum(n)}")
    }
}
```

**Вывод:**

![Вывод задания 3](images/task3.png)

---

## Задание 4. Простое число

**Задание:**

```text
Условие. Реализуйте isPrime(n: Int): Boolean. Проверяйте делители до √n: если d * d > n,
дальше проверять не нужно. Для n < 2 сразу вернуть false.
```

**Код:**

```kotlin
fun isPrime(n: Int): Boolean {
    if (n < 2) return false
    var d = 2
    while (true) {
        if (d * d > n) break
        if (n % d == 0) return false
        d++
    }
    return true
}

fun main() {
    for (n in listOf(1, 2, 17, 18, 97)) {
        println("isPrime($n) = ${isPrime(n)}")
    }
}
```

**Вывод:**

![Вывод задания 4](images/task4.png)

---

## Задание 5. Аргументы по умолчанию и именованные

**Задание:**

```text
Условие. Реализуйте formatPrice(value: Double, currency: String = "₽", decimals: Int = 2): String.
Выведите результат на нескольких вызовах: со значениями по умолчанию, с заменой валюты, с decimals = 0,
с именованными аргументами в нестандартном порядке.
```

**Код:**

```kotlin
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
```

**Вывод:**

![Вывод задания 5](images/task5.png)
