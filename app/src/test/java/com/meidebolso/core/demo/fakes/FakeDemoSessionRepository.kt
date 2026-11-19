package com.meidebolso.core.demo.fakes

import com.meidebolso.core.demo.domain.DemoProfile
import com.meidebolso.core.demo.domain.DemoSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeDemoSessionRepository(
    initialProfile: DemoProfile? = null,
) : DemoSessionRepository {
    private val profile = MutableStateFlow(initialProfile)
    var resetCount: Int = 0
        private set

    override val activeProfile = profile.asStateFlow()

    override suspend fun selectProfile(profile: DemoProfile) {
        this.profile.value = profile
    }

    override suspend fun clearProfile() {
        profile.value = null
    }

    override suspend fun resetDemo() {
        resetCount += 1
        profile.value = null
    }
}
