package task15

import kotlin.properties.Delegates

class Profile {
    val id: Long by lazy {
        println("генерация id")
        42L
    }

    var nickname: String by Delegates.observable("гость") { _, old, new ->
        println("nickname: '$old' -> '$new'")
    }
}

fun main() {
    val profile = Profile()

    println(profile.id)
    println(profile.id)

    profile.nickname = "Анна"
    profile.nickname = "Аня"
}
