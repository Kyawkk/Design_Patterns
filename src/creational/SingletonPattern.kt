package creational

/* Example One
*  Fake implementation of logger */
object Logger {
    private val logs = mutableListOf<String>()

    fun d(message: String) {
        logs.add("Debug: $message")
    }

    fun i(message: String){
        logs.add("Info: $message")
    }

    fun v(message: String) {
        logs.add("Verbose: $message")
    }

    fun w(message: String) {
        logs.add("Warn: $message")
    }

    fun e(message: String) {
        logs.add("Error: $message")
    }

    fun showLogs() {
        logs.forEach(::println)
    }
}

fun main() {
    Logger.v("Verbose Log...")
    Logger.d("Debug Log...")
    Logger.i("Information Log...")
    Logger.w("Warning Log...")
    Logger.e("Error Log...")

    Logger.showLogs()
}