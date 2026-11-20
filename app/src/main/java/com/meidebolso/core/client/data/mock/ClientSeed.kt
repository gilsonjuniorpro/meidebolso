package com.meidebolso.core.client.data.mock
import com.meidebolso.core.client.data.dto.ClientDto
object ClientSeed {
    val clients = listOf(
        ClientDto("cli_ana", "Ana Paula", "(11) 98888-1001", 2),
        ClientDto("cli_bruno", "Bruno Costa", "(11) 97777-2002", 0),
        ClientDto("cli_carla", "Carla Mendes", "(11) 96666-3003", 1),
        ClientDto("cli_diego", "Diego Souza", "(11) 95555-4004", 0),
    )
}
