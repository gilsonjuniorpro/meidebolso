package com.meidebolso.feature.provider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.meidebolso.feature.provider.clients.ClientListRoute
@Composable
fun ProviderHubRoute(onSwitchProfile: () -> Unit, modifier: Modifier = Modifier) {
    ClientListRoute(onSwitchProfile = onSwitchProfile, modifier = modifier)
}
