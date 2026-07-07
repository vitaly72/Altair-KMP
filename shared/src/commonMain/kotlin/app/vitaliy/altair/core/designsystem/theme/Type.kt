package app.vitaliy.altair.core.designsystem.theme

import altair.shared.generated.resources.Inter_Medium
import altair.shared.generated.resources.Inter_Regular
import altair.shared.generated.resources.Inter_SemiBold
import altair.shared.generated.resources.Res
import altair.shared.generated.resources.SpaceGrotesk_Bold
import altair.shared.generated.resources.SpaceGrotesk_Medium
import altair.shared.generated.resources.SpaceGrotesk_Regular
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font

@Composable
fun rememberAltairTypography(): Typography {
    val bodyFontFamily = FontFamily(
        Font(Res.font.Inter_Regular, FontWeight.Normal),
        Font(Res.font.Inter_Medium, FontWeight.Medium),
        Font(Res.font.Inter_SemiBold, FontWeight.SemiBold),
    )

    val displayFontFamily = FontFamily(
        Font(Res.font.SpaceGrotesk_Regular, FontWeight.Normal),
        Font(Res.font.SpaceGrotesk_Medium, FontWeight.Medium),
        Font(Res.font.SpaceGrotesk_Bold, FontWeight.Bold),
    )

    return remember(bodyFontFamily, displayFontFamily) {
        val baseline = Typography()

        Typography(
            displayLarge = baseline.displayLarge.copy(fontFamily = displayFontFamily),
            displayMedium = baseline.displayMedium.copy(fontFamily = displayFontFamily),
            displaySmall = baseline.displaySmall.copy(fontFamily = displayFontFamily),
            headlineLarge = baseline.headlineLarge.copy(fontFamily = displayFontFamily),
            headlineMedium = baseline.headlineMedium.copy(fontFamily = displayFontFamily),
            headlineSmall = baseline.headlineSmall.copy(fontFamily = displayFontFamily),
            titleLarge = baseline.titleLarge.copy(fontFamily = displayFontFamily),
            titleMedium = baseline.titleMedium.copy(fontFamily = displayFontFamily),
            titleSmall = baseline.titleSmall.copy(fontFamily = displayFontFamily),
            bodyLarge = baseline.bodyLarge.copy(fontFamily = bodyFontFamily),
            bodyMedium = baseline.bodyMedium.copy(fontFamily = bodyFontFamily),
            bodySmall = baseline.bodySmall.copy(fontFamily = bodyFontFamily),
            labelLarge = baseline.labelLarge.copy(fontFamily = bodyFontFamily),
            labelMedium = baseline.labelMedium.copy(fontFamily = bodyFontFamily),
            labelSmall = baseline.labelSmall.copy(fontFamily = bodyFontFamily),
        )
    }
}