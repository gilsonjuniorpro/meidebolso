package com.meidebolso.feature.client

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.meidebolso.R
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.money.Money
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.receipt.domain.Receipt
import com.meidebolso.feature.client.quotes.ClientQuoteListUiState
import com.meidebolso.feature.client.quotes.ClientQuoteStatusFilter
import com.meidebolso.feature.client.quotes.ClientQuoteListViewModel
import com.meidebolso.feature.client.receipts.ClientReceiptListUiState
import com.meidebolso.feature.client.receipts.ClientReceiptListViewModel

@Composable
fun ClientHubRoute(
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
    quotesVm: ClientQuoteListViewModel = hiltViewModel(),
    receiptsVm: ClientReceiptListViewModel = hiltViewModel(),
) {
    val quotes by quotesVm.uiState.collectAsStateWithLifecycle()
    val receipts by receiptsVm.uiState.collectAsStateWithLifecycle()
    ClientHubScreen(
        quotesState = quotes,
        receiptsState = receipts,
        onRetryQuotes = quotesVm::refresh,
        onRetryReceipts = receiptsVm::refresh,
        onCycleQuoteFilter = quotesVm::onCycleStatusFilter,
        onApprove = quotesVm::approve,
        onReject = quotesVm::reject,
        onPay = { quoteId ->
            quotesVm.pay(quoteId)
            receiptsVm.refresh()
        },
        onSwitchProfile = onSwitchProfile,
        modifier = modifier,
    )
}

@Composable
fun ClientHubScreen(
    quotesState: ClientQuoteListUiState,
    receiptsState: ClientReceiptListUiState,
    onRetryQuotes: () -> Unit,
    onRetryReceipts: () -> Unit,
    onCycleQuoteFilter: () -> Unit,
    onApprove: (String) -> Unit,
    onReject: (String) -> Unit,
    onPay: (String) -> Unit,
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
                text = stringResource(R.string.client_hub_title),
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        item {
            Text(
                text = stringResource(
                    R.string.client_hub_supporting_named,
                    DemoClientIdentity.DISPLAY_NAME,
                ),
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
                text = stringResource(R.string.client_quotes_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = quotesState) {
            ClientQuoteListUiState.Loading -> item {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { contentDescription = "loading" },
                )
            }
            ClientQuoteListUiState.Empty -> item {
                Text(stringResource(R.string.client_quotes_empty))
            }
            is ClientQuoteListUiState.Error -> item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.client_quotes_error),
                        color = MaterialTheme.colorScheme.error,
                    )
                    if (state.canRetry) {
                        Button(onClick = onRetryQuotes, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.action_retry))
                        }
                    }
                }
            }
            is ClientQuoteListUiState.Success -> {
                item {
                    OutlinedButton(
                        onClick = onCycleQuoteFilter,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = when (state.content.statusFilter) {
                                ClientQuoteStatusFilter.ALL -> stringResource(R.string.action_client_quote_filter_all)
                                ClientQuoteStatusFilter.ACTIONABLE -> stringResource(R.string.action_client_quote_filter_actionable)
                                ClientQuoteStatusFilter.PAID -> stringResource(R.string.action_client_quote_filter_paid)
                            },
                        )
                    }
                }
                items(
                    items = state.content.visibleQuotes,
                    key = { "quote-${it.id}" },
                ) { quote ->
                    ClientQuoteRow(
                        quote = quote,
                        onApprove = { onApprove(quote.id) },
                        onReject = { onReject(quote.id) },
                        onPay = { onPay(quote.id) },
                    )
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.client_receipts_title),
                style = MaterialTheme.typography.titleLarge,
            )
        }
        when (val state = receiptsState) {
            ClientReceiptListUiState.Loading -> item {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { contentDescription = "loading-receipts" },
                )
            }
            ClientReceiptListUiState.Empty -> item {
                Text(stringResource(R.string.client_receipts_empty))
            }
            is ClientReceiptListUiState.Error -> item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.client_receipts_error),
                        color = MaterialTheme.colorScheme.error,
                    )
                    if (state.canRetry) {
                        Button(onClick = onRetryReceipts, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.action_retry))
                        }
                    }
                }
            }
            is ClientReceiptListUiState.Success -> items(
                items = state.receipts,
                key = { "receipt-${it.id}" },
            ) { receipt ->
                ClientReceiptRow(receipt)
            }
        }
    }
}

@Composable
private fun ClientQuoteRow(
    quote: Quote,
    onApprove: () -> Unit,
    onReject: () -> Unit,
    onPay: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(quote.serviceName, style = MaterialTheme.typography.titleMedium)
        Text(
            text = "${Money(quote.amountMinor).formatBrl()} · ${clientQuoteStatusLabel(quote.status)}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (quote.status == QuoteStatus.OPEN || quote.status == QuoteStatus.SENT) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(onClick = onApprove, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.action_approve_quote))
                }
                OutlinedButton(onClick = onReject, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.action_reject_quote))
                }
            }
        }
        if (quote.status == QuoteStatus.APPROVED) {
            val payA11y = stringResource(R.string.a11y_pay_quote, quote.serviceName)
            Button(
                onClick = onPay,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = payA11y },
            ) {
                Text(stringResource(R.string.action_pay_quote))
            }
        }
    }
}

@Composable
private fun ClientReceiptRow(receipt: Receipt) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(receipt.serviceName, style = MaterialTheme.typography.titleMedium)
        Text(
            text = Money(receipt.amountMinor).formatBrl(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun clientQuoteStatusLabel(status: QuoteStatus): String = stringResource(
    when (status) {
        QuoteStatus.OPEN -> R.string.quote_status_open
        QuoteStatus.SENT -> R.string.quote_status_sent
        QuoteStatus.APPROVED -> R.string.quote_status_approved
        QuoteStatus.REJECTED -> R.string.quote_status_rejected
        QuoteStatus.PAID -> R.string.quote_status_paid
    },
)
