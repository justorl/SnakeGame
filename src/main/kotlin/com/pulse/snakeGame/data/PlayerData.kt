package com.pulse.snakeGame.data

import org.bukkit.attribute.Attribute
import org.bukkit.entity.Player

object PlayerData {
    val playerSizes = mutableMapOf<Player, Double>()

    fun Player.updateAttributes() {
        val size = playerSizes[this]!!
        getAttribute(Attribute.SCALE)!!.baseValue = size / 30
        getAttribute(Attribute.MOVEMENT_SPEED)!!.baseValue = (0.2 - (size / 600)).coerceAtLeast(0.02)
    }
}