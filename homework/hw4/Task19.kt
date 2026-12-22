package task19

interface Formatter {
    fun format(text: String): String
}

class UpperFormatter : Formatter {
    override fun format(text: String): String = text.uppercase()
}

class PrefixFormatter(val prefix: String) : Formatter {
    override fun format(text: String): String = prefix + text
}

class Pipeline(formatter: Formatter) : Formatter by formatter {
    fun run(text: String): String = format(text)
}

fun main() {
    val upper = Pipeline(UpperFormatter())
    val prefix = Pipeline(PrefixFormatter(">> "))

    println("UpperFormatter → ${upper.run("hello")}")
    println("PrefixFormatter(\">> \") → ${prefix.run("hello")}")
}
