package com.pulse.snakeGame.map

import com.pulse.snakeGame.data.Config
import org.bukkit.Material
import org.bukkit.block.BlockFace
import kotlin.random.Random

object FoodSpawner {
    var foodCount = 0

    fun spawnRandomFood() {
        val center = Config.mapCenter ?: return

        while (foodCount <= Config.qt) {
            val loc = center.clone().add(
                Random.nextInt(-Config.radius, Config.radius).toDouble(),
                0.1,
                Random.nextInt(-Config.radius, Config.radius).toDouble()
            )

            if (loc.block.getRelative(BlockFace.DOWN).type == Material.AIR) continue

            Food.spawn(loc)
            foodCount++
        }
    }
}