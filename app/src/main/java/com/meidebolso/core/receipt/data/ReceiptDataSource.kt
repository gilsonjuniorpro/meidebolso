package com.meidebolso.core.receipt.data

import com.meidebolso.core.receipt.data.dto.ListReceiptsResponseDto
import com.meidebolso.core.receipt.data.dto.ReceiptDto

interface ReceiptDataSource {
    suspend fun listReceipts(): ListReceiptsResponseDto
    suspend fun createReceipt(receipt: ReceiptDto): ReceiptDto
}
