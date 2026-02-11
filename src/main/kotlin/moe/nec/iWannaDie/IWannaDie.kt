package moe.nec.iWannaDie

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.commands.Commands.literal
import net.minecraft.network.chat.Component

class IWannaDie : ModInitializer {

    override fun onInitialize() {
        CommandRegistrationCallback.EVENT.register { dispatcher, registry, selection ->
            dispatcher.register(literal("suicide").executes { context ->
                if (!context.source.isPlayer) {
                    context.source.sendFailure(Component.literal("This command can only be executed by a player."))
                    return@executes 0
                }

                val player = context.source.player ?: return@executes 0
                player.kill(player.level())
                1
            })
        }
    }
}
