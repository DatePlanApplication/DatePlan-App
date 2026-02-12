package mayckgomes.com.dateplan.components.widget

import android.content.Context
import android.content.res.Configuration
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.glance.material3.ColorProviders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mayckgomes.com.dateplan.components.widget.dataTypes.WidgetData
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactoryOffline
import mayckgomes.com.dateplan.data.repository.sqldelight.RelationshipDatabaseOffline
import mayckgomes.com.dateplan.data.repository.sqldelight.UserDatabaseOffline
import mayckgomes.com.dateplan.domain.models.user.User

class RelationshipWidgetController(context: Context) {

    val lightColors = ColorProviders(lightColorScheme(
        background = Color(0xFFF0F0F0),
        onBackground = Color(0xFFF0F0F0F),
        primary = Color(0xFFFF0000),
        surface = Color(0xFFD9D9D9),
        onSurface = Color(0xFF848484),
    ))

    val darkColors = ColorProviders(darkColorScheme(
        background = Color(0xFFF0F0F0F),
        onBackground = Color(0xFFF0F0F0),
        primary = Color(0xFFFF0000),
        surface = Color(0xFF242424),
        onSurface = Color(0xFF848484)
    ))


    fun isDarkTheme(context: Context): Boolean {
        return (context.resources.configuration.uiMode and
                Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    }

    val driver = DriverFactoryOffline(context)

    suspend fun getData(): WidgetData {

        val user = UserDatabaseOffline(driver)

        val relationship = RelationshipDatabaseOffline(driver)

        return if (user.getUser() != null && relationship.getPartnerName() != null) {

            WidgetData.Have(
                partnerName = relationship.getPartnerName()!!,
                initialDay = relationship.getDayInitial()!!,
                userName = user.getUser()!!.nome
            )

        } else {

            WidgetData.DontHave

        }


    }

}