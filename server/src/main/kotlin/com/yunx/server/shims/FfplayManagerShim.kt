package com.yunx.app.data.preview

import java.io.File

/** Headless server shim: checks system PATH for ffmpeg on Linux, returns null if absent. */
object FfplayManager {
    fun locateFfmpeg(): File? = listOf("/usr/bin/ffmpeg", "/usr/local/bin/ffmpeg")
        .map { File(it) }
        .firstOrNull { it.isFile && it.canExecute() }
}
