package com.aithergroup.aither.domain.model

data class PlanEntitlements(
    val planId: String,
    val monthlyVideoCredits: Int,
    val trialDays: Int = 0,

    // Null signifie non défini, pas illimité.
    val allowedModelIds: Set<String>? = null,
    val maxAttachmentsPerMessage: Int? = null,
    val maxFileSizeBytes: Long? = null,
    val monthlyFileOperations: Int? = null,
    val monthlyStorageBytes: Long? = null
) {
    init {
        require(planId.isNotBlank()) {
            "Plan ID cannot be blank"
        }
        require(monthlyVideoCredits >= 0) {
            "Video credits cannot be negative"
        }
        require(trialDays >= 0) {
            "Trial days cannot be negative"
        }
    }
}
