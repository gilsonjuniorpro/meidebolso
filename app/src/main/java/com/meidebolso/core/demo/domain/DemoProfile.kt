package com.meidebolso.core.demo.domain

/**
 * Demo access profiles that share the same in-app mock backend.
 * Prestador manages services and receipts; Cliente reviews quotes.
 */
enum class DemoProfile(val storageKey: String) {
    PROVIDER("provider"),
    CLIENT("client");

    companion object {
        fun fromStorageKey(key: String?): DemoProfile? =
            entries.firstOrNull { it.storageKey == key }
    }
}
