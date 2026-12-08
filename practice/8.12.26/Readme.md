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
