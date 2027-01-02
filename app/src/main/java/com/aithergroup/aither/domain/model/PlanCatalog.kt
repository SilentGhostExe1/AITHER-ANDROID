package com.aithergroup.aither.domain.model

object PlanCatalog {

    const val FREE = "FREE"
    const val PRO = "PRO"
    const val ULTRA = "ULTRA"
    const val PREMIUM = "PREMIUM"
    const val STUDIO = "STUDIO"

    val plans: List<PlanEntitlements> = listOf(
        PlanEntitlements(
            planId = FREE,
            monthlyVideoCredits = 0
        ),
        PlanEntitlements(
            planId = PRO,
            monthlyVideoCredits = 3
        ),
        PlanEntitlements(
            planId = ULTRA,
            monthlyVideoCredits = 5
        ),
        PlanEntitlements(
            planId = PREMIUM,
            monthlyVideoCredits = 12
        ),
        PlanEntitlements(
            planId = STUDIO,
            monthlyVideoCredits = 30
        )
    )

    private val plansById = plans.associateBy {
        it.planId
    }

    fun find(planId: String?): PlanEntitlements? {
        val normalizedId = planId
            ?.trim()
            ?.uppercase()
            ?: return null

        return plansById[normalizedId]
    }

    // Repli destiné à l'affichage uniquement.
    fun getOrFree(planId: String?): PlanEntitlements {
        return find(planId)
            ?: plansById.getValue(FREE)
    }
}
