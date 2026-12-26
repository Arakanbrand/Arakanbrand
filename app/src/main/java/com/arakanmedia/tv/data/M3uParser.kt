package com.arakanmedia.tv.data

object M3uParser {
    private val attrRegex = Regex("([a-zA-Z0-9_-]+)=\"([^\"]*)\"")

    fun parse(content: String): List<Channel> {
        val channels = mutableListOf<Channel>()
        val lines = content.lineSequence().map { it.trim() }.toList()

        var pendingName: String? = null
        var pendingLogo: String? = null
        var pendingGroup: String? = null
        var pendingId: String? = null
        var pendingUserAgent: String? = null
        var pendingReferrer: String? = null

        var index = 0
        for (line in lines) {
            if (line.isEmpty()) continue

            when {
                line.startsWith("#EXTINF:", ignoreCase = true) -> {
                    val attrs = mutableMapOf<String, String>()
                    attrRegex.findAll(line).forEach { match ->
                        attrs[match.groupValues[1].lowercase()] = match.groupValues[2].trim()
                    }
                    val commaIdx = line.lastIndexOf(',')
                    val displayName = if (commaIdx >= 0 && commaIdx < line.length - 1) {
                        line.substring(commaIdx + 1).trim()
                    } else {
                        attrs["tvg-name"]?.takeIf { it.isNotBlank() } ?: "Channel ${index + 1}"
                    }

                    pendingName = displayName
                    pendingLogo = attrs["tvg-logo"]?.takeIf { it.isNotBlank() }
                    pendingGroup = attrs["group-title"]?.takeIf { it.isNotBlank() } ?: "Movies"
                    pendingId = attrs["tvg-id"]?.takeIf { it.isNotBlank() }
                }

                line.startsWith("#EXTVLCOPT:http-user-agent=", ignoreCase = true) -> {
                    pendingUserAgent = line.substringAfter('=').trim().takeIf { it.isNotBlank() }
                }

                line.startsWith("#EXTVLCOPT:http-referrer=", ignoreCase = true) -> {
                    pendingReferrer = line.substringAfter('=').trim().takeIf { it.isNotBlank() }
                }

                line.startsWith("#") -> {
                    // Ignore other M3U metadata tags (#EXTM3U, #EXTGRP, etc.)
                }

                line.startsWith("http://", ignoreCase = true) ||
                    line.startsWith("https://", ignoreCase = true) -> {
                    val name = pendingName ?: "Stream ${index + 1}"
                    val id = pendingId ?: "${index}_${name.hashCode()}"
                    channels.add(
                        Channel(
                            id = id,
                            name = name,
                            url = line,
                            logoUrl = pendingLogo,
                            group = pendingGroup ?: "Movies",
                            userAgent = pendingUserAgent,
                            referrer = pendingReferrer
                        )
                    )
                    index++
                    pendingName = null
                    pendingLogo = null
                    pendingGroup = null
                    pendingId = null
                    pendingUserAgent = null
                    pendingReferrer = null
                }
            }
        }
        return channels
    }
}
