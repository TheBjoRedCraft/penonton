package dev.thebjoredcraft.penonton.core.player

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import java.util.UUID

interface PenontonPlayerFactory<T, P : PenontonPlayer<T>> {
    fun createPlayer(uuid: UUID): P
}