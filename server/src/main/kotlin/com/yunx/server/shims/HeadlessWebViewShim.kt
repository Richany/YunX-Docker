package com.yunx.app.data.network.video

/** Headless server shim: JCEF Chromium is unavailable in Docker, fall back gracefully. */
object HeadlessWebView {
    suspend fun loadAndExtract(
        url: String,
        userAgent: String,
        readyCheckJs: String,
        extractJs: String,
        timeoutMs: Long = 25_000L,
        pollIntervalMs: Long = 120L,
        extraDocumentStartJs: List<String> = emptyList()
    ): String? = null
}
