class BankAccount(initial: Double) {
    private var balance: Double = initial

    fun deposit(amount: Double) {
        require(amount > 0) { "Сумма пополнения не может быть отрицательной" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Сумма снятия обязательно должна быть больше нуля" }
        if (amount > balance) {
            throw IllegalArgumentException("Недостаточно средств: ваш баланс $balance, ваш запрос $amount")
        }
        balance -= amount
    }

    fun getBalance(): Double = balance
}

fun main() {
    val acc = BankAccount(100.0)

    acc.deposit(50.0)
    println("deposit(50.0)  → balance = ${acc.getBalance()}")

    try {
        acc.withdraw(200.0)
    } catch (e: IllegalArgumentException) {
        println("withdraw(200.0) → IllegalArgumentException: ${e.message}")
    }

    println("getBalance()   → ${acc.getBalance()}")
}
