package com.aithergroup.aither.domain.model

import com.aithergroup.aither.domain.repository.VideoQuotaRepository

class GetVideoQuotaUseCase(
    private val repository: VideoQuotaRepository
) {
    suspend operator fun invoke(
        userId: String
    ): Result<VideoCreditQuota> {
        if (userId.isBlank()) {
            return Result.failure(
                IllegalArgumentException("Invalid user ID")
            )
        }

        return repository.getQuota(userId)
    }
}
