package mayckgomes.com.dateplan.presentation.screens.main.profile.settings.theme

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.domain.repository.ThemeRepository

class ThemeViewmodel(
    private val themeRepository: ThemeRepository
) : ViewModel() {

    val actualTheme = themeRepository.actualThemeFlow

    fun setTheme(theme: ThemeType) {

        themeRepository.setActualTheme(theme)

    }

}