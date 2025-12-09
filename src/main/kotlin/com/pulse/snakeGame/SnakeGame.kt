package com.pulse.snakeGame

import com.pulse.snakeGame.commands.CoreCommand
import com.pulse.snakeGame.data.PlayerData
import com.pulse.snakeGame.handlers.SnakeHandler
import com.pulse.utilsLib.plugin.PluginSetup
import com.pulse.utilsLib.plugin.adventure.cmp
import org.bukkit.Bukkit

class SnakeGame : PluginSetup("snakegame") {

    override fun onEnable() {
        // Plugin startup logic
        SnakeHandler.register()
        CoreCommand.register()

        Bukkit.getScheduler().runTaskTimer(this, Runnable {
            Bukkit.getOnlinePlayers().forEach {
                it.sendActionBar("Масса: <yellow>${PlayerData.playerSizes[it] ?: 0}".cmp(true))
            }
        }, 20L, 20L)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
