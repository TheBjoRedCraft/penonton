package dev.thebjoredcraft.penonton.api.common

import dev.thebjoredcraft.kcoms.api.common.services.requiredService
import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import java.util.UUID

interface PenontonScope<T, P : PenontonPlayer<T>> {
    fun getPlayer(uuid: UUID): P?
    
    fun joinWatching(player: P)
    fun leaveWatching(player: P)
    
    fun addWatchablePlayer(player: P)
    fun removeWatchablePlayer(player: P)
}