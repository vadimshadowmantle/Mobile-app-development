class Book (
    val title: String,
    val author: String,
    val pages: Int,
    var isRead: Boolean
) {
    fun markAsRead() {
        isRead = true
    }
    fun info(): String {
        val status = if (isRead) "Прочитано" else "Не прочитана"
        return "${title} - $author, $pages стр., [$status]"


    }
}


fun main(){
    val b = Book("У меня нет рта, но я должен кричать", "Харлан Элисон", 150, false)
    println(b.info())

    b.markAsRead()
    println(b.info())


}