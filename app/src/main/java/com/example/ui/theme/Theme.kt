package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = DarkPrimaryGovGreen,
    secondary = DarkSecondaryGovBlue,
    tertiary = AccentGold,
    background = DarkBg,
    surface = DarkSurface,
    onPrimary = Color.White,
    onBackground = OnDarkBg,
    onSurface = OnDarkBg
  )

private val LightColorScheme =
  lightColorScheme(
    primary = PrimaryGovGreen,
    secondary = SecondaryGovBlue,
    tertiary = AccentGold,
    background = LightBg,
    surface = LightSurface,
    onPrimary = OnLightPrimary,
    onSecondary = Color.White,
    onBackground = OnLightBg,
    onSurface = OnLightBg
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color to maintain strict civic brand coloring (Green & Blue) matching requirements!
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
