package com.arakanmedia.tv.data

import com.arakanmedia.tv.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

class PlaylistRepository(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()
) {
    suspend fun fetchChannels(
        playlistUrl: String = BuildConfig.DEFAULT_M3U_URL
    ): Result<List<Channel>> = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(playlistUrl)
                .header("User-Agent", "ArakanMedia/1.0 (AndroidTV)")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext Result.failure(
                        IOException("HTTP ${response.code}: Unable to load playlist")
                    )
                }
                val body = response.body?.string().orEmpty()
                val channels = M3uParser.parse(body)
                if (channels.isEmpty()) {
                    Result.failure(IOException("No playable channels found in playlist"))
                } else {
                    Result.success(channels)
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
