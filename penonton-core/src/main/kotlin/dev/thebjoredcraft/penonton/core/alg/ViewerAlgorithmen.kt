package dev.thebjoredcraft.penonton.core.alg

import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import java.util.concurrent.ConcurrentHashMap

class ViewerAlgorithmen<T, P : PenontonPlayer<T>> {
    private val events = ConcurrentHashMap<Long, PenontonTriggerType<T, P>>()
    
    fun triggerFight(player: P, target: P) = events.put(System.currentTimeMillis(), PenontonTriggerType.Fight(player, target))
    fun triggerDamage(player: P) = events.put(System.currentTimeMillis(), PenontonTriggerType.Damage(player))
    
    fun invalidate(player: T) {
        events.entries.removeIf { (_, event) ->
            when (event) {
                is PenontonTriggerType.Fight -> event.aggressor == player || event.target == player
                is PenontonTriggerType.Damage -> event.player == player
            }
        }
    }
}