package com.meidebolso.core.receipt.data.mock

import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.receipt.data.ReceiptDataSource
import com.meidebolso.core.receipt.data.dto.ListReceiptsResponseDto
import com.meidebolso.core.receipt.data.dto.ReceiptDto
import java.util.concurrent.CopyOnWriteArrayList
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockReceiptApi @Inject constructor(
    private val networkSimulator: DemoNetworkSimulator,
) : ReceiptDataSource {
    private val receipts = CopyOnWriteArrayList(ReceiptSeed.receipts)

    override suspend fun listReceipts(): ListReceiptsResponseDto = networkSimulator.run {
        ListReceiptsResponseDto(receipts = receipts.toList())
    }

    override suspend fun createReceipt(receipt: ReceiptDto): ReceiptDto = networkSimulator.run {
        receipts.add(0, receipt)
        receipt
    }

    fun resetToSeed() {
        receipts.clear()
        receipts.addAll(ReceiptSeed.receipts)
    }
}
