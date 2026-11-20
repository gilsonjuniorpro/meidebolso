package com.meidebolso.feature.profileselection

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.meidebolso.core.demo.domain.DemoProfile
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileSelectionScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsPrestadorAndClienteActions() {
        composeRule.setContent {
            ProfileSelectionScreen(
                uiState = ProfileSelectionUiState(
                    isLoading = false,
                    selectedProfile = null,
                    availableProfiles = DemoProfile.entries,
                    forceFailure = false,
                    latencyMillis = 250L,
                ),
                onProfileClick = {},
                onResetDemo = {},
                onToggleForceFailure = {},
                onToggleHighLatency = {},
            )
        }

        composeRule.onNodeWithText("Prestador").assertIsDisplayed()
        composeRule.onNodeWithText("Cliente").assertIsDisplayed()
        composeRule.onNodeWithText("Reiniciar demonstração").assertIsDisplayed()
    }
}
