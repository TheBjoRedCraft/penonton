package dev.thebjoredcraft.penonton.api.common.player

import java.util.UUID
import java.util.concurrent.CompletableFuture

interface PenontonPlayer<T> {
    val uuid: UUID
    val name: String
    
    fun getPlayer(): T?
    
    fun spectate(target: T): CompletableFuture<Void>
    fun unSpectate(): CompletableFuture<Boolean>
}