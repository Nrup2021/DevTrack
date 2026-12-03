package com.nrup.devtrack.core.designsystem.theme

import androidx.compose.ui.graphics.Color

/**
 * DevTrack Material Design 3 Color Palette.
 *
 * Design Rationale:
 * - Primary Palette: Deep Slate & Electric Blue represent professionalism, developer productivity, and focus.
 * - Secondary Palette: Teal & Emerald represent task completion and active status indicators.
 * - Tertiary Palette: Amber & Coral represent priorities (Warning, Urgent).
 * - Neutral Palette: Clean dark grey tones for light & dark mode surfaces.
 */

// Light Theme Colors
val PrimaryLight = Color(0xFF0061A4)
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFD1E4FF)
val OnPrimaryContainerLight = Color(0xFF001D36)

val SecondaryLight = Color(0xFF006A60)
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFF9EFEF0)
val OnSecondaryContainerLight = Color(0xFF00201C)

val TertiaryLight = Color(0xFF984700)
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFFFDCC7)
val OnTertiaryContainerLight = Color(0xFF321300)

val ErrorLight = Color(0xFFBA1A1A)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFFDAD6)
val OnErrorContainerLight = Color(0xFF410002)

val BackgroundLight = Color(0xFFF8FDFF)
val OnBackgroundLight = Color(0xFF001F25)
val SurfaceLight = Color(0xFFF8FDFF)
val OnSurfaceLight = Color(0xFF001F25)
val SurfaceVariantLight = Color(0xFFDFE2EB)
val OnSurfaceVariantLight = Color(0xFF43474E)

// Dark Theme Colors
val PrimaryDark = Color(0xFF9ECAFF)
val OnPrimaryDark = Color(0xFF003258)
val PrimaryContainerDark = Color(0xFF00497D)
val OnPrimaryContainerDark = Color(0xFFD1E4FF)

val SecondaryDark = Color(0xFF82DBCE)
val OnSecondaryDark = Color(0xFF003731)
val SecondaryContainerDark = Color(0xFF005048)
val OnSecondaryContainerDark = Color(0xFF9EFEF0)

val TertiaryDark = Color(0xFFFFB68E)
val OnTertiaryDark = Color(0xFF522300)
val TertiaryContainerDark = Color(0xFF743400)
val OnTertiaryContainerDark = Color(0xFFFFDCC7)

val ErrorDark = Color(0xFFFFB4AB)
val OnErrorDark = Color(0xFF690005)
val ErrorContainerDark = Color(0xFF93000A)
val OnErrorContainerDark = Color(0xFFFFDAD6)

val BackgroundDark = Color(0xFF001F25)
val OnBackgroundDark = Color(0xFFA6EEFF)
val SurfaceDark = Color(0xFF001F25)
val OnSurfaceDark = Color(0xFFA6EEFF)
val SurfaceVariantDark = Color(0xFF43474E)
val OnSurfaceVariantDark = Color(0xFFC3C6CF)

// Priority Specific Colors (Used in Task Cards)
val PriorityLow = Color(0xFF4CAF50)
val PriorityMedium = Color(0xFFFF9800)
val PriorityHigh = Color(0xFFF44336)
val PriorityUrgent = Color(0xFFD50000)
