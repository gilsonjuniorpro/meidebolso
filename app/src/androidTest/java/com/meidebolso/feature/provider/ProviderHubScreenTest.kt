package com.meidebolso.feature.provider

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.meidebolso.feature.provider.clients.ClientListUiState
import com.meidebolso.feature.provider.das.DasEstimateUiState
import com.meidebolso.feature.provider.quotes.QuoteListUiState
import com.meidebolso.feature.provider.receipts.ReceiptListUiState
import com.meidebolso.feature.provider.revenue.PaidRevenueUiState
import com.meidebolso.feature.provider.services.ServiceListUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProviderHubScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsPrestadorHubSectionTitles() {
        composeRule.setContent {
            ProviderHubScreen(
                clientsState = ClientListUiState.Empty,
                servicesState = ServiceListUiState.Empty,
                quotesState = QuoteListUiState.Empty,
                receiptsState = ReceiptListUiState.Empty,
                dasState = DasEstimateUiState.Loading,
                revenueState = PaidRevenueUiState.Loading,
                onRetryClients = {},
                onRetryServices = {},
                onRetryQuotes = {},
                onRetryReceipts = {},
                onRetryDas = {},
                onRetryRevenue = {},
                onToggleOpenQuotesFilter = {},
                onClientNameQueryChange = {},
                onCycleQuoteStatusFilter = {},
                onServiceQueryChange = {},
                onCycleServiceUnitFilter = {},
                onCreateQuoteFromService = {},
                onCreateDiscountedQuoteFromService = {},
                onMarkQuoteSent = {},
                onSwitchProfile = {},
            )
        }

        composeRule.onNodeWithText("Experiência do prestador").assertIsDisplayed()
        composeRule.onNodeWithText("Clientes").assertIsDisplayed()
        composeRule.onNodeWithText("Serviços").assertIsDisplayed()
        composeRule.onNodeWithText("Orçamentos").assertIsDisplayed()
    }
}
