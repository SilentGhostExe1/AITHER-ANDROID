package com.aithergroup.aither.domain.repository

import com.aithergroup.aither.domain.model.VideoCreditQuota

interface VideoQuotaRepository {
    suspend fun getQuota(
        userId: String
    ): Result<VideoCreditQuota>
}
