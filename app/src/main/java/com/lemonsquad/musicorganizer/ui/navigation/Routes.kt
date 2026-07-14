package com.lemonsquad.musicorganizer.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Route : NavKey {
    @Serializable
    data object Dashboard : Route

    @Serializable
    data object Library : Route

    @Serializable
    data object Scanner : Route

    @Serializable
    data object DuplicateFinder : Route

    @Serializable
    data object Settings : Route

    @Serializable
    data class Details(val type: String, val id: Long) : Route
}
