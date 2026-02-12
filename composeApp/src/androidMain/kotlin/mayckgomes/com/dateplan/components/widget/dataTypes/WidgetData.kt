package mayckgomes.com.dateplan.components.widget.dataTypes

sealed class WidgetData {
    data class Have(val partnerName: String,
                    val initialDay: String,
                    val userName: String) : WidgetData()
    object DontHave : WidgetData()
}