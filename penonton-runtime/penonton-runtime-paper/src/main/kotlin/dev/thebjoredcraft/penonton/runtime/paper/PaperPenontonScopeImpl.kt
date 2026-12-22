package dev.thebjoredcraft.penonton.runtime.paper

import dev.thebjoredcraft.penonton.api.paper.PaperPenontonPlayer
import dev.thebjoredcraft.penonton.core.PenontonScopeImpl
import dev.thebjoredcraft.penonton.core.alg.ViewerAlgorithmen
import dev.thebjoredcraft.penonton.core.player.PenontonPlayerHolder
import dev.thebjoredcraft.penonton.runtime.paper.player.PaperPenontonPlayerFactoryImpl
import org.bukkit.entity.Player
import java.util.UUID

class PaperPenontonScopeImpl : PenontonScopeImpl<Player, PaperPenontonPlayer> {
    override val viewerAlgorithmen = ViewerAlgorithmen<Player, PaperPenontonPlayer>()
    override val penontonPlayerHolder = PenontonPlayerHolder(PaperPenontonPlayerFactoryImpl)

    override fun getPlayer(uuid: UUID) = penontonPlayerHolder.getPlayer(uuid)
    override fun joinWatching(player: PaperPenontonPlayer) {
        TODO("Not yet implemented")
    }

    override fun leaveWatching(player: PaperPenontonPlayer) {
        TODO("Not yet implemented")
    }

    override fun addWatchablePlayer(player: PaperPenontonPlayer) {
        TODO("Not yet implemented")
    }

    override fun removeWatchablePlayer(player: PaperPenontonPlayer) {
        TODO("Not yet implemented")
    }
}