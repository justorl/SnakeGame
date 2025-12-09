package com.pulse.snakeGame.commands

import com.pulse.snakeGame.data.Config
import com.pulse.snakeGame.map.FoodSpawner
import com.pulse.utilsLib.plugin.adventure.cmp
import dev.jorel.commandapi.CommandAPICommand
import dev.jorel.commandapi.arguments.IntegerArgument
import dev.jorel.commandapi.executors.PlayerCommandExecutor

object CoreCommand {
    fun register() {
        CommandAPICommand("snakegame")
            .withAliases("sg")
            .withSubcommands(
                CommandAPICommand("set")
                    .withSubcommands(
                        CommandAPICommand("mapcenter")
                            .executesPlayer(PlayerCommandExecutor { sender, args ->
                                Config.mapCenter = sender.location
                                sender.sendMessage("Установлен центр карты на вашую локацию".cmp())
                            }),
                        CommandAPICommand("radius")
                            .withArguments(IntegerArgument("radius", 0))
                            .executesPlayer(PlayerCommandExecutor { sender, args ->
                                val radius = args["radius"] as Int
                                Config.radius = radius
                                sender.sendMessage("Установлен радиус на $radius".cmp())
                            }),
                        CommandAPICommand("quantity")
                            .withArguments(IntegerArgument("quantity", 0))
                            .executesPlayer(PlayerCommandExecutor { sender, args ->
                                val qt = args["quantity"] as Int
                                Config.qt = qt
                                sender.sendMessage("Установлен куантити на $qt".cmp())
                            })
                    ),
                CommandAPICommand("spawn")
                    .executesPlayer(PlayerCommandExecutor { sender, args ->
                        FoodSpawner.spawnRandomFood()
                        sender.sendMessage("Заспавнено")
                    })
            )
            .register()
    }
}