package com.example.pashuaahar

object NutritionCalculator {

    // Simple mocked logic for calculating feed based on target milk yield
    fun calculateRecipe(profile: CowProfile): FeedRecipe {
        // Base maintenance requirement based on weight (simplified)
        val baseMaize = profile.weightKg * 0.005 
        val baseCake = profile.weightKg * 0.002

        // Additional requirement based on milk yield
        val extraMaize = profile.targetYieldLiters * 0.3
        val extraCake = profile.targetYieldLiters * 0.15
        
        // 50g mineral mixture fixed per 10 liters
        val minerals = (profile.targetYieldLiters / 10.0) * 50.0 + 30.0

        return FeedRecipe(
            maizeKg = baseMaize + extraMaize,
            cottonseedCakeKg = baseCake + extraCake,
            mineralMixtureGrams = minerals
        )
    }

    // Mock cost tracker logic
    // Returns List of Pair(HomeMadeCost, MarketCost) over 5 months
    fun getCostComparison(): List<Pair<Float, Float>> {
        return listOf(
            Pair(1500f, 2200f),
            Pair(1550f, 2300f),
            Pair(1480f, 2250f),
            Pair(1600f, 2400f),
            Pair(1520f, 2350f)
        )
    }

    // Static list of offline Vet Tips
    fun getOfflineTips(): List<VetTip> {
        return listOf(
            VetTip("Clean Fodder Storage", "Keep fodder in a dry, elevated place to prevent fungus which causes aflatoxin poisoning in milk."),
            VetTip("Water Availability", "A lactating cow needs 60-80 liters of clean water daily. Ensure 24/7 access to fresh water."),
            VetTip("Deworming Schedule", "Deworm your cattle every 3-4 months to maintain appetite and milk production."),
            VetTip("Milking Hygiene", "Wash the udder with lukewarm water and dry with a clean cloth before milking to prevent mastitis.")
        )
    }
}
