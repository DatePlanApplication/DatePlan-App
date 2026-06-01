package mayckgomes.com.dateplan.core.error.errorReport

actual class ErrorReport {
    actual fun report(error: Exception) {}
    actual fun report(error: String) {}
}