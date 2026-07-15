package com.ostraszynski.template.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TemplatePrimaryDark,
    onPrimary = TemplateOnPrimaryDark,
    primaryContainer = TemplatePrimaryContainerDark,
    onPrimaryContainer = TemplateOnPrimaryContainerDark,
    secondary = TemplateSecondaryDark,
    onSecondary = TemplateOnSecondaryDark,
    secondaryContainer = TemplateSecondaryContainerDark,
    onSecondaryContainer = TemplateOnSecondaryContainerDark,
    tertiary = TemplateTertiaryDark,
    onTertiary = TemplateOnTertiaryDark,
    tertiaryContainer = TemplateTertiaryContainerDark,
    onTertiaryContainer = TemplateOnTertiaryContainerDark,
    error = TemplateErrorDark,
    onError = TemplateOnErrorDark,
    errorContainer = TemplateErrorContainerDark,
    onErrorContainer = TemplateOnErrorContainerDark,
    background = TemplateBackgroundDark,
    onBackground = TemplateOnBackgroundDark,
    surface = TemplateSurfaceDark,
    onSurface = TemplateOnSurfaceDark,
    surfaceVariant = TemplateSurfaceVariantDark,
    onSurfaceVariant = TemplateOnSurfaceVariantDark,
    outline = TemplateOutlineDark,
    outlineVariant = TemplateOutlineVariantDark,
    inverseSurface = TemplateInverseSurfaceDark,
    inverseOnSurface = TemplateInverseOnSurfaceDark,
    inversePrimary = TemplateInversePrimaryDark,
)

private val LightColorScheme = lightColorScheme(
    primary = TemplatePrimaryLight,
    onPrimary = TemplateOnPrimaryLight,
    primaryContainer = TemplatePrimaryContainerLight,
    onPrimaryContainer = TemplateOnPrimaryContainerLight,
    secondary = TemplateSecondaryLight,
    onSecondary = TemplateOnSecondaryLight,
    secondaryContainer = TemplateSecondaryContainerLight,
    onSecondaryContainer = TemplateOnSecondaryContainerLight,
    tertiary = TemplateTertiaryLight,
    onTertiary = TemplateOnTertiaryLight,
    tertiaryContainer = TemplateTertiaryContainerLight,
    onTertiaryContainer = TemplateOnTertiaryContainerLight,
    error = TemplateErrorLight,
    onError = TemplateOnErrorLight,
    errorContainer = TemplateErrorContainerLight,
    onErrorContainer = TemplateOnErrorContainerLight,
    background = TemplateBackgroundLight,
    onBackground = TemplateOnBackgroundLight,
    surface = TemplateSurfaceLight,
    onSurface = TemplateOnSurfaceLight,
    surfaceVariant = TemplateSurfaceVariantLight,
    onSurfaceVariant = TemplateOnSurfaceVariantLight,
    outline = TemplateOutlineLight,
    outlineVariant = TemplateOutlineVariantLight,
    inverseSurface = TemplateInverseSurfaceLight,
    inverseOnSurface = TemplateInverseOnSurfaceLight,
    inversePrimary = TemplateInversePrimaryLight,
)

@Composable
fun TemplateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
