package com.example.chefconnect.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    secondary = SecondaryGreen,
    tertiary = TertiaryGreen,
    background = NeutralWhite,
    surface = NeutralWhite,
    onPrimary = NeutralWhite,
    onSecondary = NeutralWhite,
    onBackground = NeutralDark,
    error = ErrorRed
)

@Composable
fun ChefConnectTheme(
    content: @Composable () -> Unit
){
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

