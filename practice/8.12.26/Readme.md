# Kotlin: ООП. Занятие 1

## Задание 2. Класс BankAccount

**Задание:**

```text
Условие. Реализуйте класс с приватным полем balance: Double. Публичные методы:
deposit(amount: Double) — увеличить баланс; amount > 0, иначе require(...);
withdraw(amount: Double) — уменьшить; если amount > balance — IllegalArgumentException;
getBalance(): Double.
```

**Код и вывод:**

![Задание 2](images/task2.png)

---

## Задание 3. Иерархия Animal → Dog, Cat

**Задание:**

```text
Условие. Объявите open class Animal(val name: String) с open fun sound(): String и open val description: String.
Наследники Dog и Cat переопределяют sound() и description. В main создайте список List<Animal>
из двух собак и двух котов, пройдите циклом и напечатайте name, sound, description для каждого.
```

**Код и вывод:**

![Задание 3](images/task3.png)

---

## Задание 4. Абстрактная фигура

**Задание:**

```text
Условие. Объявите abstract class Shape с абстрактными area(), perimeter() и обычным методом info(): String
(используйте this::class.simpleName). Реализуйте Circle, Square, Triangle. В main — список фигур, распечатать
info() для каждой.
```

**Код:**

![Задание 4, код](images/task4_code.png)

**Вывод:**

![Задание 4, вывод](images/task4_output.png)

---

## Задание 5. data class + copy

**Задание:**

```text
Условие. Создайте data class Product(val id: Long, val name: String, val price: Double). В main:
- создайте два объекта с одинаковыми значениями, сравните через ==;
- создайте копию через .copy(price = ...);
- распакуйте объект через деструктуризацию и напечатайте.
```

**Код:**

![Задание 5, код](images/task5_code.png)

**Вывод:**

![Задание 5, вывод](images/task5_output.png)

---

## Задание 6. Синглтон + companion

**Задание:**

```text
Условие. Объявите object Settings с var theme: String = "light" и var fontSize: Int = 14. В class Formatter
добавьте companion object с fun describe(fontSize: Int): String, возвращающей "шрифт $fontSize pt". В main
поменяйте тему через Settings.theme, напечатайте её; вызовите Formatter.describe(16).
```

**Код:**

![Задание 6, код](images/task6_code.png)

**Вывод:**

![Задание 6, вывод](images/task6_output.png)

---

## Задание 7. Валидация в init

**Задание:**

```text
Условие. Реализуйте класс Email(val value: String). В init-блоке проверьте, что строка содержит @ и не пуста.
Если нет — IllegalArgumentException с понятным сообщением. Добавьте свойство domain: String (часть после @),
вычисляемое в init через substringAfter("@").
```

**Код:**

![Задание 7, код](images/task7_code.png)

**Вывод:**

![Задание 7, вывод](images/task7_output.png)

---

## Задание 8. Полиморфизм: платежи

**Задание:**

```text
Условие. Объявите abstract class Payment с абстрактным fun pay(amount: Double): String и свойством abstract
val name: String. Реализуйте CardPayment(val cardNumber: String) и CashPayment. В main — список List<Payment>
из двух способов, вызовите pay(100.0) для каждого, напечатайте name и результат.
```

**Код:**

![Задание 8, код](images/task8_code.png)

**Вывод:**

![Задание 8, вывод](images/task8_output.png)

---

## Задание 9. Мини-программа: каталог товаров

**Задание:**

```text
Условие. Реализуйте:
- data class Category(val id: Long, val title: String);
- data class Product(val id: Long, val name: String, val price: Double, val category: Category?);
- class Catalog с приватным mutableListOf<Product>() и методами:
  - add(p: Product) — добавляет товар,
  - byCategory(category: Category): List<Product> — фильтрует,
  - averagePrice(): Double — средняя цена (или 0.0, если пусто),
  - cheapest(): Product? — самый дешёвый.
В main создайте несколько товаров и категорий, добавьте в каталог и напечатайте результаты всех методов.
```

**Код:**

![Задание 9, код](images/task9_code.png)

**Вывод:**

![Задание 9, вывод](images/task9_output.png)

---

## Задание 10. Мини-программа: геометрическая коллекция

**Задание:**

```text
Условие. Объявите sealed class Figure с абстрактным area(): Double. Наследники: Circle, Rectangle, Triangle.
Затем class FigureCollection с методами:
- add(f: Figure) — добавить;
- totalArea(): Double — суммарная площадь;
- largest(): Figure? — фигура с максимальной площадью.
В main соберите коллекцию из 5 фигур и напечатайте результаты.
```

**Код:**

![Задание 10, код](images/task10_code.png)

**Вывод:**

![Задание 10, вывод](images/task10_output.png)
