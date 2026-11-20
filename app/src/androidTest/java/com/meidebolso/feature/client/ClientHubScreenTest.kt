package com.meidebolso.feature.client

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.meidebolso.feature.client.quotes.ClientQuoteListUiState
import com.meidebolso.feature.client.receipts.ClientReceiptListUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ClientHubScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsClienteHubTitles() {
        composeRule.setContent {
            ClientHubScreen(
                quotesState = ClientQuoteListUiState.Empty,
                receiptsState = ClientReceiptListUiState.Empty,
                onRetryQuotes = {},
                onRetryReceipts = {},
                onCycleQuoteFilter = {},
                onApprove = {},
                onReject = {},
                onPay = {},
                onSwitchProfile = {},
            )
        }

        composeRule.onNodeWithText("Experiência do cliente").assertIsDisplayed()
        composeRule.onNodeWithText("Orçamentos recebidos").assertIsDisplayed()
        composeRule.onNodeWithText("Comprovantes de pagamento").assertIsDisplayed()
        composeRule.onNodeWithText("Trocar perfil de demonstração").assertIsDisplayed()
    }
}
