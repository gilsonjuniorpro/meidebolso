package com.meidebolso.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.meidebolso.core.demo.DemoSessionViewModel
import com.meidebolso.core.demo.domain.DemoProfile
import com.meidebolso.feature.client.ClientHubRoute
import com.meidebolso.feature.profileselection.ProfileSelectionRoute
import com.meidebolso.feature.provider.ProviderHubRoute

@Composable
fun MeiDeBolsoNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionViewModel: DemoSessionViewModel = hiltViewModel(),
) {
    val sessionState by sessionViewModel.uiState.collectAsStateWithLifecycle()
    var didRestoreNavigation by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(sessionState.isLoading, sessionState.activeProfile, didRestoreNavigation) {
        if (sessionState.isLoading || didRestoreNavigation) return@LaunchedEffect
        val profile = sessionState.activeProfile ?: return@LaunchedEffect
        navController.navigateToProfileHub(profile)
        didRestoreNavigation = true
    }

    fun navigateToProfile(profile: DemoProfile) {
        didRestoreNavigation = true
        navController.navigateToProfileHub(profile)
    }

    fun switchProfile() {
        sessionViewModel.clearProfile()
        didRestoreNavigation = true
        navController.navigate(ProfileSelectionRoute) {
            popUpTo(ProfileSelectionRoute) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = ProfileSelectionRoute,
        modifier = modifier,
    ) {
        composable<ProfileSelectionRoute> {
            ProfileSelectionRoute(onProfileChosen = ::navigateToProfile)
        }
        composable<ProviderHubRoute> {
            ProviderHubRoute(onSwitchProfile = ::switchProfile)
        }
        composable<ClientHubRoute> {
            ClientHubRoute(onSwitchProfile = ::switchProfile)
        }
    }
}
