package com.ouazzaniapps.felixquest.enemy

import kotlinx.serialization.Serializable

@Serializable
data class Enemy(
    val name: String,
    val hp: Int,
    val maxHp: Int,
    val level: Int,
    val attack: Int,
    val defense: Int,
    val goldReward: Int,
    val xpReward: Int,
    val shadowWidth: Int = 45,
    val dodgeChance: Int = 15,
    val critChance: Int = 15,
    val wutCritChance: Int = critChance
) {
    val currentCritChance: Int
        get() = if (hp <= maxHp / 2) wutCritChance else critChance
}
