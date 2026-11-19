package com.meidebolso.core.demo.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DemoProfileTest {

    @Test
    fun fromStorageKey_mapsKnownKeys() {
        assertThat(DemoProfile.fromStorageKey("provider")).isEqualTo(DemoProfile.PROVIDER)
        assertThat(DemoProfile.fromStorageKey("client")).isEqualTo(DemoProfile.CLIENT)
    }

    @Test
    fun fromStorageKey_returnsNullForUnknownOrMissingKeys() {
        assertThat(DemoProfile.fromStorageKey(null)).isNull()
        assertThat(DemoProfile.fromStorageKey("")).isNull()
        assertThat(DemoProfile.fromStorageKey("admin")).isNull()
    }

    @Test
    fun storageKeys_areStableForDemoPersistence() {
        assertThat(DemoProfile.PROVIDER.storageKey).isEqualTo("provider")
        assertThat(DemoProfile.CLIENT.storageKey).isEqualTo("client")
    }
}
