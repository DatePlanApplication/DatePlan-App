package mayckgomes.com.dateplan.user.model

data class User(
    val id: Int,
    val nome: String,
    val email: String,
    val senha: String,
    val token: String,
    val idRelacionamento: Int?
)
