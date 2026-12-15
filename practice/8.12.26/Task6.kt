package task6

object Settings {
    var theme: String = "light"
    var fontSize: Int = 14
}

class Formatter {
    companion object {
        fun describe(fontSize: Int): String = "шрифт $fontSize pt"
    }
}

fun main() {
    Settings.theme = "dark"
    println("theme = ${Settings.theme}")
    println(Formatter.describe(16))
}
