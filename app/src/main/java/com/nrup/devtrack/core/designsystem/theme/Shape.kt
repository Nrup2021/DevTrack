package com.nrup.devtrack.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * DevTrack Material Design 3 Shape Definitions.
 *
 * Design Rationale:
 * - Small corners (8dp) for chips, priority tags, and badge indicators.
 * - Medium corners (12dp) for Task & Project cards.
 * - Large corners (16dp) for Modal Bottom Sheets and Floating Action Buttons.
 */
val DevTrackShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)
