package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import android.util.Log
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
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.domain.models.widget.dataTypes.WidgetData
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {

        val widgetController = RelationshipWidgetController()

        val data = try {
            widgetController.getData()
        } catch (_: Exception) {
            WidgetData.DontHave
        }

        if (data is WidgetData.Have) {
            Log.d("widget", "UserNameData: ${data.userName}")
            Log.d("widget", "PartnerNameData: ${data.partnerName}")
            Log.d("widget", "InitialDayData: ${data.initialDay}")
        }

        provideContent {

            GlanceTheme(colors = if (widgetController.isDarkTheme(context)) widgetController.darkColors else widgetController.lightColors) {

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .background(
                            if (widgetController.isDarkTheme(context)) Color.White.copy(
                                alpha = 0.20f
                            ) else Color.Black.copy(alpha = 0.20f)
                        )
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                ) {

                    when (data) {

                        is WidgetData.Have -> {

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {

                                Text(
                                    text = "${data.userName} & ${data.partnerName}",
                                    style = TextStyle(
                                        color = GlanceTheme.colors.background,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )

                                Spacer(modifier = GlanceModifier.height(5.dp))

                                Row(
                                    modifier = GlanceModifier.padding(horizontal = 5.dp)
                                ) {
                                    Text(
                                        text = " ❤️ ${
                                            LocalDate.now()
                                                .toEpochDays() - DateParse(data.initialDay).toEpochDays()
                                        }",
                                        style = TextStyle(
                                            color = GlanceTheme.colors.background,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )

                                    Spacer(modifier = GlanceModifier.width(8.dp))

                                    Text(
                                        text = context.getString(R.string.days_together),
                                        style = TextStyle(
                                            color = GlanceTheme.colors.background,
                                            fontSize = 15.sp
                                        )
                                    )
                                }
                            }

                        }

                        is WidgetData.DontHave -> {

                            Box(
                                modifier = GlanceModifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                contentAlignment = Alignment.Center,
                            ) {

                                Text(
                                    text = context.getString(R.string.home_no_relationship_msg),
                                    style = TextStyle(
                                        color = GlanceTheme.colors.background,
                                        fontSize = 14.sp,
                                        textAlign = TextAlign.Center,
                                        fontWeight = FontWeight.Bold
                                    )
                                )

                            }

                        }

                    }
                }
            }
        }

    }
}