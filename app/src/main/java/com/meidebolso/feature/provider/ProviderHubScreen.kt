package com.meidebolso.feature.provider

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.meidebolso.core.das.domain.DasBreakdown
import com.meidebolso.core.money.Money
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.quote.domain.QuoteStatusCounts
import com.meidebolso.core.quote.domain.QuoteSummaryText
import com.meidebolso.core.receipt.domain.Receipt
import com.meidebolso.core.service.domain.ServiceItem
import com.meidebolso.feature.provider.clients.ClientListUiState
import com.meidebolso.feature.provider.clients.ClientListViewModel
import com.meidebolso.feature.provider.das.DasEstimateUiState
import com.meidebolso.feature.provider.das.DasEstimateViewModel
import com.meidebolso.feature.provider.quotes.QuoteListUiState
import com.meidebolso.feature.provider.quotes.QuoteListViewModel
import com.meidebolso.feature.provider.quotes.QuoteStatusFilter
import com.meidebolso.feature.provider.receipts.ReceiptListUiState
import com.meidebolso.feature.provider.receipts.ReceiptListViewModel
import com.meidebolso.feature.provider.revenue.PaidRevenueUiState
import com.meidebolso.feature.provider.revenue.PaidRevenueViewModel
import com.meidebolso.feature.provider.services.ServiceListUiState
import com.meidebolso.feature.provider.services.ServiceListViewModel

@Composable
fun ProviderHubRoute(
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
    clientsVm: ClientListViewModel = hiltViewModel(),
    servicesVm: ServiceListViewModel = hiltViewModel(),
    quotesVm: QuoteListViewModel = hiltViewModel(),
    receiptsVm: ReceiptListViewModel = hiltViewModel(),
    dasVm: DasEstimateViewModel = hiltViewModel(),
    revenueVm: PaidRevenueViewModel = hiltViewModel(),
) {
    val clients by clientsVm.uiState.collectAsStateWithLifecycle()
    val services by servicesVm.uiState.collectAsStateWithLifecycle()
    val quotes by quotesVm.uiState.collectAsStateWithLifecycle()
    val receipts by receiptsVm.uiState.collectAsStateWithLifecycle()
    val das by dasVm.uiState.collectAsStateWithLifecycle()
    val revenue by revenueVm.uiState.collectAsStateWithLifecycle()
    val defaultClient = (clients as? ClientListUiState.Success)
        ?.content
        ?.clients
        ?.firstOrNull()
    ProviderHubScreen(
        clientsState = clients,
        servicesState = services,
        quotesState = quotes,
        receiptsState = receipts,
        dasState = das,
        revenueState = revenue,
        onRetryClients = clientsVm::refresh,
        onRetryServices = servicesVm::refresh,
        onRetryQuotes = quotesVm::refresh,
        onRetryReceipts = {
            receiptsVm.refresh()
            dasVm.refresh()
            revenueVm.refresh()
        },
        onRetryDas = dasVm::refresh,
        onRetryRevenue = revenueVm::refresh,
        onToggleOpenQuotesFilter = clientsVm::onToggleOpenQuotesFilter,
        onClientNameQueryChange = clientsVm::onNameQueryChange,
        onCycleQuoteStatusFilter = quotesVm::onCycleStatusFilter,
        onServiceQueryChange = servicesVm::onQueryChange,
        onCycleServiceUnitFilter = servicesVm::onCycleUnitFilter,
        onCreateQuoteFromService = { service ->
            defaultClient?.let { client -> quotesVm.createFromService(service, client) }
        },
        onCreateDiscountedQuoteFromService = { service ->
            defaultClient?.let { client -> quotesVm.createDiscountedFromService(service, client) }
        },
        onMarkQuoteSent = quotesVm::markAsSent,
        onSwitchProfile = onSwitchProfile,
        modifier = modifier,
    )
}

