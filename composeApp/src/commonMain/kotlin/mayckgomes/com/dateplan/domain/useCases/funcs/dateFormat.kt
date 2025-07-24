package mayckgomes.com.dateplan.domain.useCases.funcs

fun dateFormat(date:String): String {

    val dateString = date.trim()

    val dateList = dateString.split("-")

    return "${dateList[2]}/${dateList[1]}/${dateList[0]}"

}