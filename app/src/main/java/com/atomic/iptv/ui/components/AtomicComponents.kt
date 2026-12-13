package com.atomic.iptv.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atomic.iptv.theme.AtomicColors

@Composable
fun AtomicBackdrop(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF0E1B36), AtomicColors.ObsidianBg),
                    radius = 1200f
                )
            ),
        content = content
    )
}

@Composable
fun AtomicEmblem(modifier: Modifier = Modifier, size: Dp = 64.dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "atom")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(14000, easing = LinearEasing)),
        label = "orbit"
    )

    Canvas(modifier = modifier.size(size)) {
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val r = this.size.minDimension * 0.42f

        listOf(25f, -35f, 85f).forEachIndexed { i, baseRot ->
            val orbitColor = when (i) {
                0 -> AtomicColors.PlasmaCyan
                1 -> AtomicColors.QuantumIndigo
                else -> AtomicColors.NebulaPurple
            }
            rotate(degrees = baseRot + angle, pivot = Offset(cx, cy)) {
                drawOval(
                    color = orbitColor.copy(alpha = 0.85f),
                    topLeft = Offset(cx - r, cy - r * 0.36f),
                    size = androidx.compose.ui.geometry.Size(r * 2f, r * 0.72f),
                    style = Stroke(width = this.size.minDimension * 0.032f)
                )
            }
        }
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White, AtomicColors.PlasmaCyan, AtomicColors.QuantumIndigo),
                center = Offset(cx - r * 0.1f, cy - r * 0.1f),
                radius = r * 0.4f
            ),
            radius = r * 0.24f,
            center = Offset(cx, cy)
        )
    }
}

@Composable
fun AtomicPanel3D(
    modifier: Modifier = Modifier,
    borderColor: Color = AtomicColors.BorderGlow,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.shadow(14.dp, RoundedCornerShape(16.dp), ambientColor = AtomicColors.PlasmaCyan),
        shape = RoundedCornerShape(16.dp),
        color = AtomicColors.SurfaceDark,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF17223B), Color(0xFF0A101E))
                    )
                )
                .padding(14.dp),
            content = content
        )
    }
}

@Composable
fun AtomicButton3D(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .shadow(10.dp, RoundedCornerShape(12.dp), ambientColor = AtomicColors.PlasmaCyan)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF67E8F9), AtomicColors.PlasmaCyan, AtomicColors.DeepCyan)
                )
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 11.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color(0xFF020617),
            fontWeight = FontWeight.ExtraBold,
            fontSize = 13.sp,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
fun BluRayCase3D(
    title: String,
    subtitle: String,
    topTagLeft: String,
    topTagRight: String,
    rating: String,
    accentStart: Color,
    accentEnd: Color,
    isSeriesBox: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val capBrush = if (isSeriesBox) {
        Brush.verticalGradient(listOf(Color(0xFFC084FC), Color(0xFF7E22CE), Color(0xFF3B0764)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0284C7), Color(0xFF0C4A6E)))
    }
    val borderCol = if (isSeriesBox) Color(0x66C084FC) else Color(0x6622D3EE)

    Box(
        modifier = modifier
            .graphicsLayer {
                rotationY = -6f
                cameraDistance = 12f * density
            }
            .shadow(14.dp, RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp, topEnd = 12.dp, bottomEnd = 12.dp))
            .clip(RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp, topEnd = 12.dp, bottomEnd = 12.dp))
            .background(Brush.linearGradient(listOf(accentStart, accentEnd)))
            .border(1.dp, borderCol, RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp, topEnd = 12.dp, bottomEnd = 12.dp))
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(10.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.White.copy(alpha = 0.25f), Color.Black.copy(alpha = 0.55f))
                    )
                )
        )

        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(capBrush)
                    .padding(start = 14.dp, end = 8.dp, top = 5.dp, bottom = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = topTagLeft,
                    color = Color.White,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.8.sp
                )
                Text(
                    text = topTagRight,
                    color = Color(0xFFE0F2FE),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 10.dp, top = 8.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black.copy(alpha = 0.6f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text("★ $rating", color = AtomicColors.AmberStar, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Column {
                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        color = Color(0xFFCBD5E1),
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun BrandSidebarColumn(
    subtitle: String,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(end = 16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            if (onBack != null) {
                Surface(
                    onClick = onBack,
                    shape = RoundedCornerShape(8.dp),
                    color = AtomicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, Color(0xFF334155))
                ) {
                    Text(
                        "← Voltar",
                        color = AtomicColors.TextSecondary,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
                Spacer(Modifier.height(16.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AtomicEmblem(size = 48.dp)
                Column {
                    Text("ATOMIC", color = AtomicColors.PlasmaCyan, fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("PLAYER IPTV", color = AtomicColors.TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                }
            }
        }

        AtomicPanel3D {
            Text(subtitle, color = AtomicColors.PlasmaCyan, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(
                "Interface 3D com temática atômica otimizada para TV e Android.",
                color = AtomicColors.TextSecondary,
                fontSize = 11.sp
            )
        }
    }
}
