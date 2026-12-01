# Практическая работа: Массивы

## Задание 1. Создать и напечатать массив

**Задание:**

```text
Условие. Создайте массив из пяти целых чисел {10, 20, 30, 40, 50}. Выведите:
количество элементов;
первый и последний элементы;
весь массив через contentToString().
```

**Код:**

```kotlin
fun main() {
    val nums = intArrayOf(10, 20, 30, 40, 50)
    println("size = ${nums.size}")
    println("first = ${nums[0]}, last = ${nums[nums.lastIndex]}")
    println(nums.contentToString())
}
```

**Вывод:**

![Вывод задания 1](images/task1.png)

---

## Задание 2. Сумма и среднее

**Задание:**

```text
Условие. Дан массив intArrayOf(4, 8, 15, 16, 23, 42). Посчитайте сумму и среднее.
Затем реализуйте ту же логику вручную циклом for и сравните результаты.
```

**Код:**

```kotlin
fun main() {
    val nums = intArrayOf(4, 8, 15, 16, 23, 42)

    val sumBuiltin = nums.sum()
    val avgBuiltin = nums.average()

    var total = 0
    for (x in nums) {
        total += x
    }
    val avgManual = total.toDouble() / nums.size

    println("sum (builtin) = $sumBuiltin")
    println("avg (builtin) = $avgBuiltin")
    println("sum (manual)  = $total")
    println("avg (manual)  = $avgManual")
    println("совпадают: ${sumBuiltin == total && avgBuiltin == avgManual}")
}
```

**Вывод:**

![Вывод задания 2](images/task2.png)

---

## Задание 3. Минимум и максимум

**Задание:**

```text
Условие. Реализуйте minOfArray(nums: IntArray): Int и maxOfArray(nums: IntArray): Int.
Если массив пуст — бросьте IllegalArgumentException. Затем сравните с встроенными minOrNull / maxOrNull.
```

**Код:**

```kotlin
fun minOfArray(nums: IntArray): Int {
    require(nums.isNotEmpty()) { "Массив пуст" }
    var min = nums[0]
    for (i in 1 until nums.size) {
        if (nums[i] < min) min = nums[i]
    }
    return min
}

fun maxOfArray(nums: IntArray): Int {
    require(nums.isNotEmpty()) { "Массив пуст" }
    var max = nums[0]
    for (i in 1 until nums.size) {
        if (nums[i] > max) max = nums[i]
    }
    return max
}

fun main() {
    val arrays = arrayOf(
        intArrayOf(3, 1, 4, 1, 5),
        intArrayOf(-7, -2, -9),
        intArrayOf(42)
    )
    for (arr in arrays) {
        println("${arr.contentToString()}: min = ${minOfArray(arr)} (builtin ${arr.minOrNull()}), max = ${maxOfArray(arr)} (builtin ${arr.maxOrNull()})")
    }

    try {
        minOfArray(intArrayOf())
    } catch (e: IllegalArgumentException) {
        println("minOfArray([]) → IllegalArgumentException: ${e.message}")
    }
}
```

**Вывод:**

![Вывод задания 3](images/task3.png)

---

## Задание 4. Реверс массива на месте

**Задание:**

```text
Условие. Реализуйте reverseInPlace(nums: IntArray), которая разворачивает массив без создания нового.
Используйте два индекса left = 0 и right = nums.lastIndex, меняйте элементы местами, двигайте навстречу.
```

**Код:**

```kotlin
fun reverseInPlace(nums: IntArray) {
    var left = 0
    var right = nums.lastIndex
    while (left < right) {
        val tmp = nums[left]
        nums[left] = nums[right]
        nums[right] = tmp
        left++
        right--
    }
}

fun main() {
    val nums = intArrayOf(1, 2, 3, 4, 5)
    println("до:    ${nums.contentToString()}")
    reverseInPlace(nums)
    println("после: ${nums.contentToString()}")
}
```

**Вывод:**

![Вывод задания 4](images/task4.png)

---

## Задание 5. Чётные → в новый массив

**Задание:**

```text
Условие. Дан массив intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10). Получите новый массив только из чётных чисел.
Сначала через filter { ... }.toIntArray(), затем вручную: посчитайте чётные, создайте IntArray(n), заполните индексами.
```

**Код:**

```kotlin
fun evenManual(nums: IntArray): IntArray {
    var count = 0
    for (x in nums) {
        if (x % 2 == 0) count++
    }
    val result = IntArray(count)
    var index = 0
    for (x in nums) {
        if (x % 2 == 0) {
            result[index] = x
            index++
        }
    }
    return result
}

fun main() {
    val nums = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    val evenFilter = nums.filter { it % 2 == 0 }.toIntArray()
    println("filter:  ${evenFilter.contentToString()}")
    println("manual:  ${evenManual(nums).contentToString()}")
}
```

**Вывод:**

![Вывод задания 5](images/task5.png)
