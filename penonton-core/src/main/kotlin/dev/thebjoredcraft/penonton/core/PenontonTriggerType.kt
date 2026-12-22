package dev.thebjoredcraft.penonton.core

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer

sealed interface PenontonTriggerType <T: PenontonPlayer<T>> {
    data class Fight<T: PenontonPlayer<T>>(val aggressor: T, val target: T) : PenontonTriggerType<T>
    data class Damage<T: PenontonPlayer<T>>(val player: T) : PenontonTriggerType<T>
}