package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import android.content.res.Configuration
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.glance.material3.ColorProviders
import mayckgomes.com.dateplan.domain.models.widget.dataTypes.WidgetData
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class RelationshipWidgetController : KoinComponent {

    val repository by inject<WidgetRepository>()

    val lightColors = ColorProviders(
        lightColorScheme(
            background = Color(0xFFF0F0F0),
            onBackground = Color(0xFFF0F0F0F),
            primary = Color(0xFFFF0000),
            surface = Color(0xFFD9D9D9),
            onSurface = Color(0xFF848484),
        )
    )

    val darkColors = ColorProviders(
        darkColorScheme(
            background = Color(0xFFF0F0F0F),
            onBackground = Color(0xFFF0F0F0),
            primary = Color(0xFFFF0000),
            surface = Color(0xFF242424),
            onSurface = Color(0xFF848484)
        )
    )


    fun isDarkTheme(context: Context): Boolean {
        return (context.resources.configuration.uiMode and
                Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    }

    fun getData(): WidgetData {

        return repository.getData()

    }

}