package com.meidebolso.core.demo.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.domain.DemoProfile
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class DemoSessionRepositoryImplTest {

    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun selectProfile_persistsAndExposesActiveProfile() = runTest {
        val repository = createRepository()

        assertThat(repository.activeProfile.first()).isNull()

        repository.selectProfile(DemoProfile.CLIENT)

        assertThat(repository.activeProfile.first()).isEqualTo(DemoProfile.CLIENT)
    }

    @Test
    fun clearProfile_removesPersistedSelection() = runTest {
        val repository = createRepository()
        repository.selectProfile(DemoProfile.PROVIDER)

        repository.clearProfile()

        assertThat(repository.activeProfile.first()).isNull()
    }

    @Test
    fun selectProfile_replacesPreviousSelection() = runTest {
        val repository = createRepository()
        repository.selectProfile(DemoProfile.PROVIDER)
        repository.selectProfile(DemoProfile.CLIENT)

        assertThat(repository.activeProfile.first()).isEqualTo(DemoProfile.CLIENT)
    }

    private fun TestScope.createRepository(): DemoSessionRepositoryImpl {
        val dataStore: DataStore<Preferences> = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = {
                temporaryFolder.newFile("demo_session_${System.nanoTime()}.preferences_pb")
            },
        )
        return DemoSessionRepositoryImpl(
            dataSource = DemoSessionPreferencesDataSource(dataStore),
        )
    }
}
