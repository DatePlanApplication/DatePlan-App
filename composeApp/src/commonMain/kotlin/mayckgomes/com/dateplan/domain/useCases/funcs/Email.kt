package mayckgomes.com.dateplan.domain.useCases.funcs


fun verifyEmail(email: String): Boolean {

    return '@' in email

}