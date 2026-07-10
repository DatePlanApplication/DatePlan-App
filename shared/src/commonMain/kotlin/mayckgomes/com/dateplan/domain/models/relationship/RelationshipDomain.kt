package mayckgomes.com.dateplan.domain.models.relationship

data class RelationshipDomain(

    val id: Long,
    val idPartner: Long,
    val namePartner: String,
    val initialDay: String,

)