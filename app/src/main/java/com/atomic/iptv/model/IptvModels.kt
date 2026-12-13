package com.atomic.iptv.model

import androidx.compose.ui.graphics.Color

enum class AccountType(val label: String) {
    XTREAM("XTREAM"),
    M3U_URL("M3U URL"),
    M3U_FILE("M3U FILE"),
    M3U_TXT("M3U TXT")
}

data class IptvAccount(
    val id: Int,
    val name: String,
    val type: AccountType,
    val serverUrl: String,
    val username: String = "",
    val password: String = "",
    val validity: String = "08/12/2027"
)

data class LiveChannel(
    val id: Int,
    val number: String,
    val name: String,
    val category: String,
    val currentProgram: String,
    val nextProgram: String,
    val progress: Float,
    val resolution: String,
    val streamUrl: String,
    val isFavorite: Boolean = false
)

data class MovieItem(
    val id: Int,
    val title: String,
    val genre: String,
    val year: Int,
    val duration: String,
    val rating: String,
    val quality: String,
    val ageRating: String,
    val audio: String,
    val subtitles: String,
    val director: String,
    val cast: String,
    val synopsis: String,
    val streamUrl: String,
    val accentStart: Color,
    val accentEnd: Color
)

data class EpisodeItem(
    val number: String,
    val title: String,
    val duration: String,
    val progress: Float,
    val streamUrl: String
)

data class SeriesItem(
    val id: Int,
    val title: String,
    val genre: String,
    val year: Int,
    val rating: String,
    val synopsis: String,
    val accentStart: Color,
    val accentEnd: Color,
    val seasons: Map<Int, List<EpisodeItem>>
)

data class PlayerSettings(
    val decoder: String = "Hardware (MediaCodec)",
    val bufferSize: String = "Médio (3s)",
    val aspectRatio: String = "16:9 (Padrão)",
    val vpnEnabled: Boolean = false,
    val vpnServer: String = "Brasil — São Paulo",
    val autoSyncOnLaunch: Boolean = true,
    val lastSyncLabel: String = "Hoje às 10:40"
)
