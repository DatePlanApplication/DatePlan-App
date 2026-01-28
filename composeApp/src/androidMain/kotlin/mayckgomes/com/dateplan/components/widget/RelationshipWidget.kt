package mayckgomes.com.dateplan.components.widget

import android.content.Context
import android.content.res.Configuration
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.material3.ColorProviders
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactoryOffline
import mayckgomes.com.dateplan.data.repository.sqldelight.RelationshipDatabaseOffline
import mayckgomes.com.dateplan.data.repository.sqldelight.UserDatabaseOffline
import mayckgomes.com.dateplan.utils.DateParse
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {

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

        data class WidgetData(
            val partnerName: String,
            val initialDay: String,
            val userName: String
        )

        val driver = DriverFactoryOffline(context)

        val user = withContext(Dispatchers.IO){

            val userDB = UserDatabaseOffline(driver)

            userDB.getUser()
        }

        lateinit var data: WidgetData

        if (user != null && user.idRelacionamento != null){

            data = withContext(Dispatchers.IO){

                val relationshipDB = RelationshipDatabaseOffline(driver)

                val partnerName = relationshipDB.getPartnerName()

                val initialDay = relationshipDB.getDayInitial()

                WidgetData(
                    partnerName = partnerName,
                    initialDay = initialDay,
                    userName = user.nome
                )
            }

        } else {

            data = WidgetData(
                partnerName = "",
                initialDay = "",
                userName = ""
            )

        }

        provideContent {

            GlanceTheme(colors = if (isDarkTheme(context)) darkColors else lightColors) {

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .background(if (isDarkTheme(context)) Color.White.copy(alpha = 0.20f) else Color.Black.copy(alpha = 0.20f) )
                        .padding(12.dp)
                    ,
                ) {

                    if (data.userName != ""){

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "${data.userName} & ${data.partnerName}",
                                style = TextStyle(
                                    color = GlanceTheme.colors.background,
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            Spacer(modifier = GlanceModifier.height(8.dp))

                            Row(
                                modifier = GlanceModifier.padding(horizontal = 5.dp)
                            ) {
                                Text(
                                    text = " ❤️ ${ LocalDate.now().toEpochDays() - DateParse(data.initialDay).toEpochDays()}",
                                    style = TextStyle(
                                        color = GlanceTheme.colors.background,
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )

                                Spacer(modifier = GlanceModifier.width(8.dp))

                                Text(
                                    text = context.getString(R.string.days_together),
                                    style = TextStyle(
                                        color = GlanceTheme.colors.background,
                                        fontSize = 17.sp
                                    )
                                )
                            }
                        }

                    } else {

                        Box(
                            modifier = GlanceModifier
                                .fillMaxSize()
                                .background(if (isDarkTheme(context)) Color.White.copy(alpha = 0.20f) else Color.Black.copy(alpha = 0.20f) )
                                .padding(12.dp),
                            contentAlignment = Alignment.Center,
                        ) {

                            Text(
                                text = context.getString(R.string.home_no_relationship_msg),
                                style = TextStyle(
                                    color = GlanceTheme.colors.background,
                                    fontSize = 14.sp,
                                    textAlign = androidx.glance.text.TextAlign.Center
                                )
                            )

                        }

                    }
                }
            }
        }

    }
}