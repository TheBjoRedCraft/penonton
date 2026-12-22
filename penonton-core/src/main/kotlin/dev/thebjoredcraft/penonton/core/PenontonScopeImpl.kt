package dev.thebjoredcraft.penonton.core

import dev.thebjoredcraft.penonton.api.common.PenontonScope
import dev.thebjoredcraft.penonton.api.common.player.PenontonPlayer
import dev.thebjoredcraft.penonton.core.alg.ViewerAlgorithmen
import dev.thebjoredcraft.penonton.core.player.PenontonPlayerHolder

interface PenontonScopeImpl<T, P : PenontonPlayer<T>> : PenontonScope<T, P> {
    val viewerAlgorithmen: ViewerAlgorithmen<T, P>
    val penontonPlayerHolder: PenontonPlayerHolder<T, P>
}