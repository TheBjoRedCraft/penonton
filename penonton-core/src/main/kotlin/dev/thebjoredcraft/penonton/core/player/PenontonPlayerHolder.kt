package dev.thebjoredcraft.penonton.core.player

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class PenontonPlayerHolder<T, P : PenontonPlayer<T>>(
    val factory: PenontonPlayerFactory<T, P>
) {
    private val players = ConcurrentHashMap.newKeySet<P>()
    fun getPlayer(uuid: UUID) = players.firstOrNull { it.uuid == uuid } ?: factory.createPlayer(uuid).also { 
        players.add(it)
    }
}