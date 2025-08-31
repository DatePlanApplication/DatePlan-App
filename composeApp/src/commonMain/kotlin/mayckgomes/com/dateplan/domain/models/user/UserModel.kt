package mayckgomes.com.dateplan.domain.models.user

data class UserModel(
    val id: Int?,
    val publicId: String?,
    val nome: String?,
    val token: String?,
    val idRelacionamento: Int?,
    val plano: String?
)