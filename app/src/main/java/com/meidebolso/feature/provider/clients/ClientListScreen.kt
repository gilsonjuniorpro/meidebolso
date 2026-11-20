package com.meidebolso.feature.provider.clients

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
fun ClientListRoute(
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ClientListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ClientListScreen(
        uiState = uiState,
        onRetry = viewModel::refresh,
        onToggleOpenQuotesFilter = viewModel::onToggleOpenQuotesFilter,
        onNameQueryChange = viewModel::onNameQueryChange,
        onSwitchProfile = onSwitchProfile,
        modifier = modifier,
    )
}

@Composable
fun ClientListScreen(
    uiState: ClientListUiState,
    onRetry: () -> Unit,
    onToggleOpenQuotesFilter: () -> Unit,
    onNameQueryChange: (String) -> Unit,
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.provider_clients_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = stringResource(R.string.provider_clients_supporting),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_switch_demo_profile))
        }
        when (uiState) {
            ClientListUiState.Loading -> CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .semantics { contentDescription = "loading" },
            )
            ClientListUiState.Empty -> Text(stringResource(R.string.provider_clients_empty))
            is ClientListUiState.Error -> {
                Text(
                    text = stringResource(R.string.provider_clients_error),
                    color = MaterialTheme.colorScheme.error,
                )
                if (uiState.canRetry) {
                    Button(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
            }
            is ClientListUiState.Success -> {
                OutlinedTextField(
                    value = uiState.content.nameQuery,
                    onValueChange = onNameQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(stringResource(R.string.provider_clients_search)) },
                )
                OutlinedButton(
                    onClick = onToggleOpenQuotesFilter,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = if (uiState.content.showOnlyOpenQuotes) {
                            stringResource(R.string.action_show_all_clients)
                        } else {
                            stringResource(R.string.action_show_open_quotes_only)
                        },
                    )
                }
                if (uiState.content.visibleClients.isEmpty()) {
                    Text(
                        text = stringResource(R.string.provider_clients_filter_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(uiState.content.visibleClients, key = { it.id }) { client ->
                            ClientRow(client)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ClientRow(client: ClientSummary) {
    Column(Modifier.fillMaxWidth()) {
        Text(client.displayName, style = MaterialTheme.typography.titleMedium)
        Text(
            text = "${client.phoneLabel} · ${stringResource(R.string.provider_client_open_quotes, client.openQuotes)}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
