# Kotlin: ООП. Занятие 2 (задания 14–20)

## Задание 14. Делегирование by

**Задание:**

```text
Объявите интерфейс Logger { fun log(msg: String) } и класс ConsoleLogger : Logger.
Класс Service(logger: Logger) : Logger by logger добавляет метод doWork(),
внутри вызывает log("..."). В main создайте Service(ConsoleLogger()) и вызовите doWork.
```

**Код и вывод:**

![Задание 14, код и вывод](images/task14.png)

---

## Задание 15. Делегированные свойства lazy + observable

**Задание:**

```text
Реализуйте класс Profile, в котором:
id: Long by lazy { ... } — вычисляется один раз, внутри напечатайте "генерация id"
и верните любое число;
nickname: String by Delegates.observable("гость") { _, old, new -> ... } —
при установке печатает "nickname: 'old' -> 'new'".
В main обратитесь к id дважды (убедитесь, что печать произошла один раз),
затем установите nickname дважды.
```

**Код и вывод:**

![Задание 15, код и вывод](images/task15.png)

---

## Задание 16. Вложенный и внутренний класс

**Задание:**

```text
Объявите class Outer(val x: Int):
вложенный class Nested с методом hello(): String = "Nested";
внутренний inner class Inner с методом getX(): Int = x.
В main создайте оба и напечатайте результаты.
```

**Код и вывод:**

![Задание 16, код и вывод](images/task16.png)

---

## Задание 17. Обобщённый `Box<T>`

**Задание:**

```text
Реализуйте class Box<T>(var value: T) с методами get(): T, set(v: T), map(f: (T) -> R): Box<R>.
В main создайте Box(5), преобразуйте через map { it * 2 } и напечатайте содержимое;
создайте Box("Kotlin").
```

**Код и вывод:**

![Задание 17, код и вывод](images/task17.png)

---

## Задание 18. Мини-программа: обработчик заказов

**Задание:**

```text
Соберите мини-модель заказа:
data class OrderItem(val name: String, val price: Double, val qty: Int);
sealed class OrderStatus (см. задание 12);
interface OrderProcessor { fun process(order: Order): OrderStatus };
class SimpleOrderProcessor — реализует process, возвращает New при сумме < 1000, иначе Paid.
data class Order(val id: Long, val items: List<OrderItem>) с методом total(): Double
(сумма price * qty).
В main создайте пару заказов и обработайте их, напечатав describe(status).
```

**Код:**

![Задание 18, код](images/task18_code.png)

**Вывод:**

![Задание 18, вывод](images/task18_output.png)

---

## Задание 19. Мини-программа: «плагины» для форматирования

**Задание:**

```text
Реализуйте:
interface Formatter { fun format(text: String): String };
class UpperFormatter, class PrefixFormatter(val prefix: String);
class Pipeline(formatter: Formatter) : Formatter by formatter
с методом run(text: String): String = format(text).
В main соберите две «цепочки» и напечатайте результат.
```

**Код и вывод:**

![Задание 19, код и вывод](images/task19.png)

---

## Задание 20. Мини-программа: «библиотека»

**Задание:**

```text
Соберите мини-библиотеку:
sealed class LibraryItem с наследниками data class Book(...) и data class Magazine(...);
abstract class Person(val name: String) с наследниками Reader, Librarian;
у каждого — свой метод role(): String;
class Library с private val items = mutableListOf<LibraryItem>() и методами add, count,
titles() (возвращает List<String> названий),
find(predicate: (LibraryItem) -> Boolean): List<LibraryItem>.
В main соберите библиотеку из 4–5 элементов и напечатайте результаты.
```

**Код:**

![Задание 20, код](images/task20_code.png)

**Вывод:**

![Задание 20, вывод](images/task20_output.png)
