package com.mcstream.extensions.sample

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

class SampleProvider : McStreamProvider {
    override val id = "sample.provider"
    override val displayName = "Sample Provider"

    override suspend fun search(query: String): List<MediaItem> = emptyList()
}
