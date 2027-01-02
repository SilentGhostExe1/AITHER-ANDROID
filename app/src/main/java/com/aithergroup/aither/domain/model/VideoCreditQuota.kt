package com.aithergroup.aither.domain.model

data class VideoCreditQuota(
    val userId: String,
    val planId: String,
    val monthlyLimit: Int,
    val creditsUsed: Int,
    val periodStart: String,
    val periodEnd: String
) {
    val creditsRemaining: Int
        get() = (monthlyLimit - creditsUsed).coerceAtLeast(0)

    val isExhausted: Boolean
        get() = creditsRemaining == 0

    init {
        require(monthlyLimit >= 0)
        require(creditsUsed >= 0)
        require(periodStart.isNotBlank())
        require(periodEnd.isNotBlank())
    }
}