@Composable
fun ProviderHubScreen(
    clientsState: ClientListUiState,
    servicesState: ServiceListUiState,
    quotesState: QuoteListUiState,
    receiptsState: ReceiptListUiState,
    dasState: DasEstimateUiState,
    revenueState: PaidRevenueUiState,
    onRetryClients: () -> Unit,
    onRetryServices: () -> Unit,
    onRetryQuotes: () -> Unit,
    onRetryReceipts: () -> Unit,
    onRetryDas: () -> Unit,
    onRetryRevenue: () -> Unit,
    onToggleOpenQuotesFilter: () -> Unit,
    onClientNameQueryChange: (String) -> Unit,
    onCycleQuoteStatusFilter: () -> Unit,
    onServiceQueryChange: (String) -> Unit,
    onCycleServiceUnitFilter: () -> Unit,
    onCreateQuoteFromService: (ServiceItem) -> Unit,
    onCreateDiscountedQuoteFromService: (ServiceItem) -> Unit,
    onMarkQuoteSent: (String) -> Unit,
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.provider_hub_title),
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        item {
            Text(
                text = stringResource(R.string.provider_hub_supporting),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        item {
            OutlinedButton(
                onClick = onSwitchProfile,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.action_switch_demo_profile))
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_clients_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = clientsState) {
            ClientListUiState.Loading -> item { HubLoading() }
            ClientListUiState.Empty -> item {
                Text(stringResource(R.string.provider_clients_empty))
            }
            is ClientListUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_clients_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryClients,
                )
            }
            is ClientListUiState.Success -> {
                item {
                    OutlinedTextField(
                        value = state.content.nameQuery,
                        onValueChange = onClientNameQueryChange,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = { Text(stringResource(R.string.provider_clients_search)) },
                    )
                }
                item {
                    OutlinedButton(
                        onClick = onToggleOpenQuotesFilter,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = if (state.content.showOnlyOpenQuotes) {
                                stringResource(R.string.action_show_all_clients)
                            } else {
                                stringResource(R.string.action_show_open_quotes_only)
                            },
                        )
                    }
                }
                if (state.content.visibleClients.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.provider_clients_filter_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                } else {
                    items(
                        items = state.content.visibleClients,
                        key = { "client-${it.id}" },
                    ) { client ->
                        ClientSummaryRow(client)
                    }
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_services_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = servicesState) {
            ServiceListUiState.Loading -> item { HubLoading() }
            ServiceListUiState.Empty -> item {
                Text(stringResource(R.string.provider_services_empty))
            }
            is ServiceListUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_services_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryServices,
                )
            }
            is ServiceListUiState.Success -> {
                item {
                    OutlinedTextField(
                        value = state.content.query,
                        onValueChange = onServiceQueryChange,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = { Text(stringResource(R.string.provider_services_search_label)) },
                    )
                }
                item {
                    OutlinedButton(
                        onClick = onCycleServiceUnitFilter,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = state.content.unitFilter?.let {
                                stringResource(R.string.action_service_unit_filter, it)
                            } ?: stringResource(R.string.action_service_unit_filter_all),
                        )
                    }
                }
                if (state.content.visibleServices.isEmpty()) {
                    item {
                        Text(stringResource(R.string.provider_services_filter_empty))
                    }
                } else {
                    items(
                        items = state.content.visibleServices,
                        key = { "service-${it.id}" },
                    ) { service ->
                        ServiceSummaryRow(
                            service = service,
                            onCreateQuote = { onCreateQuoteFromService(service) },
                            onCreateDiscountedQuote = { onCreateDiscountedQuoteFromService(service) },
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_quotes_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = quotesState) {
            QuoteListUiState.Loading -> item { HubLoading() }
            QuoteListUiState.Empty -> item {
                Text(stringResource(R.string.provider_quotes_empty))
            }
            is QuoteListUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_quotes_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryQuotes,
                )
            }
            is QuoteListUiState.Success -> {
                item {
                    Text(
                        text = stringResource(
                            R.string.provider_open_quotes_summary,
                            state.content.summary.openCount,
                            state.content.summary.sentCount,
                            Money(state.content.summary.openAmountMinor).formatBrl(),
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                item {
                    val counts = QuoteStatusCounts.from(state.content.quotes)
                    Text(
                        text = stringResource(
                            R.string.provider_quote_status_counts,
                            counts.open,
                            counts.sent,
                            counts.approved,
                            counts.rejected,
                            counts.paid,
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                item {
                    OutlinedButton(
                        onClick = onCycleQuoteStatusFilter,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(quoteFilterLabel(state.content.statusFilter))
                    }
                }
                items(
                    items = state.content.visibleQuotes,
                    key = { "quote-${it.id}" },
                ) { quote ->
                    QuoteSummaryRow(
                        quote = quote,
                        onMarkSent = { onMarkQuoteSent(quote.id) },
                    )
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_receipts_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = receiptsState) {
            ReceiptListUiState.Loading -> item { HubLoading() }
            ReceiptListUiState.Empty -> item {
                Text(stringResource(R.string.provider_receipts_empty))
            }
            is ReceiptListUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_receipts_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryReceipts,
                )
            }
            is ReceiptListUiState.Success -> items(
                items = state.receipts,
                key = { "receipt-${it.id}" },
            ) { receipt ->
                ReceiptSummaryRow(receipt)
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_revenue_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = revenueState) {
            PaidRevenueUiState.Loading -> item { HubLoading() }
            is PaidRevenueUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_revenue_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryRevenue,
                )
            }
            is PaidRevenueUiState.Ready -> item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(
                            R.string.provider_revenue_total,
                            state.totalPaid.formatBrl(),
                        ),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = stringResource(
                            R.string.provider_revenue_count,
                            state.receiptCount,
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = stringResource(
                            R.string.provider_revenue_average,
                            state.averageTicket.formatBrl(),
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.provider_das_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = dasState) {
            DasEstimateUiState.Loading -> item { HubLoading() }
            is DasEstimateUiState.Error -> item {
                HubError(
                    message = stringResource(R.string.provider_das_error),
                    canRetry = state.canRetry,
                    onRetry = onRetryDas,
                )
            }
            is DasEstimateUiState.Ready -> item {
                DasEstimateBlock(state)
            }
        }

        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun DasEstimateBlock(state: DasEstimateUiState.Ready) {
    val ratePercent = (state.estimate.rateBps / 100L).toInt()
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        if (state.estimate.paidRevenue.isZero()) {
            Text(
                text = stringResource(R.string.provider_das_zero_revenue),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        } else {
            Text(
                text = stringResource(
                    R.string.provider_das_supporting,
                    state.estimate.paidRevenue.formatBrl(),
                    ratePercent,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = stringResource(
                    R.string.provider_das_due,
                    state.estimate.dasDue.formatBrl(),
                ),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = stringResource(
                    R.string.provider_das_net,
                    DasBreakdown.from(state.estimate).netAfterDas.formatBrl(),
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun HubLoading() {
    CircularProgressIndicator(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .semantics { contentDescription = "loading" },
    )
}

@Composable
private fun HubError(
    message: String,
    canRetry: Boolean,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(text = message, color = MaterialTheme.colorScheme.error)
        if (canRetry) {
            Button(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.action_retry))
            }
        }
    }
}

@Composable
private fun ClientSummaryRow(client: ClientSummary) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(client.displayName, style = MaterialTheme.typography.titleMedium)
        Text(
            text = stringResource(R.string.provider_client_open_quotes, client.openQuotes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun ServiceSummaryRow(
    service: ServiceItem,
    onCreateQuote: () -> Unit,
    onCreateDiscountedQuote: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(service.name, style = MaterialTheme.typography.titleMedium)
        Text(
            text = "${Money(service.priceMinor).formatBrl()} / ${service.unitLabel}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        val createQuoteA11y = stringResource(R.string.a11y_create_quote, service.name)
        OutlinedButton(
            onClick = onCreateQuote,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = createQuoteA11y },
        ) {
            Text(stringResource(R.string.action_create_quote_from_service))
        }
        OutlinedButton(
            onClick = onCreateDiscountedQuote,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(stringResource(R.string.action_create_discounted_quote))
        }
    }
}

@Composable
private fun QuoteSummaryRow(
    quote: Quote,
    onMarkSent: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "${quote.clientName} · ${quote.serviceName}",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            text = "${Money(quote.amountMinor).formatBrl()} · ${quoteStatusLabel(quote.status)}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = QuoteSummaryText.format(quote),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (quote.notes.isNotBlank()) {
            Text(
                text = quote.notes,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (quote.status == QuoteStatus.OPEN) {
            val markSentA11y = stringResource(R.string.a11y_mark_quote_sent, quote.clientName)
            OutlinedButton(
                onClick = onMarkSent,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = markSentA11y },
            ) {
                Text(stringResource(R.string.action_mark_quote_sent))
            }
        }
    }
}

@Composable
private fun quoteStatusLabel(status: QuoteStatus): String = stringResource(
    when (status) {
        QuoteStatus.OPEN -> R.string.quote_status_open
        QuoteStatus.SENT -> R.string.quote_status_sent
        QuoteStatus.APPROVED -> R.string.quote_status_approved
        QuoteStatus.REJECTED -> R.string.quote_status_rejected
        QuoteStatus.PAID -> R.string.quote_status_paid
    },
)

@Composable
private fun quoteFilterLabel(filter: QuoteStatusFilter): String = stringResource(
    when (filter) {
        QuoteStatusFilter.ALL -> R.string.action_quote_filter_all
        QuoteStatusFilter.OPEN -> R.string.action_quote_filter_open
        QuoteStatusFilter.SENT -> R.string.action_quote_filter_sent
        QuoteStatusFilter.APPROVED -> R.string.action_quote_filter_approved
        QuoteStatusFilter.PAID -> R.string.action_quote_filter_paid
    },
)

@Composable
private fun ReceiptSummaryRow(receipt: Receipt) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "${receipt.clientName} · ${receipt.serviceName}",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            text = Money(receipt.amountMinor).formatBrl(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
