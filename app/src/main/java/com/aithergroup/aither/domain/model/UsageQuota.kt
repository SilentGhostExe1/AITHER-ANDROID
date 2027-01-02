package com.aithergroup.aither.domain.model

data class UsageQuota(
    val userId: String,
    val planId: String,
    val operationLimit: Int?,
    val operationsUsed: Int,
    val storageLimitBytes: Long?,
    val storageUsedBytes: Long,
    val periodStart: String,
    val periodEnd: String
) {
    val remainingOperations: Int?
        get() = operationLimit?.let {
            (it - operationsUsed).coerceAtLeast(0)
        }

    val remainingStorageBytes: Long?
        get() = storageLimitBytes?.let {
            (it - storageUsedBytes).coerceAtLeast(0)
        }
}
