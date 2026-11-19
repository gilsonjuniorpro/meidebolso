package com.meidebolso.feature.client

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meidebolso.R
import com.meidebolso.core.ui.DemoHubScaffold

@Composable
fun ClientHubRoute(
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    DemoHubScaffold(
        title = stringResource(R.string.client_hub_title),
        supporting = stringResource(R.string.client_hub_supporting),
        switchProfileLabel = stringResource(R.string.action_switch_demo_profile),
        onSwitchProfile = onSwitchProfile,
        modifier = modifier,
    )
}
