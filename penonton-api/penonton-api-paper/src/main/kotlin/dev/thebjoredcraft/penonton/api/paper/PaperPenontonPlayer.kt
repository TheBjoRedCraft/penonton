package dev.thebjoredcraft.penonton.api.paper

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import org.bukkit.Bukkit
import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.entity.Player
import java.util.UUID
import java.util.concurrent.CompletableFuture

class PaperPenontonPlayer(
    override val uuid: UUID
) : PenontonPlayer<Player> {
    var lastLocation: Location? = null
    var previousGameMode: GameMode? = null
    
    override val name by lazy {
        getPlayer()?.name ?: error("Player with UUID $uuid is not online.")
    }

    override fun getPlayer(): Player? = Bukkit.getPlayer(uuid)

    override fun spectate(target: Player): CompletableFuture<Void> {
        val player = getPlayer() ?: error("Player with UUID $uuid is not online.")
        
        previousGameMode = player.gameMode
        lastLocation = player.location
        
        player.gameMode = GameMode.SPECTATOR
        
        return player.teleportAsync(target.location).thenRun {
            player.spectatorTarget = target
        }
    }

    override fun unSpectate(): CompletableFuture<Boolean> {
        val player = getPlayer() ?: error("Player with UUID $uuid is not online.")
        
        player.gameMode = previousGameMode ?: error("Previous game mode is not set for player with UUID $uuid.")
        return player.teleportAsync(lastLocation ?: error("Last location is not set for player with UUID $uuid."))
    }
}