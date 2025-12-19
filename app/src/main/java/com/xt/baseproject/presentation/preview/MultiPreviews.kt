package com.xt.baseproject.presentation.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/**
 * Annotation for previewing composables in both Light and Dark themes.
 *
 * This should be placed in the Core UI module so it can be reused
 * by all feature modules without duplicating code.
 */
@Preview(
    name = "Light Mode",
    group = "Theme",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Preview(
    name = "Dark Mode",
    group = "Theme",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

/**
 * Annotation for previewing composables across various device form factors.
 * Includes Phone, Tablet, and Foldable configurations.
 */
@Preview(
    name = "Phone",
    group = "Devices",
    device = "spec:width=411dp,height=891dp",
    showBackground = true
)
@Preview(
    name = "Tablet",
    group = "Devices",
    device = "spec:width=1280dp,height=800dp,dpi=240",
    showBackground = true
)
annotation class DevicePreviews
