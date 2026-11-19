package com.meidebolso.core.client.domain
sealed class ClientError : Exception() {
    class Unavailable(override val message: String = "Client catalog unavailable") : ClientError()
}
