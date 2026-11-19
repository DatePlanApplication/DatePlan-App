package mayckgomes.com.dateplan.core.error.errorReport

actual class ErrorReport {
    actual fun report(error: Exception) {
        // Sem Crashlytics no iOS ainda: ao menos deixa rastro no console do Xcode.
        println("ErrorReport: ${error.stackTraceToString()}")
    }
}
