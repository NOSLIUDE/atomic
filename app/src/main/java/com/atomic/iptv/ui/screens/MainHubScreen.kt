package com.atomic.iptv.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atomic.iptv.theme.AtomicColors
import com.atomic.iptv.ui.components.AtomicBackdrop
import com.atomic.iptv.ui.components.AtomicEmblem
import com.atomic.iptv.viewmodel.AtomicViewModel

@Composable
fun MainHubScreen(
    vm: AtomicViewModel,
    onOpenCanais: () -> Unit,
    onOpenFilmes: () -> Unit,
    onOpenSeries: () -> Unit,
    onOpenContas: () -> Unit,
    onOpenConfig: () -> Unit
) {
    val acc = vm.activeAccount()

    AtomicBackdrop {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("10:40 AM", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Wifi, contentDescription = "Wi-Fi", tint = AtomicColors.PlasmaCyan)
                    IconButton(onClick = onOpenContas, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Rounded.People, contentDescription = "Contas", tint = Color.White)
                    }
                    IconButton(onClick = { vm.syncPlaylistNow() }, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Sincronizar", tint = AtomicColors.PlasmaCyan)
                    }
                }
                Text("04/12/2027", color = AtomicColors.TextSecondary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }

            Row(
                modifier = Modifier.weight(1f).fillMaxWidth().padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                HubTile3D(
                    title = "CANAIS",
                    subtitle = "TV ao Vivo • ${vm.channels.size} canais",
                    icon = Icons.Rounded.Tv,
                    accent = AtomicColors.PlasmaCyan,
                    onClick = onOpenCanais,
                    modifier = Modifier.weight(0.42f).fillMaxHeight()
                )

                Column(modifier = Modifier.weight(0.33f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    HubTile3D(
                        title = "FILMES",
                        subtitle = "Cases Blu-ray 3D • ${vm.movies.size}",
                        icon = Icons.Rounded.Movie,
                        accent = AtomicColors.QuantumIndigo,
                        onClick = onOpenFilmes,
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    )
                    HubTile3D(
                        title = "SÉRIES",
                        subtitle = "Box Blu-ray 3D • ${vm.series.size}",
                        icon = Icons.Rounded.VideoLibrary,
                        accent = AtomicColors.NebulaPurple,
                        onClick = onOpenSeries,
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    )
                }

                Column(modifier = Modifier.weight(0.25f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    HubTile3D(
                        title = "EPG",
                        subtitle = "Guia de TV",
                        icon = Icons.Rounded.CalendarMonth,
                        accent = AtomicColors.EmeraldOk,
                        onClick = onOpenCanais,
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    )
                    HubTile3D(
                        title = "CONFIGURAÇÕES",
                        subtitle = "Player, VPN & Rede",
                        icon = Icons.Rounded.Settings,
                        accent = Color(0xFF94A3B8),
                        onClick = onOpenConfig,
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(shape = RoundedCornerShape(8.dp), color = Color(0x2522D3EE), border = BorderStroke(1.dp, AtomicColors.BorderGlow)) {
                        Text(acc.name, color = AtomicColors.PlasmaCyan, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                    }
                    Text("EXPIRA EM: ${acc.validity}", color = AtomicColors.TextSecondary, fontSize = 12.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AtomicEmblem(size = 24.dp)
                    Text("ATOMIC", color = AtomicColors.PlasmaCyan, fontWeight = FontWeight.Black, fontSize = 15.sp, letterSpacing = 1.5.sp)
                }
            }
        }
    }
}

@Composable
private fun HubTile3D(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = AtomicColors.SurfaceDark,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        shadowElevation = 10.dp
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = accent.copy(alpha = 0.18f)) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.padding(10.dp).size(26.dp))
            }
            Column {
                Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                Text(subtitle, color = AtomicColors.TextSecondary, fontSize = 11.sp)
            }
        }
    }
}
