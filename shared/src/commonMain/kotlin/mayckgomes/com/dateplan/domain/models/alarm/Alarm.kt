package mayckgomes.com.dateplan.domain.models.alarm

data class Alarm(
    val id: Long,
    val idDate: Long,
    val title: String,
    val date: String,
    val time: String,
    val isAnteciped: Boolean
)
