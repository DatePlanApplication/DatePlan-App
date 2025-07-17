package mayckgomes.com.dateplan.domain.useCases


fun verifyEmail(email: String): Boolean {

    return '@' in email

}