package dev.thebjoredcraft.penonton.runtime.paper.player

import dev.thebjoredcraft.penonton.api.paper.PaperPenontonPlayer
import dev.thebjoredcraft.penonton.core.player.PenontonPlayerFactory
import org.bukkit.entity.Player
import java.util.UUID

object PaperPenontonPlayerFactoryImpl : PenontonPlayerFactory<Player, PaperPenontonPlayer>  {
    override fun createPlayer(uuid: UUID) = PaperPenontonPlayer(uuid)
}