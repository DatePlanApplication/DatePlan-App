package mayckgomes.com.dateplan.data.repository.sqldelight

import DatePlan.CompromissosQueries
import DatePlan.Database
import DatePlan.MemoriesQueries
import DatePlan.RelacionamentoQueries
import DatePlan.ScheduleDatesQueries
import DatePlan.UserQueries
import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory(){

    fun createDriver(): SqlDriver

}
fun createDatesDatabase(driverFactory: DriverFactory): CompromissosQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.compromissosQueries
}

fun createRelationshipDatabase(driverFactory: DriverFactory): RelacionamentoQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.relacionamentoQueries
}
fun createScheduledDatesDatabase(driverFactory: DriverFactory): ScheduleDatesQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.scheduleDatesQueries
}
fun createUserDatabase(driverFactory: DriverFactory): UserQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.userQueries
}
fun createMemoriesDatabase(driverFactory: DriverFactory): MemoriesQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.memoriesQueries
}