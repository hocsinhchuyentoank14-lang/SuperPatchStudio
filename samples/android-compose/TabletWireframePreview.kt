package io.superpatch.studio.sample

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Real-time interactive Canvas wireframe blueprint showing how [AppPatchConfig]
 * reshapes each of the 4 Meta apps on Galaxy Tab S10 Ultra (16:10) or Galaxy Z Fold7 (1:1).
 */
@Composable
fun TabletWireframePreviewCard(
    app: TargetApp,
    config: AppPatchConfig,
    modifier: Modifier = Modifier
) {
    val ext = LocalStudioColors.current
    val isFold = config.deviceProfile == DeviceProfile.Z_FOLD7
    val animAspect by animateFloatAsState(
        targetValue = if (isFold) 1.05f else 1.58f,
        animationSpec = tween(280),
        label = "aspect"
    )
    val fbFeedFraction by animateFloatAsState((config.fbFeedWidthDp / 960f).coerceIn(0.42f, 0.88f), tween(220), label = "fbFeed")
    val fbPaneFraction by animateFloatAsState(
        if (config.fbEnableMessengerSidePane) {
            if (config.fbSidePaneDefaultExpanded) (config.fbSidePaneWidthDp / 1080f).coerceIn(0.24f, 0.44f) else 0.045f
        } else 0f,
        tween(240),
        label = "fbPane"
    )
    val msgrLeftFraction by animateFloatAsState(
        if (config.msgrEnableTwoPane) (config.msgrLeftPanePercent / 100f).coerceIn(0.25f, 0.50f) else 0.96f,
        tween(220),
        label = "msgrLeft"
    )
    val igFeedFraction by animateFloatAsState((config.igFeedMaxWidthDp / 860f).coerceIn(0.44f, 0.78f), tween(220), label = "igFeed")
    val igChatFraction by animateFloatAsState(
        if (config.igEnableChatPanel) {
            if (config.igChatPanelDefaultCollapsed) 0.055f else (config.igChatPanelWidthDp / 1050f).coerceIn(0.25f, 0.42f)
        } else 0f,
        tween(240),
        label = "igChat"
    )
    val thFeedFraction by animateFloatAsState((config.thFeedWidthDp / 960f).coerceIn(0.44f, 0.86f), tween(220), label = "thFeed")

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, ext.border, RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        color = ext.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "Live Wireframe Preview",
                style = MaterialTheme.typography.titleSmall,
                color = ext.textPrimary
            )
            Text(
                text = "${app.displayName} • ${config.deviceProfile.label}",
                style = MaterialTheme.typography.bodySmall,
                color = ext.textSecondary
            )

            Spacer(Modifier.height(12.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .widthIn(max = if (isFold) 250.dp else 440.dp)
                        .fillMaxWidth()
                        .aspectRatio(animAspect)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (ext.isDark) Color(0xFF070A10) else Color(0xFFE7ECF4))
                        .border(2.dp, ext.border.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                        .padding(8.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val cardColor = if (ext.isDark) Color(0xFF141A26) else Color.White
                        val slotColor = if (ext.isDark) Color(0xFF1E2636) else Color(0xFFF1F5F9)
                        val dividerColor = if (ext.isDark) Color(0xFF2B354B) else Color(0xFFCBD5E1)

                        when (app) {
                            TargetApp.FACEBOOK -> drawFacebookWireframe(
                                config = config,
                                feedFraction = fbFeedFraction,
                                paneFraction = fbPaneFraction,
                                cardColor = cardColor,
                                slotColor = slotColor,
                                dividerColor = dividerColor,
                                accent = ext.accentPrimary,
                                accent2 = ext.accentSecondary
                            )
                            TargetApp.MESSENGER -> drawMessengerWireframe(
                                config = config,
                                leftFraction = msgrLeftFraction,
                                cardColor = cardColor,
                                slotColor = slotColor,
                                dividerColor = dividerColor,
                                accent = ext.accentPrimary,
                                accent2 = ext.accentSecondary
                            )
                            TargetApp.INSTAGRAM -> drawInstagramWireframe(
                                config = config,
                                feedFraction = igFeedFraction,
                                chatFraction = igChatFraction,
                                cardColor = cardColor,
                                slotColor = slotColor,
                                dividerColor = dividerColor,
                                accent = ext.accentPrimary,
                                accent2 = ext.accentSecondary
                            )
                            TargetApp.THREADS -> drawThreadsWireframe(
                                config = config,
                                feedFraction = thFeedFraction,
                                cardColor = cardColor,
                                slotColor = slotColor,
                                dividerColor = dividerColor,
                                accent = ext.accentPrimary,
                                accent2 = ext.accentSecondary
                            )
                        }

                        if (isFold) {
                            drawLine(
                                color = dividerColor.copy(alpha = 0.45f),
                                start = Offset(size.width / 2f, 4f),
                                end = Offset(size.width / 2f, size.height - 4f),
                                strokeWidth = 2f,
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                val summary = when (app) {
                    TargetApp.FACEBOOK -> "Feed ${config.fbFeedWidthDp}dp • SideSheet ${config.fbSidePaneWidthDp}dp"
                    TargetApp.MESSENGER -> "2-Pane ${config.msgrLeftPanePercent}% • BP ${config.msgrBreakpointDp}dp"
                    TargetApp.INSTAGRAM -> "Feed ${config.igFeedMaxWidthDp}dp • Grid ${config.igGridColsLandscape}x"
                    TargetApp.THREADS -> "Feed ${config.thFeedWidthDp}dp • Sheet ${config.thSheetWidthDp}dp"
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(ext.accentContainer)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = summary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ext.accentPrimary
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawFacebookWireframe(
    config: AppPatchConfig,
    feedFraction: Float,
    paneFraction: Float,
    cardColor: Color,
    slotColor: Color,
    dividerColor: Color,
    accent: Color,
    accent2: Color
) {
    val w = size.width
    val h = size.height
    val gap = 6.dp.toPx()

    val railW = if (config.fbEnableTabletUi) w * 0.085f else 0f
    if (railW > 0f) {
        drawRoundRect(cardColor, Offset.Zero, Size(railW, h), CornerRadius(10f, 10f))
        for (i in 0..4) {
            drawCircle(if (i == 0) accent else dividerColor, 5.5f, Offset(railW / 2f, 18f + i * 24f))
        }
    }

    val paneW = if (paneFraction > 0f) w * paneFraction else 0f
    if (paneW > 0f) {
        val paneX = w - paneW
        drawRoundRect(cardColor, Offset(paneX, 0f), Size(paneW, h), CornerRadius(12f, 12f))
        drawRoundRect(accent2.copy(alpha = 0.25f), Offset(paneX, 0f), Size(paneW, h), CornerRadius(12f, 12f), style = Stroke(1.5f))
        if (config.fbEnableResizableSidePane) {
            drawLine(accent, Offset(paneX - gap * 0.45f, h * 0.38f), Offset(paneX - gap * 0.45f, h * 0.62f), strokeWidth = 3f)
        }
    }

    val workLeft = if (railW > 0f) railW + gap else 0f
    val workRight = if (paneW > 0f) w - paneW - gap else w
    val workW = (workRight - workLeft).coerceAtLeast(30f)
    val colW = (workW * feedFraction).coerceIn(workW * 0.48f, workW)
    val colX = workLeft + (workW - colW) / 2f

    // Wide Stories Tray + Centered Feed
    val storyW = if (config.fbEnableWideStoriesTray) workW else colW
    val storyX = if (config.fbEnableWideStoriesTray) workLeft else colX
    val sw = (storyW - 16f) / 5f
    for (i in 0..4) {
        drawRoundRect(if (i == 0) accent.copy(alpha = 0.3f) else cardColor, Offset(storyX + i * (sw + 4f), 8f), Size(sw, 26f), CornerRadius(6f, 6f))
    }
    drawRoundRect(cardColor, Offset(colX, 42f), Size(colW, (h - 46f).coerceAtLeast(20f)), CornerRadius(10f, 10f))

    // Flat teardrop Share Popover hint
    if (config.fbEnableSharePopover) {
        val popW = workW * 0.46f
        val popH = h * 0.36f
        val px = colX + colW - popW - 6f
        val py = h - popH - 12f
        val tailH = 6f
        val tipX = px + popW * 0.78f
        val bubble = Path().apply {
            addRoundRect(androidx.compose.ui.geometry.RoundRect(px, py, px + popW, py + popH, 8f, 8f))
            moveTo(tipX - 6f, py + popH)
            lineTo(tipX, py + popH + tailH)
            lineTo(tipX + 6f, py + popH)
            close()
        }
        drawPath(bubble, color = cardColor)
        drawPath(bubble, color = accent, style = Stroke(1.5f))
        drawRoundRect(slotColor, Offset(px + 8f, py + 8f), Size(popW - 16f, 8f), CornerRadius(4f, 4f))
    }
}

private fun DrawScope.drawMessengerWireframe(
    config: AppPatchConfig,
    leftFraction: Float,
    cardColor: Color,
    slotColor: Color,
    dividerColor: Color,
    accent: Color,
    accent2: Color
) {
    val w = size.width
    val h = size.height
    val gap = 6.dp.toPx()
    val leftW = w * leftFraction
    drawRoundRect(cardColor, Offset.Zero, Size(leftW, h), CornerRadius(12f, 12f))
    for (i in 0..3) {
        val active = i == 0 && config.msgrEnableActiveHighlight
        drawRoundRect(
            color = if (active) accent.copy(alpha = 0.28f) else slotColor,
            topLeft = Offset(6f, 10f + i * 24f),
            size = Size((leftW - 12f).coerceAtLeast(8f), 18f),
            cornerRadius = CornerRadius(6f, 6f)
        )
    }
    val rightX = leftW + gap
    val rightW = (w - rightX).coerceAtLeast(24f)
    drawRoundRect(cardColor, Offset(rightX, 0f), Size(rightW, h), CornerRadius(12f, 12f))
    drawRoundRect(slotColor, Offset(rightX + 10f, 18f), Size(rightW * 0.5f, 14f), CornerRadius(7f, 7f))
    drawRoundRect(accent, Offset(rightX + rightW * 0.42f, 40f), Size(rightW * 0.5f, 14f), CornerRadius(7f, 7f))
    if (config.msgrEnableSmartIme) {
        drawRoundRect(accent2.copy(alpha = 0.2f), Offset(rightX + 4f, h * 0.72f), Size(rightW - 8f, h * 0.24f), CornerRadius(8f, 8f))
    }
    @Suppress("UNUSED_EXPRESSION") dividerColor
}

private fun DrawScope.drawInstagramWireframe(
    config: AppPatchConfig,
    feedFraction: Float,
    chatFraction: Float,
    cardColor: Color,
    slotColor: Color,
    dividerColor: Color,
    accent: Color,
    accent2: Color
) {
    val w = size.width
    val h = size.height
    val gap = 6.dp.toPx()
    val railW = w * 0.085f
    drawRoundRect(cardColor, Offset.Zero, Size(railW, h), CornerRadius(10f, 10f))
    val chatW = w * chatFraction
    if (chatW > 0f) {
        drawRoundRect(cardColor, Offset(w - chatW, 0f), Size(chatW, h), CornerRadius(12f, 12f))
        drawRoundRect(accent.copy(alpha = 0.3f), Offset(w - chatW, 0f), Size(chatW, h), CornerRadius(12f, 12f), style = Stroke(1.4f))
    }
    val workLeft = railW + gap
    val workW = ((w - chatW - gap) - workLeft).coerceAtLeast(30f)
    val colW = (workW * feedFraction).coerceIn(workW * 0.45f, workW)
    val colX = workLeft + (workW - colW) / 2f
    val cols = config.igGridColsLandscape.coerceIn(3, 6)
    val cellW = (colW - (cols - 1) * 3f) / cols
    for (c in 0 until cols) {
        drawRoundRect(if (c == 0) accent.copy(alpha = 0.35f) else slotColor, Offset(colX + c * (cellW + 3f), 6f), Size(cellW, 22f), CornerRadius(5f, 5f))
    }
    drawRoundRect(cardColor, Offset(colX, 34f), Size(colW, (h - 38f).coerceAtLeast(20f)), CornerRadius(10f, 10f))
    @Suppress("UNUSED_EXPRESSION") dividerColor
    @Suppress("UNUSED_EXPRESSION") accent2
}

private fun DrawScope.drawThreadsWireframe(
    config: AppPatchConfig,
    feedFraction: Float,
    cardColor: Color,
    slotColor: Color,
    dividerColor: Color,
    accent: Color,
    accent2: Color
) {
    val w = size.width
    val h = size.height
    val gap = 6.dp.toPx()
    val railW = w * 0.09f
    drawRoundRect(cardColor, Offset.Zero, Size(railW, h), CornerRadius(10f, 10f))
    val workLeft = railW + gap
    val workW = (w - workLeft).coerceAtLeast(30f)
    val colW = (workW * feedFraction).coerceIn(workW * 0.48f, workW)
    val colX = workLeft + (workW - colW) / 2f
    drawRoundRect(cardColor, Offset(colX, 0f), Size(colW, h), CornerRadius(12f, 12f))
    for (i in 0..2) {
        drawCircle(accent, 5.5f, Offset(colX + 16f, 18f + i * 38f))
        drawRoundRect(slotColor, Offset(colX + 28f, 12f + i * 38f), Size(colW - 40f, 12f), CornerRadius(4f, 4f))
    }
    if (config.thEnableCompactSheets) {
        val sheetW = colW * 0.72f
        val sx = workLeft + (workW - sheetW) / 2f
        drawRoundRect(cardColor, Offset(sx, h * 0.62f), Size(sheetW, h * 0.32f), CornerRadius(10f, 10f))
        drawRoundRect(accent2, Offset(sx, h * 0.62f), Size(sheetW, h * 0.32f), CornerRadius(10f, 10f), style = Stroke(1.5f))
    }
    @Suppress("UNUSED_EXPRESSION") dividerColor
}
