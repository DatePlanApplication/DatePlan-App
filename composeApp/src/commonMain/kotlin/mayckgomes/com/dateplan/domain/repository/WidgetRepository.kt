package mayckgomes.com.dateplan.domain.repository

import com.russhwolf.settings.Settings
import com.russhwolf.settings.set
import mayckgomes.com.dateplan.domain.models.widget.dataTypes.WidgetData

class WidgetRepository() {

    private val settings = Settings()

    fun getData(): WidgetData {

        val userName = settings.getStringOrNull("userName")
        val partnerName = settings.getStringOrNull("partnerName")
        val initialDay = settings.getStringOrNull("dayInitial")

        return if (userName != null && partnerName != null && initialDay != null) {

            WidgetData.Have(
                partnerName = partnerName,
                initialDay = initialDay,
                userName = userName
            )

        } else {

            WidgetData.DontHave

        }

    }

    fun setUserName(name: String) {

        settings.putString("userName", name)

    }

    fun setPartnerName(name: String) {

        settings.putString("partnerName", name)

    }

    fun setDayInitial(day: String) {

        settings.putString("dayInitial", day)

    }

    fun clear() {

        settings.set("dayInitial", null)
        settings.set("partnerName", null)
        settings.set("userName", null)

    }

}