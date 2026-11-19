package com.meidebolso.feature.provider
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.meidebolso.R
import com.meidebolso.core.money.Money
import com.meidebolso.feature.provider.clients.ClientListUiState
import com.meidebolso.feature.provider.clients.ClientListViewModel
import com.meidebolso.feature.provider.services.ServiceListUiState
import com.meidebolso.feature.provider.services.ServiceListViewModel

@Composable
fun ProviderHubRoute(onSwitchProfile: () -> Unit, modifier: Modifier = Modifier,
  clientsVm: ClientListViewModel = hiltViewModel(),
  servicesVm: ServiceListViewModel = hiltViewModel(),
) {
  val clients by clientsVm.uiState.collectAsStateWithLifecycle()
  val services by servicesVm.uiState.collectAsStateWithLifecycle()
  Column(modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
    Text(stringResource(R.string.provider_hub_title), style = MaterialTheme.typography.headlineMedium)
    OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.action_switch_demo_profile)) }
    Text(stringResource(R.string.provider_clients_title), style = MaterialTheme.typography.titleLarge)
    when (val c = clients) {
      is ClientListUiState.Success -> c.clients.forEach { Text("${it.displayName} · ${it.openQuotes} abertos") }
      ClientListUiState.Loading -> CircularProgressIndicator()
      else -> Text(stringResource(R.string.provider_clients_empty))
    }
    Text(stringResource(R.string.provider_services_title), style = MaterialTheme.typography.titleLarge)
    when (val s = services) {
      is ServiceListUiState.Success -> s.services.forEach {
        Text("${it.name} · ${Money(it.priceMinor).formatBrl()} / ${it.unitLabel}")
      }
      ServiceListUiState.Loading -> CircularProgressIndicator()
      else -> Text(stringResource(R.string.provider_services_empty))
    }
  }
}
