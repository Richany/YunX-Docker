package com.yunx.app.ui

/** Headless server shim: Docker server does not show Compose GUI dialogs. */
object EngineInstallPrompt {
    enum class Reason { PREVIEW, MERGE }
    fun ask(reason: Reason): Boolean = false
}
