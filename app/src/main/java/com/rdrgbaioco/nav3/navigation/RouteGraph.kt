package com.rdrgbaioco.nav3.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.scene.rememberSceneSetupNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.rdrgbaioco.nav3.ui.screens.home.HomeScreen
import com.rdrgbaioco.nav3.ui.screens.user.UserDetailsScreen
import com.rdrgbaioco.nav3.ui.screens.user.UserScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteGraph() {
    val backStack = rememberNavBackStack<Screen>(Screen.Home)


    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            // Add the default decorators for managing scenes and saving state
            rememberSceneSetupNavEntryDecorator(),
            rememberSavedStateNavEntryDecorator(),
            // Then add the view model store decorator
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Screen.Home> {
                HomeScreen(backStack)
            }
            entry<Screen.User> {
                UserScreen(backStack)
            }
            entry<Screen.UserDetails> { contentKey ->
                UserDetailsScreen(backStack, contentKey)
            }
        }
    )

}