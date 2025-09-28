package com.rdrgbaioco.nav3.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


sealed class Screen : NavKey {

    @Serializable
    data object Home: Screen()

    @Serializable
    data object User: Screen()

    @Serializable
    data class UserDetails(val userId: String): Screen()
}