package dev.thebjoredcraft.penonton.api.common

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import java.util.UUID

interface PenontonScope<T : PenontonPlayer<T>> {
    fun getPlayer(uuid: UUID): T?
    
    fun joinWatching(player: T)
    fun leaveWatching(player: T)
    
    fun addWatchablePlayer(player: T)
    fun removeWatchablePlayer(player: T)
}