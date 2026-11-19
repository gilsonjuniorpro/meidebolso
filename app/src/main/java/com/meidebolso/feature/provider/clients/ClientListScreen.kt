package com.meidebolso.feature.provider.clients
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.meidebolso.R
import com.meidebolso.core.client.domain.ClientSummary
@Composable
fun ClientListRoute(onSwitchProfile: () -> Unit, modifier: Modifier = Modifier, viewModel: ClientListViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ClientListScreen(uiState, viewModel::refresh, onSwitchProfile, modifier)
}
@Composable
fun ClientListScreen(uiState: ClientListUiState, onRetry: () -> Unit, onSwitchProfile: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(stringResource(R.string.provider_clients_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.provider_clients_supporting), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.action_switch_demo_profile)) }
        when (uiState) {
            ClientListUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally).semantics { contentDescription = "loading" })
            ClientListUiState.Empty -> Text(stringResource(R.string.provider_clients_empty))
            is ClientListUiState.Error -> {
                Text(stringResource(R.string.provider_clients_error), color = MaterialTheme.colorScheme.error)
                if (uiState.canRetry) Button(onClick = onRetry, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.action_retry)) }
            }
            is ClientListUiState.Success -> LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(uiState.clients, key = { it.id }) { ClientRow(it) }
            }
        }
    }
}
@Composable private fun ClientRow(client: ClientSummary) {
    Column(Modifier.fillMaxWidth()) {
        Text(client.displayName, style = MaterialTheme.typography.titleMedium)
        Text("${client.phoneLabel} · ${stringResource(R.string.provider_client_open_quotes, client.openQuotes)}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
