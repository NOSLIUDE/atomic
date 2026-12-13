package com.atomic.iptv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.atomic.iptv.theme.AtomicTheme
import com.atomic.iptv.ui.screens.*
import com.atomic.iptv.viewmodel.AtomicViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AtomicTheme {
                val nav = rememberNavController()
                val vm: AtomicViewModel = viewModel()

                NavHost(navController = nav, startDestination = "splash") {
                    composable("splash") {
                        SplashScreen(onStart = { nav.navigate("account_select") })
                    }
                    composable("account_select") {
                        DashboardAccountScreen(
                            vm = vm,
                            onSelectXtream = { nav.navigate("xtream") },
                            onSelectM3uUrl = { nav.navigate("m3u_url") },
                            onSelectM3uFile = { nav.navigate("m3u_file") },
                            onSelectTxtListas = { nav.navigate("txt_listas") },
                            onOpenContas = { nav.navigate("contas") }
                        )
                    }
                    composable("xtream") {
                        XtreamConnectScreen(vm, onBack = { nav.popBackStack() }, onConnected = { nav.navigate("home") })
                    }
                    composable("m3u_url") {
                        M3uUrlConnectScreen(vm, onBack = { nav.popBackStack() }, onConnected = { nav.navigate("home") })
                    }
                    composable("m3u_file") {
                        M3uFileConnectScreen(vm, onBack = { nav.popBackStack() }, onConnected = { nav.navigate("home") })
                    }
                    composable("txt_listas") {
                        TxtListasConnectScreen(vm, onBack = { nav.popBackStack() }, onImported = { nav.navigate("contas") })
                    }
                    composable("contas") {
                        ContasScreen(vm, onNewAccount = { nav.navigate("account_select") }, onOpenHome = { nav.navigate("home") })
                    }
                    composable("home") {
                        MainHubScreen(
                            vm = vm,
                            onOpenCanais = { nav.navigate("canais") },
                            onOpenFilmes = { nav.navigate("filmes") },
                            onOpenSeries = { nav.navigate("series") },
                            onOpenContas = { nav.navigate("contas") },
                            onOpenConfig = { nav.navigate("config") }
                        )
                    }
                    composable("canais") {
                        ChannelsScreen(vm, onBack = { nav.popBackStack() }, onFullscreenPlay = { nav.navigate("player") })
                    }
                    composable("filmes") {
                        FilmesPrincipalScreen(vm, onBack = { nav.popBackStack() }, onOpenMovieDetail = { id ->
                            vm.selectedMovieId = id
                            nav.navigate("filme_detalhe")
                        })
                    }
                    composable("filme_detalhe") {
                        FilmeDetalheScreen(vm, onBack = { nav.popBackStack() }, onPlayMovie = { nav.navigate("player") })
                    }
                    composable("series") {
                        SeriesPrincipalScreen(vm, onBack = { nav.popBackStack() }, onOpenSeriesDetail = { id ->
                            vm.selectedSeriesId = id
                            vm.selectedSeason = 1
                            nav.navigate("serie_detalhe")
                        })
                    }
                    composable("serie_detalhe") {
                        SerieDetalheScreen(vm, onBack = { nav.popBackStack() }, onPlayEpisode = { nav.navigate("player") })
                    }
                    composable("config") {
                        ConfigScreen(
                            vm = vm,
                            onBack = { nav.popBackStack() },
                            onOpenContas = { nav.navigate("contas") },
                            onAddAccount = { nav.navigate("account_select") }
                        )
                    }
                    composable("player") {
                        PlayerScreen(vm, onBack = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}
