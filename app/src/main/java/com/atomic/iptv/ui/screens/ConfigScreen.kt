package com.atomic.iptv.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atomic.iptv.theme.AtomicColors
import com.atomic.iptv.ui.components.AtomicBackdrop
import com.atomic.iptv.ui.components.AtomicButton3D
import com.atomic.iptv.ui.components.AtomicPanel3D
import com.atomic.iptv.viewmodel.AtomicViewModel

@Composable
fun ConfigScreen(
    vm: AtomicViewModel,
    onBack: () -> Unit,
    onOpenContas: () -> Unit,
    onAddAccount: () -> Unit
) {
    var activeTab by remember { mutableStateOf("Contas") }
    val tabs = listOf("Contas", "Player", "Teste de Velocidade", "VPN", "Atualização da Lista")
    val acc = vm.activeAccount()

    AtomicBackdrop {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = onBack) { Text("← Voltar", color = Color.White, fontSize = 12.sp) }
                    Text("CONFIGURAÇÕES", color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
                Text("${acc.name} • Online", color = AtomicColors.EmeraldOk, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }

            Row(modifier = Modifier.weight(1f).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                AtomicPanel3D(modifier = Modifier.weight(0.32f).fillMaxHeight()) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        tabs.forEach { t ->
                            val sel = t == activeTab
                            Surface(
                                onClick = { activeTab = t },
                                shape = RoundedCornerShape(10.dp),
                                color = if (sel) AtomicColors.PlasmaCyan else Color(0xFF0F172A)
                            ) {
                                Text(
                                    t,
                                    color = if (sel) Color(0xFF020617) else Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                                )
                            }
                        }
                    }
                }

                AtomicPanel3D(modifier = Modifier.weight(0.68f).fillMaxHeight()) {
                    when (activeTab) {
                        "Contas" -> {
                            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("Contas Conectadas", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text("Ativa: ${acc.name} (${acc.type.label})", color = AtomicColors.PlasmaCyan, fontSize = 13.sp)
                                    Text("Servidor: ${acc.serverUrl}", color = AtomicColors.TextSecondary, fontSize = 12.sp)
                                    Text("Validade: ${acc.validity}", color = AtomicColors.EmeraldOk, fontSize = 12.sp)
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    AtomicButton3D(text = "GERENCIAR CONTAS (${vm.accounts.size})", onClick = onOpenContas, modifier = Modifier.weight(1f))
                                    OutlinedButton(onClick = onAddAccount, modifier = Modifier.weight(1f), border = BorderStroke(1.dp, AtomicColors.PlasmaCyan)) {
                                        Text("+ NOVA CONTA", color = AtomicColors.PlasmaCyan, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                        "Player" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                Text("Configurações do Player (Media3)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("Decodificador de Vídeo", color = AtomicColors.TextSecondary, fontSize = 12.sp)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Hardware (MediaCodec)", "Software (FFmpeg)").forEach { dec ->
                                        val sel = vm.settings.decoder == dec
                                        OutlinedButton(
                                            onClick = { vm.settings = vm.settings.copy(decoder = dec) },
                                            border = BorderStroke(1.dp, if (sel) AtomicColors.PlasmaCyan else Color(0xFF334155))
                                        ) { Text(dec, color = if (sel) AtomicColors.PlasmaCyan else Color.White, fontSize = 11.sp) }
                                    }
                                }
                                Text("Tamanho do Buffer", color = AtomicColors.TextSecondary, fontSize = 12.sp)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Baixo (1s)", "Médio (3s)", "Alto (8s)").forEach { buf ->
                                        val sel = vm.settings.bufferSize == buf
                                        OutlinedButton(
                                            onClick = { vm.settings = vm.settings.copy(bufferSize = buf) },
                                            border = BorderStroke(1.dp, if (sel) AtomicColors.PlasmaCyan else Color(0xFF334155))
                                        ) { Text(buf, color = if (sel) AtomicColors.PlasmaCyan else Color.White, fontSize = 11.sp) }
                                    }
                                }
                            }
                        }
                        "Teste de Velocidade" -> {
                            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("Teste de Velocidade da Internet", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        AtomicPanel3D(modifier = Modifier.weight(1f)) {
                                            Text("DOWNLOAD", color = AtomicColors.TextSecondary, fontSize = 10.sp)
                                            Text(if (vm.isTestingSpeed) "..." else "${vm.speedDownloadMbps} Mbps", color = AtomicColors.PlasmaCyan, fontSize = 20.sp, fontWeight = FontWeight.Black)
                                        }
                                        AtomicPanel3D(modifier = Modifier.weight(1f)) {
                                            Text("PING", color = AtomicColors.TextSecondary, fontSize = 10.sp)
                                            Text(if (vm.isTestingSpeed) "..." else "${vm.speedPingMs} ms", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                                        }
                                        AtomicPanel3D(modifier = Modifier.weight(1f)) {
                                            Text("JITTER", color = AtomicColors.TextSecondary, fontSize = 10.sp)
                                            Text(if (vm.isTestingSpeed) "..." else "${vm.speedJitterMs} ms", color = AtomicColors.EmeraldOk, fontSize = 20.sp, fontWeight = FontWeight.Black)
                                        }
                                    }
                                }
                                AtomicButton3D(
                                    text = if (vm.isTestingSpeed) "TESTANDO..." else "▶ INICIAR TESTE DE VELOCIDADE",
                                    onClick = { vm.runSpeedTest() },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        "VPN" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text("Proteção VPN Integrada", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Switch(checked = vm.settings.vpnEnabled, onCheckedChange = { vm.settings = vm.settings.copy(vpnEnabled = it) })
                                }
                                listOf("Brasil — São Paulo", "EUA — Miami", "Portugal — Lisboa").forEach { srv ->
                                    val sel = vm.settings.vpnServer == srv
                                    Surface(
                                        onClick = { vm.settings = vm.settings.copy(vpnServer = srv) },
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (sel) Color(0x2822D3EE) else Color(0xFF0F172A),
                                        border = BorderStroke(1.dp, if (sel) AtomicColors.PlasmaCyan else Color(0xFF1E293B))
                                    ) {
                                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(srv, color = Color.White, fontSize = 13.sp)
                                            Text(if (sel) "Selecionado" else "Disponível", color = AtomicColors.EmeraldOk, fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }
                        else -> {
                            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("Atualização da Lista & EPG", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text("Última sincronização: ${vm.settings.lastSyncLabel}", color = AtomicColors.PlasmaCyan, fontSize = 13.sp)
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text("Atualizar automaticamente ao iniciar", color = Color.White, fontSize = 13.sp)
                                        Switch(checked = vm.settings.autoSyncOnLaunch, onCheckedChange = { vm.settings = vm.settings.copy(autoSyncOnLaunch = it) })
                                    }
                                }
                                AtomicButton3D(text = "↻ ATUALIZAR LISTA E EPG AGORA", onClick = { vm.syncPlaylistNow() }, modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }
                }
            }
        }
    }
}
