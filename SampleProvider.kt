package com.mcstream.extensions.sample

/**
 * Illustrative API contract for future MCStream provider integrations.
 *
 * This interface is a compile-time sample only. The Android app does not
 * currently discover, install, or execute implementations of this interface.
 */
interface McStreamProvider {
    val id: String
    val displayName: String

    suspend fun search(query: String): List<MediaItem>
}

data class MediaItem(
    val id: String,
    val title: String,
    val url: String,
    val description: String? = null
)

/** A harmless example implementation returning no remote content. */
class SampleProvider : McStreamProvider {
    override val id: String = "sample.provider"
    override val displayName: String = "Sample Provider"

    override suspend fun search(query: String): List<MediaItem> = emptyList()
}
