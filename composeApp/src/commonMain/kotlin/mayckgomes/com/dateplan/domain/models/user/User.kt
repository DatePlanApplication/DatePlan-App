package mayckgomes.com.dateplan.domain.models.user

data class User(
    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: Long?,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long,
    val acceptTermsOfUseVersion: Long
) {

    companion object {
        val EMPTY = User(
            id = -1,
            publicId = "",
            name = "",
            relationshipId = -1,
            plan = "",
            acceptPolicyPrivacyVersion = -1,
            acceptTermsOfUseVersion = -1
        )
    }
}