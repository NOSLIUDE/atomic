package com.atomic.iptv.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun ChannelsScreen(vm: AtomicViewModel, onBack: () -> Unit, onFullscreenPlay: () -> Unit) {
    var selectedCat by remember { mutableStateOf("Todos") }
    var query by remember { mutableStateOf("") }
    val categories = listOf("Todos", "Favoritos", "Esportes", "Filmes & Séries", "Notícias", "Documentários", "Infantil")

    val filtered = vm.channels.filter { c ->
        val matchCat = selectedCat == "Todos" || (selectedCat == "Favoritos" && c.isFavorite) || c.category == selectedCat
        val matchQ = query.isBlank() || c.name.contains(query, ignoreCase = true) || c.currentProgram.contains(query, ignoreCase = true)
        matchCat && matchQ
    }
    val active = vm.channels.find { it.id == vm.selectedChannelId } ?: filtered.firstOrNull() ?: vm.channels.first()

    AtomicBackdrop {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = onBack) { Text("← Voltar", color = Color.White, fontSize = 12.sp) }
                    Text("CANAIS AO VIVO (${filtered.size})", color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Buscar canal...", fontSize = 12.sp) },
                    modifier = Modifier.width(240.dp),
                    singleLine = true
                )
            }

            Row(modifier = Modifier.weight(1f).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AtomicPanel3D(modifier = Modifier.weight(0.24f).fillMaxHeight()) {
                    Text("CATEGORIAS", color = AtomicColors.TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(categories) { cat ->
                            val sel = cat == selectedCat
                            Surface(
                                onClick = { selectedCat = cat },
                                shape = RoundedCornerShape(8.dp),
                                color = if (sel) AtomicColors.PlasmaCyan else Color.Transparent
                            ) {
                                Text(
                                    cat,
                                    color = if (sel) Color(0xFF020617) else Color.White,
                                    fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 12.sp,
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                }

                AtomicPanel3D(modifier = Modifier.weight(0.36f).fillMaxHeight()) {
                    Text("LISTA DE CANAIS", color = AtomicColors.TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(filtered) { ch ->
                            val isSel = ch.id == active.id
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (isSel) Color(0x2822D3EE) else Color(0xFF0F172A), RoundedCornerShape(8.dp))
                                    .clickable { vm.selectedChannelId = ch.id }
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${ch.number} • ${ch.name}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text(ch.currentProgram, color = AtomicColors.TextSecondary, fontSize = 10.sp)
                                }
                                TextButton(onClick = { vm.toggleChannelFavorite(ch.id) }) {
                                    Text(if (ch.isFavorite) "★" else "☆", color = AtomicColors.AmberStar, fontSize = 15.sp)
                                }
                            }
                        }
                    }
                }

                Column(modifier = Modifier.weight(0.40f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AtomicPanel3D(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("● AO VIVO", color = AtomicColors.RoseDanger, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(active.resolution, color = AtomicColors.PlasmaCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                        Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(active.name, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                                Text("Pronto para reprodução HD/4K", color = AtomicColors.TextSecondary, fontSize = 11.sp)
                            }
                        }
                        AtomicButton3D(
                            text = "▶ ASSISTIR EM TELA CHEIA",
                            onClick = {
                                vm.startPlayback(active.name, active.streamUrl)
                                onFullscreenPlay()
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    AtomicPanel3D(modifier = Modifier.fillMaxWidth()) {
                        Text("AGORA NO AR", color = AtomicColors.PlasmaCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(active.currentProgram, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(progress = { active.progress }, modifier = Modifier.fillMaxWidth(), color = AtomicColors.PlasmaCyan)
                        Spacer(Modifier.height(6.dp))
                        Text("A seguir: ${active.nextProgram}", color = AtomicColors.TextSecondary, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
