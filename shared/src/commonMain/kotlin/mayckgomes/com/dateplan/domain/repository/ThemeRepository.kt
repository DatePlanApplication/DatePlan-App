package mayckgomes.com.dateplan.domain.repository

import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.theme.ThemeType

class ThemeRepository() {

    val repository = Settings()

    val actualTheme = repository.getString("actualTheme", "System")

    private val _actualThemeFlow = MutableStateFlow(

        when (actualTheme) {

            "Light" -> ThemeType.Light
            "Dark" -> ThemeType.Dark
            "System" -> ThemeType.System

            else -> ThemeType.System
        }
    )
    val actualThemeFlow = _actualThemeFlow.asStateFlow()

    fun getActualTheme() = actualThemeFlow

    fun setActualTheme(theme: ThemeType) {

        repository.putString("actualTheme", theme.name)

        _actualThemeFlow.value = theme

    }

}