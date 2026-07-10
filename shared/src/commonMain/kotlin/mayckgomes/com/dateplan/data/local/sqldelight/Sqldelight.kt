package mayckgomes.com.dateplan.data.local.sqldelight

import DatePlan.Database
import DatePlan.DatesQueries
import DatePlan.MemoriesQueries
import DatePlan.RelationshipQueries
import DatePlan.ScheduleDatesQueries
import DatePlan.UserQueries
import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory() {

    fun createDriver(): SqlDriver

}

fun createDatesDatabase(driverFactory: DriverFactory): DatesQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.datesQueries
}

fun createRelationshipDatabase(driverFactory: DriverFactory): RelationshipQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.relationshipQueries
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