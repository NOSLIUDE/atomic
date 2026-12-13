package com.atomic.iptv.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atomic.iptv.data.M3uParser
import com.atomic.iptv.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class AtomicViewModel : ViewModel() {

    val accounts = mutableStateListOf(
        IptvAccount(1, "ATOMIC", AccountType.XTREAM, "http://srv-atomic.tv:8080", "atomic_vip", "123456", "01/12/2027"),
        IptvAccount(2, "ATOMIC 1", AccountType.M3U_URL, "http://lista1.atomic.tv/get.m3u8", validity = "02/01/2030"),
        IptvAccount(3, "ATOMIC 2", AccountType.M3U_FILE, "canais_hd.m3u8", validity = "03/02/2030"),
        IptvAccount(4, "ATOMIC 3", AccountType.XTREAM, "http://backup.atomic.tv:80", "atomic_03", "654321", "03/04/2027"),
        IptvAccount(5, "ATOMIC 4", AccountType.M3U_TXT, "http://servidor.get.php/user/pass", "txt_import", "pass", "05/06/2028")
    )

    var activeAccountIndex by mutableStateOf(0)
    var selectedAccountDetailIndex by mutableStateOf(0)

    val channels = mutableStateListOf(
        LiveChannel(1, "001", "SportTV 1 HD", "Esportes", "Brasileirão: Pré-Jogo", "Jornal do Esporte", 0.68f, "FHD 60fps", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", true),
        LiveChannel(2, "002", "ESPN Brasil", "Esportes", "SportsCenter Ao Vivo", "Liga dos Campeões", 0.42f, "FHD", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", true),
        LiveChannel(3, "010", "CineMax Action", "Filmes & Séries", "Horizonte de Eventos", "A Última Missão", 0.55f, "4K", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", false),
        LiveChannel(4, "011", "Telecine Premium", "Filmes & Séries", "O Código do Tempo", "Bastidores Cinema", 0.25f, "FHD", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", true),
        LiveChannel(5, "020", "CNN Brasil 24h", "Notícias", "Edição da Noite", "Análise Econômica", 0.80f, "HD", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", false),
        LiveChannel(6, "030", "Discovery World", "Documentários", "Planeta Oceano", "Engenharia Extrema", 0.60f, "4K", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", false),
        LiveChannel(7, "040", "Cartoon Network", "Infantil", "Aventuras no Espaço", "Liga Animada", 0.50f, "HD", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", false)
    )

    val movies = mutableStateListOf(
        MovieItem(1, "Órbita Zero", "Ficção", 2026, "2h 14m", "8.7", "4K UHD", "14+", "PT-BR / EN 5.1", "Português, Inglês", "Lucas Andrade", "Marina Costa, Rafael Lima", "Uma tripulação em órbita precisa restaurar a estação antes que o sinal com a Terra seja perdido para sempre.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFF0E7490), Color(0xFF1E1B4B)),
        MovieItem(2, "Protocolo Sombra", "Ação", 2025, "1h 58m", "8.2", "FHD", "16+", "PT-BR / EN", "Português", "Carlos Mendes", "Bruno Dias, Camila Rocha", "Um ex-analista descobre uma rede clandestina operando dentro dos servidores de segurança nacional.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFFBE123C), Color(0xFF0F172A)),
        MovieItem(3, "Cidade de Vidro", "Suspense", 2026, "2h 05m", "8.5", "4K UHD", "14+", "PT-BR 5.1", "Português, Espanhol", "Ana Beatriz", "Thiago Nogueira, Clara Alves", "Um detetive investiga desaparecimentos ligados a um edifício inteligente recém-inaugurado.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFFB45309), Color(0xFF0F172A)),
        MovieItem(4, "Guardiões do Vale", "Animação", 2025, "1h 42m", "8.9", "FHD", "Livre", "PT-BR / EN", "Português", "Pedro Vasconcelos", "Júlia Reis, Mateus Silva", "Pequenas criaturas da floresta unem forças para proteger sua nascente de uma tempestade mágica.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFF047857), Color(0xFF0F172A)),
        MovieItem(5, "Vetor 9", "Ficção", 2024, "2h 08m", "7.9", "FHD", "12+", "PT-BR / EN", "Português, Inglês", "André Farias", "Diego Moura, Sofia Pires", "Pilotos de corrida quântica disputam o circuito interplanetário mais perigoso da galáxia.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFF6D28D9), Color(0xFF0F172A)),
        MovieItem(6, "Resgate no Ártico", "Ação", 2025, "1h 52m", "8.0", "4K UHD", "14+", "PT-BR 5.1", "Português", "Marcos Prado", "Rodrigo Teixeira, Paula Gomes", "Uma equipe de resgate enfrenta temperaturas extremas para salvar pesquisadores presos no gelo.", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", Color(0xFF0369A1), Color(0xFF0F172A))
    )

    val series = mutableStateListOf(
        SeriesItem(
            1, "Projeto Nexus", "Sci-Fi", 2026, "9.0",
            "Engenheiros constroem a primeira rede neural global, mas percebem que ela começou a prever decisões humanas.",
            Color(0xFF0E7490), Color(0xFF312E81),
            mapOf(
                1 to listOf(
                    EpisodeItem("01", "O Primeiro Sinal", "48m", 1.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("02", "Arquitetura Oculta", "45m", 1.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("03", "Ponto de Ruptura", "52m", 0.65f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("04", "Horizonte Binário", "49m", 0.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")
                ),
                2 to listOf(
                    EpisodeItem("01", "Reinicialização", "50m", 0.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("02", "Ecos da Rede", "47m", 0.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")
                )
            )
        ),
        SeriesItem(
            2, "Distrito Central", "Drama", 2025, "8.6",
            "Bastidores de uma redação de jornalismo investigativo durante a maior crise política da década.",
            Color(0xFFB45309), Color(0xFF1E1B4B),
            mapOf(
                1 to listOf(
                    EpisodeItem("01", "Fonte Anônima", "54m", 1.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("02", "Edição Extra", "51m", 0.30f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")
                )
            )
        ),
        SeriesItem(
            3, "Operação Atlântico", "Ação", 2026, "8.4",
            "Força-tarefa marítima combate rotas ilegais no litoral brasileiro.",
            Color(0xFFBE123C), Color(0xFF1E1B4B),
            mapOf(
                1 to listOf(
                    EpisodeItem("01", "Maré Alta", "44m", 0.80f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"),
                    EpisodeItem("02", "Porto Seguro", "46m", 0.0f, "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")
                )
            )
        )
    )

    val movieWatchlist = mutableStateListOf(1)
    var selectedMovieId by mutableStateOf(1)
    var selectedSeriesId by mutableStateOf(1)
    var selectedSeason by mutableStateOf(1)
    var selectedChannelId by mutableStateOf(1)
    var playerTitle by mutableStateOf("SportTV 1 HD")
    var playerStreamUrl by mutableStateOf("https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")

    var settings by mutableStateOf(PlayerSettings())
    var speedDownloadMbps by mutableStateOf(148.6)
    var speedPingMs by mutableStateOf(14)
    var speedJitterMs by mutableStateOf(3)
    var isTestingSpeed by mutableStateOf(false)

    val txtExtractedUrls = mutableStateListOf(
        "http://servidor.get.php/username/password",
        "http://backup.get.php/user2/pass2"
    )

    fun activeAccount(): IptvAccount = accounts.getOrElse(activeAccountIndex) { accounts.first() }

    fun addXtreamAccount(host: String, user: String, pass: String) {
        val nextId = (accounts.maxOfOrNull { it.id } ?: 0) + 1
        accounts.add(0, IptvAccount(nextId, "ATOMIC $nextId", AccountType.XTREAM, host, user, pass))
        activeAccountIndex = 0
    }

    fun addM3uUrlAccount(url: String, name: String) {
        val nextId = (accounts.maxOfOrNull { it.id } ?: 0) + 1
        accounts.add(0, IptvAccount(nextId, name.ifBlank { "LISTA $nextId" }, AccountType.M3U_URL, url))
        activeAccountIndex = 0
    }

    fun importM3uFile(fileName: String, content: String) {
        val parsed = M3uParser.parseM3uContent(content)
        if (parsed.isNotEmpty()) {
            channels.clear()
            channels.addAll(parsed)
            selectedChannelId = parsed.first().id
        }
        val nextId = (accounts.maxOfOrNull { it.id } ?: 0) + 1
        accounts.add(0, IptvAccount(nextId, fileName, AccountType.M3U_FILE, fileName))
        activeAccountIndex = 0
    }

    fun parseTxtFile(content: String) {
        val urls = M3uParser.extractUrlsFromTxt(content)
        if (urls.isNotEmpty()) {
            txtExtractedUrls.clear()
            txtExtractedUrls.addAll(urls)
        }
    }

    fun importSelectedTxtUrls(urls: List<String>) {
        urls.forEach { u ->
            val nextId = (accounts.maxOfOrNull { it.id } ?: 0) + 1
            accounts.add(IptvAccount(nextId, "TXT $nextId", AccountType.M3U_TXT, u))
        }
    }

    fun removeAccount(index: Int) {
        if (accounts.size > 1 && index in accounts.indices) {
            accounts.removeAt(index)
            selectedAccountDetailIndex = 0
            activeAccountIndex = 0
        }
    }

    fun toggleChannelFavorite(id: Int) {
        val idx = channels.indexOfFirst { it.id == id }
        if (idx >= 0) {
            channels[idx] = channels[idx].copy(isFavorite = !channels[idx].isFavorite)
        }
    }

    fun toggleWatchlist(movieId: Int) {
        if (movieWatchlist.contains(movieId)) movieWatchlist.remove(movieId) else movieWatchlist.add(movieId)
    }

    fun startPlayback(title: String, url: String) {
        playerTitle = title
        playerStreamUrl = url
    }

    fun runSpeedTest() {
        if (isTestingSpeed) return
        isTestingSpeed = true
        viewModelScope.launch {
            delay(900)
            speedDownloadMbps = ((110 + Random.nextDouble() * 85) * 10).toInt() / 10.0
            speedPingMs = Random.nextInt(9, 24)
            speedJitterMs = Random.nextInt(1, 6)
            isTestingSpeed = false
        }
    }

    fun syncPlaylistNow() {
        settings = settings.copy(lastSyncLabel = "Agora mesmo (100%)")
    }
}
