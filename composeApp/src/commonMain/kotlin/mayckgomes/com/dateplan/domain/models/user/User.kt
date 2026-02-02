package mayckgomes.com.dateplan.domain.models.user

data class User(
    val id: Int,
    val publicId: String,
    val nome: String,
    val token: String,
    val idRelacionamento: Int?,
    val plano: String
) {

    companion object {
        val EMPTY = User(
            id = -1,
            publicId = "",
            nome = "",
            token = "",
            idRelacionamento = -1,
            plano = ""
        )
    }
}