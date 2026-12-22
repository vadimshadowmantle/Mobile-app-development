package task14

interface Logger {
    fun log(msg: String)
}

class ConsoleLogger : Logger {
    override fun log(msg: String) {
        println("[console] $msg")
    }
}

class Service(logger: Logger) : Logger by logger {
    fun doWork() {
        log("начали работу")
    }
}

fun main() {
    val service = Service(ConsoleLogger())
    service.doWork()
}
