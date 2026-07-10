package mayckgomes.com.dateplan.presentation.components.widget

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

    val lightColors = lightColorScheme(
        background = Color(0xFFF0F0F0).copy(alpha = 0.20f),
        onBackground = Color(0xFF0F0F0F).copy(alpha = 0.20f),
        primary = Color(0xFFFF0000),
        surface = Color(0xFFF0F0F0),
        onSurface = Color(0xFF0F0F0F),
    )

    val darkColors = darkColorScheme(
        background = Color(0xFF0F0F0F).copy(alpha = 0.20f),
        onBackground = Color(0xFFF0F0F0).copy(alpha = 0.20f),
        primary = Color(0xFFFF0000),
        surface = Color(0xFF0F0F0F),
        onSurface = Color(0xFFF0F0F0)
    )

    val colors = ColorProviders(light = lightColors, dark = darkColors)


    fun getData(): WidgetData {

        return repository.getData()

    }

}