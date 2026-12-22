package lambda.task4

class Person {
    var name: String = ""
    var age: Int = 0

    override fun toString() = "Person(name=$name, age=$age)"
}

fun configurePerson(block: Person.() -> Unit): Person {
    val person = Person()
    person.block()
    return person
}

fun main() {
    val p = configurePerson {
        name = "Ivan"
        age = 25
    }
    println(p)
}
