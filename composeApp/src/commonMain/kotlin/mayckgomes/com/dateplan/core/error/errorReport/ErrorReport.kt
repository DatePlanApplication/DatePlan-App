package mayckgomes.com.dateplan.core.error.errorReport

expect class ErrorReport {

    fun report(error: Exception)
    fun report(error: String)

}