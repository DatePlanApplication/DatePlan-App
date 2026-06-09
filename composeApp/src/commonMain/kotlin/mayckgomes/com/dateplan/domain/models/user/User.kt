package mayckgomes.com.dateplan.domain.models.user

data class User(
    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: Long?,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long
) {

    companion object {
        val EMPTY = User(
            id = -1,
            publicId = "",
            name = "",
            relationshipId = -1,
            plan = "",
            acceptPolicyPrivacyVersion = -1,
        )
    }
}