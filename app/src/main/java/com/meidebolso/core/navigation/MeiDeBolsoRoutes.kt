package com.meidebolso.core.navigation

import androidx.navigation.NavController
import com.meidebolso.core.demo.domain.DemoProfile
import kotlinx.serialization.Serializable

@Serializable
data object ProfileSelectionRoute

@Serializable
data object ProviderHubRoute

@Serializable
data object ClientHubRoute

fun NavController.navigateToProfileHub(profile: DemoProfile) {
    when (profile) {
        DemoProfile.PROVIDER -> navigate(ProviderHubRoute) { launchSingleTop = true }
        DemoProfile.CLIENT -> navigate(ClientHubRoute) { launchSingleTop = true }
    }
}
