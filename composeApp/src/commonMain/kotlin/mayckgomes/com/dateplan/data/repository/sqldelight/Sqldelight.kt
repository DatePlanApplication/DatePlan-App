package mayckgomes.com.dateplan.data.repository.sqldelight

import DatePlan.Database
import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory(){

    fun createDriver(): SqlDriver

}

fun createDatabase(driverFactory: DriverFactory): Database {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database
}