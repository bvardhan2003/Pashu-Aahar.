package com.example.pashuaahar

data class CowProfile(
    val breed: String,
    val weightKg: Double,
    val targetYieldLiters: Double
)

data class FeedRecipe(
    val maizeKg: Double,
    val cottonseedCakeKg: Double,
    val mineralMixtureGrams: Double
) {
    override fun toString(): String {
        return "Mix ${"%.1f".format(maizeKg)}kg Maize + ${"%.1f".format(cottonseedCakeKg)}kg Cottonseed Cake + ${"%.0f".format(mineralMixtureGrams)}g Mineral Mixture"
    }
}

data class VetTip(
    val title: String,
    val description: String,
    val videoUrl: String? = null
)
