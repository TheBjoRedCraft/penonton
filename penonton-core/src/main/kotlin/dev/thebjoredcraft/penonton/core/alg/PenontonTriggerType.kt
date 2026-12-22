package dev.thebjoredcraft.penonton.core.alg

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer

sealed interface PenontonTriggerType <T, P : PenontonPlayer<T>> {
    data class Fight<T, P : PenontonPlayer<T>>(val aggressor: P, val target: P) : PenontonTriggerType<T, P>
    data class Damage<T, P : PenontonPlayer<T>>(val player: P) : PenontonTriggerType<T, P>
}