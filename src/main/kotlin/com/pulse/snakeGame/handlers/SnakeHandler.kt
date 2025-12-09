package com.pulse.snakeGame.handlers

import com.pulse.snakeGame.data.PlayerData
import com.pulse.snakeGame.data.PlayerData.updateAttributes
import com.pulse.snakeGame.map.FoodSpawner
import com.pulse.utilsLib.plugin.Instance.plugin
import com.pulse.utilsLib.plugin.adventure.cmp
import com.pulse.utilsLib.plugin.adventure.sound
import org.bukkit.Bukkit
import org.bukkit.attribute.Attribute
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerMoveEvent
import kotlin.collections.set

object SnakeHandler : Listener {
    fun register() = Bukkit.getPluginManager().registerEvents(this, plugin)

    @EventHandler
    fun onPlayerJoin(e: PlayerJoinEvent) {
        val player = e.player

        PlayerData.playerSizes[player] = 1 / 30.0
        player.updateAttributes()
        player.getAttribute(Attribute.JUMP_STRENGTH)!!.baseValue = 0.0
    }

    @EventHandler
    fun onPlayerDamage(e: EntityDamageByEntityEvent) {
        e.isCancelled = true
    }

    @EventHandler
    fun onPlayerMove(e: PlayerMoveEvent) {
        if (!e.hasChangedPosition()) return

        val player = e.player
        val loc = e.to

        val playerSize = PlayerData.playerSizes[player]!!
        val radius = (playerSize / 30).coerceIn(0.7, 3.0)

        val displays = loc.getNearbyEntities(radius, radius, radius).filterIsInstance<BlockDisplay>()
        val players = loc.getNearbyEntities(radius, radius, radius).filterIsInstance<Player>().filter { it != player }

        displays.forEach {
            PlayerData.playerSizes[player] = playerSize + 1
            player.updateAttributes()
            player.sendActionBar("Масса: <yellow>${PlayerData.playerSizes[player] ?: 0}".cmp(true))
            player.playSound("entity.generic.eat".sound())
            it.remove()
            FoodSpawner.foodCount--
            if (FoodSpawner.foodCount <= 0) {
                FoodSpawner.foodCount = 0
                FoodSpawner.spawnRandomFood()
            }
            player.sendMessage("<green>+1".cmp(true))
        }

        players.forEach { eated ->
            val eatedSize = PlayerData.playerSizes[eated]!!
            if (eatedSize > playerSize) return@forEach
            if (eatedSize < 5) return@forEach

            PlayerData.playerSizes[player] = playerSize + eatedSize
            player.updateAttributes()
            player.playSound("entity.generic.eat".sound())
            player.sendActionBar("Масса: <yellow>${PlayerData.playerSizes[player] ?: 0}".cmp(true))
            eated.damage(2000.0)
            FoodSpawner.foodCount--
            if (FoodSpawner.foodCount <= 0) {
                FoodSpawner.foodCount = 0
                FoodSpawner.spawnRandomFood()
            }
            player.sendMessage("<red>☠ ️${eated.name} +$eatedSize".cmp(true))
        }
    }

    @EventHandler
    fun onPlayerDie(e: PlayerDeathEvent) {
        val player = e.player
        PlayerData.playerSizes[player] = 1 / 30.0
        player.updateAttributes()
    }
}