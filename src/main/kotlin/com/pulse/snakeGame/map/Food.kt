package com.pulse.snakeGame.map

import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.EntityType
import kotlin.random.Random

object Food {
    fun spawn(loc: Location) {
        val entity = loc.world.spawnEntity(loc, EntityType.BLOCK_DISPLAY) as BlockDisplay
        entity.block = Material.LIME_CONCRETE_POWDER.createBlockData()

        val transform = entity.transformation
        transform.scale.x = 0.3f
        transform.scale.y = 0.3f
        transform.scale.z = 0.3f
        transform.rightRotation.rotateLocalX(Random.nextDouble(0.0, 20.0).toFloat())
        transform.rightRotation.rotateLocalZ(Random.nextDouble(0.0, 20.0).toFloat())
        entity.transformation = transform
    }
}