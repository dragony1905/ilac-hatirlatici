package com.dragony.ilachatirlatici

/** İlaç türleri ve simgeleri */
object MedType {
    val keys = listOf("pill", "capsule", "syrup", "drops", "injection", "cream", "inhaler", "vitamin")

    fun icon(key: String): Int = when (key) {
        "capsule" -> R.drawable.med_capsule
        "syrup" -> R.drawable.med_syrup
        "drops" -> R.drawable.med_drops
        "injection" -> R.drawable.med_injection
        "cream" -> R.drawable.med_cream
        "inhaler" -> R.drawable.med_inhaler
        "vitamin" -> R.drawable.med_vitamin
        else -> R.drawable.med_pill
    }

    fun label(key: String): Int = when (key) {
        "capsule" -> R.string.type_capsule
        "syrup" -> R.string.type_syrup
        "drops" -> R.string.type_drops
        "injection" -> R.string.type_injection
        "cream" -> R.string.type_cream
        "inhaler" -> R.string.type_inhaler
        "vitamin" -> R.string.type_vitamin
        else -> R.string.type_pill
    }
}
