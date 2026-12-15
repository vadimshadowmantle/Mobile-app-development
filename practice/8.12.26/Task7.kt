package task7

class Email(val value: String) {
    val domain: String

    init {
        require(value.isNotBlank()) { "Email не может быть пустым" }
        require(value.contains("@")) { "Email должен содержать @: $value" }
        domain = value.substringAfter("@")
    }
}

fun main() {
    val email = Email("anna@example.com")
    println("${email.value} → ${email.domain}")

    for (text in listOf("bad", "")) {
        try {
            Email(text)
        } catch (e: IllegalArgumentException) {
            println("\"$text\" → IllegalArgumentException: ${e.message}")
        }
    }
}
