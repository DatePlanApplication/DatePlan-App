package mayckgomes.com.dateplan.domain.useCases.funcs

fun timeFormat(time:String): String {

    var timeString = time.trim()

    val timeList = timeString.split(":")

    return "${timeList[0]}:${timeList[1]}"
}