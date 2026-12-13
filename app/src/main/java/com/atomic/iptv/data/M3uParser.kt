package com.atomic.iptv.data

import com.atomic.iptv.model.LiveChannel

object M3uParser {
    fun parseM3uContent(content: String): List<LiveChannel> {
        val lines = content.lines()
        val result = mutableListOf<LiveChannel>()
        var pendingName = ""
        var pendingGroup = "Geral"
        var index = 1

        for (raw in lines) {
            val line = raw.trim()
            if (line.startsWith("#EXTINF", ignoreCase = true)) {
                val groupMatch = Regex("group-title=\"([^\"]*)\"").find(line)
                pendingGroup = groupMatch?.groupValues?.getOrNull(1)?.ifBlank { "Geral" } ?: "Geral"
                pendingName = line.substringAfterLast(",", "Canal $index").trim()
            } else if (line.startsWith("http://", true) || line.startsWith("https://", true)) {
                result.add(
                    LiveChannel(
                        id = 1000 + index,
                        number = index.toString().padStart(3, '0'),
                        name = pendingName.ifBlank { "Canal $index" },
                        category = pendingGroup,
                        currentProgram = "Transmissão Ao Vivo",
                        nextProgram = "Programação Contínua",
                        progress = 0.5f,
                        resolution = "FHD",
                        streamUrl = line
                    )
                )
                index++
                pendingName = ""
            }
        }
        return result
    }

    fun extractUrlsFromTxt(content: String): List<String> {
        val regex = Regex("https?://[^\\s\"'<>]+")
        return regex.findAll(content).map { it.value }.distinct().toList()
    }
}
