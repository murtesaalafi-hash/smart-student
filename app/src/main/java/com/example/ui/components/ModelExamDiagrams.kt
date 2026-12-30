package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

private fun makeDiagramPaint(color: Color, textSizePx: Float, bold: Boolean = false): android.graphics.Paint =
    android.graphics.Paint().apply {
        this.color = color.toArgb()
        this.textSize = textSizePx
        isAntiAlias = true
        isFakeBoldText = bold
        textAlign = android.graphics.Paint.Align.CENTER
    }

private fun DrawScope.drawArrow(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float = 4f,
    headSize: Float = 13f,
) {
    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    val angle = atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
    val leftAngle = angle + Math.toRadians(150.0)
    val rightAngle = angle - Math.toRadians(150.0)
    val path = Path().apply {
        moveTo(end.x, end.y)
        lineTo(end.x + (headSize * cos(leftAngle)).toFloat(), end.y + (headSize * sin(leftAngle)).toFloat())
        lineTo(end.x + (headSize * cos(rightAngle)).toFloat(), end.y + (headSize * sin(rightAngle)).toFloat())
        close()
    }
    drawPath(path = path, color = color)
}

@Composable
fun ExamContextPassageCard(
    contextText: String,
    initiallyExpanded: Boolean = true,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    var expanded by remember(contextText) { mutableStateOf(initiallyExpanded) }
    val firstLineTitle = remember(contextText) {
        contextText.lineSequence().firstOrNull { it.isNotBlank() }?.take(60) ?: "Reading Passage / Reference Data"
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("exam_context_passage_card"),
        shape = RoundedCornerShape(10.dp),
        color = palette.glassMint.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.45f)),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoStories,
                        contentDescription = "Passage or Data Table",
                        tint = palette.emeraldText,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = if (expanded) "Reference Passage / Data" else firstLineTitle,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = palette.emeraldText,
                        maxLines = 1,
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse reference" else "Expand reference",
                    tint = palette.emeraldText,
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = contextText,
                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                    color = palette.textPrimary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                )
            }
        }
    }
}

@Composable
internal fun SatRectanglesDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val labelPaint = makeDiagramPaint(palette.textPrimary, 21f, bold = true)
        val subPaint = makeDiagramPaint(palette.emeraldText, 19f, bold = true)

        val specs = listOf(
            Triple("(A)", "3/4", Size(w * 0.14f, h * 0.24f)),
            Triple("(B)", "3", Size(w * 0.14f, h * 0.34f)),
            Triple("(C)", "4", Size(w * 0.15f, h * 0.56f)),
            Triple("(D)", "4/3", Size(w * 0.10f, h * 0.44f)),
        )
        specs.forEachIndexed { idx, (tag, sideText, rectSize) ->
            val left = w * (0.05f + idx * 0.24f)
            val top = h * 0.30f
            drawRect(
                color = palette.accentPrimary.copy(alpha = 0.14f),
                topLeft = Offset(left, top),
                size = rectSize,
            )
            drawRect(
                color = palette.accentDeep,
                topLeft = Offset(left, top),
                size = rectSize,
                style = Stroke(width = 3f),
            )
            drawContext.canvas.nativeCanvas.apply {
                drawText(tag, left + rectSize.width / 2f, h * 0.14f, labelPaint)
                drawText("length", left + rectSize.width / 2f, top - 8f, subPaint)
                drawText(sideText, left + rectSize.width + 20f, top + rectSize.height / 2f + 7f, labelPaint)
            }
        }
    }
}

@Composable
internal fun ModelVectorTrianglesDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val tagPaint = makeDiagramPaint(palette.textPrimary, 21f, bold = true)
        val vecPaint = makeDiagramPaint(palette.emeraldText, 18f, bold = true)
        val redPaint = makeDiagramPaint(CoralRed, 18f, bold = true)

        val colCenters = listOf(0.13f, 0.37f, 0.62f, 0.87f)
        val labels = listOf("(A)", "(B)", "(C)", "(D)")
        colCenters.forEachIndexed { idx, cxFrac ->
            val cx = w * cxFrac
            val botY = h * 0.80f
            val topY = h * 0.32f
            val dx = w * 0.08f
            drawContext.canvas.nativeCanvas.drawText(labels[idx], cx, h * 0.14f, tagPaint)

            when (idx) {
                0 -> {
                    // (A): A up, B right, C down-left (from tip of B to tail of A)
                    drawArrow(palette.textPrimary, Offset(cx - dx, botY), Offset(cx - dx, topY), 3.5f, 10f)
                    drawArrow(palette.accentDeep, Offset(cx - dx, topY), Offset(cx + dx, topY), 3.5f, 10f)
                    drawArrow(CoralRed, Offset(cx + dx, topY), Offset(cx - dx, botY), 3.5f, 10f)
                    drawContext.canvas.nativeCanvas.apply {
                        drawText("A", cx - dx - 14f, (botY + topY) / 2f, vecPaint)
                        drawText("B", cx, topY - 10f, vecPaint)
                        drawText("C", cx + 10f, (botY + topY) / 2f + 16f, redPaint)
                    }
                }
                1 -> {
                    // (B): A down, B right, C up-right
                    drawArrow(palette.textPrimary, Offset(cx - dx, topY), Offset(cx - dx, botY), 3.5f, 10f)
                    drawArrow(palette.accentDeep, Offset(cx - dx, topY), Offset(cx + dx, topY), 3.5f, 10f)
                    drawArrow(CoralRed, Offset(cx - dx, botY), Offset(cx + dx, topY), 3.5f, 10f)
                    drawContext.canvas.nativeCanvas.apply {
                        drawText("A", cx - dx - 14f, (botY + topY) / 2f, vecPaint)
                        drawText("B", cx, topY - 10f, vecPaint)
                        drawText("C", cx + 10f, (botY + topY) / 2f + 16f, redPaint)
                    }
                }
                2 -> {
                    // (C): A up, B right (tail at tip of A), C up-right (from tail of A to tip of B) => C = A + B
                    drawArrow(palette.textPrimary, Offset(cx - dx, botY), Offset(cx - dx, topY), 3.5f, 10f)
                    drawArrow(palette.accentDeep, Offset(cx - dx, topY), Offset(cx + dx, topY), 3.5f, 10f)
                    drawArrow(CoralRed, Offset(cx - dx, botY), Offset(cx + dx, topY), 4.0f, 11f)
                    drawContext.canvas.nativeCanvas.apply {
                        drawText("A", cx - dx - 14f, (botY + topY) / 2f, vecPaint)
                        drawText("B", cx, topY - 10f, vecPaint)
                        drawText("C", cx + 10f, (botY + topY) / 2f + 16f, redPaint)
                    }
                }
                else -> {
                    // (D): C down, B right at bottom, A down-right hypotenuse
                    drawArrow(CoralRed, Offset(cx - dx, topY), Offset(cx - dx, botY), 3.5f, 10f)
                    drawArrow(palette.accentDeep, Offset(cx - dx, botY), Offset(cx + dx, botY), 3.5f, 10f)
                    drawArrow(palette.textPrimary, Offset(cx - dx, topY), Offset(cx + dx, botY), 3.5f, 10f)
                    drawContext.canvas.nativeCanvas.apply {
                        drawText("C", cx - dx - 14f, (botY + topY) / 2f, redPaint)
                        drawText("B", cx, botY + 20f, vecPaint)
                        drawText("A", cx + 12f, (botY + topY) / 2f - 4f, vecPaint)
                    }
                }
            }
        }
    }
}

@Composable
internal fun ModelAtwoodMachineDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val pulleyCenter = Offset(w * 0.5f, h * 0.25f)
        val r = 28f

        // Support rod
        drawLine(palette.textSecondary, Offset(w * 0.36f, h * 0.06f), Offset(w * 0.64f, h * 0.06f), strokeWidth = 5f)
        drawLine(palette.textSecondary, Offset(w * 0.5f, h * 0.06f), pulleyCenter, strokeWidth = 4f)
        // Strings
        val leftX = pulleyCenter.x - r
        val rightX = pulleyCenter.x + r
        drawLine(palette.textPrimary, Offset(leftX, pulleyCenter.y), Offset(leftX, h * 0.72f), strokeWidth = 3.2f)
        drawLine(palette.textPrimary, Offset(rightX, pulleyCenter.y), Offset(rightX, h * 0.54f), strokeWidth = 3.2f)

        // Pulley wheel
        drawCircle(color = CoralRed.copy(alpha = 0.85f), radius = r, center = pulleyCenter)
        drawCircle(color = palette.textPrimary, radius = r, center = pulleyCenter, style = Stroke(width = 3f))
        drawCircle(color = palette.card, radius = 7f, center = pulleyCenter)

        // Masses m (left) and M (right)
        drawRect(palette.accentPrimary.copy(alpha = 0.25f), Offset(leftX - 22f, h * 0.72f), Size(44f, 34f))
        drawRect(palette.accentDeep, Offset(leftX - 22f, h * 0.72f), Size(44f, 34f), style = Stroke(3f))
        drawRect(palette.accentPrimary.copy(alpha = 0.35f), Offset(rightX - 26f, h * 0.54f), Size(52f, 44f))
        drawRect(palette.accentDeep, Offset(rightX - 26f, h * 0.54f), Size(52f, 44f), style = Stroke(3f))

        val boldPaint = makeDiagramPaint(palette.textPrimary, 21f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("m = 6 kg", leftX - 58f, h * 0.84f, boldPaint)
            drawText("M = 9 kg", rightX + 62f, h * 0.68f, boldPaint)
        }
    }
}

@Composable
internal fun ModelVtTrapezoidDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val x0 = w * 0.14f
        val x1 = w * 0.32f
        val x2 = w * 0.66f
        val x3 = w * 0.84f
        val yZero = h * 0.80f
        val yTop = h * 0.24f

        // Axes
        drawLine(palette.textSecondary, Offset(x0, h * 0.10f), Offset(x0, yZero + 12f), strokeWidth = 3f)
        drawLine(palette.textSecondary, Offset(x0 - 10f, yZero), Offset(w * 0.92f, yZero), strokeWidth = 3f)

        val shade = Path().apply {
            moveTo(x0, yZero)
            lineTo(x1, yTop)
            lineTo(x2, yTop)
            lineTo(x3, yZero)
            close()
        }
        drawPath(shade, palette.accentPrimary.copy(alpha = 0.20f))
        drawLine(palette.accentDeep, Offset(x0, yZero), Offset(x1, yTop), strokeWidth = 4.5f)
        drawLine(palette.accentDeep, Offset(x1, yTop), Offset(x2, yTop), strokeWidth = 4.5f)
        drawLine(palette.accentDeep, Offset(x2, yTop), Offset(x3, yZero), strokeWidth = 4.5f)

        val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
        drawLine(palette.textMuted, Offset(x1, yTop), Offset(x1, yZero), strokeWidth = 2f, pathEffect = dash)
        drawLine(palette.textMuted, Offset(x2, yTop), Offset(x2, yZero), strokeWidth = 2f, pathEffect = dash)

        val axisPaint = makeDiagramPaint(palette.textPrimary, 20f, bold = true)
        val subPaint = makeDiagramPaint(palette.emeraldText, 19f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("v(m/s)", x0 + 20f, h * 0.14f, axisPaint)
            drawText("V", x0 - 16f, yTop + 6f, axisPaint)
            drawText("a₁=3m/s²", (x0 + x1) / 2f - 28f, (yZero + yTop) / 2f, subPaint)
            drawText("a₂=5m/s²", (x2 + x3) / 2f + 38f, (yZero + yTop) / 2f, makeDiagramPaint(CoralRed, 19f, true))
            drawText("10", x1, yZero + 22f, axisPaint)
            drawText("50", x2, yZero + 22f, axisPaint)
            drawText("t", x3, yZero + 22f, axisPaint)
            drawText("t(s)", w * 0.91f, yZero + 22f, axisPaint)
        }
    }
}

@Composable
internal fun ModelRectangularBoxDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val x = w * 0.30f
        val y = h * 0.28f
        val bw = w * 0.34f
        val bh = h * 0.44f
        val dx = 34f
        val dy = -26f

        // Ground
        drawLine(palette.textSecondary, Offset(w * 0.18f, y + bh), Offset(w * 0.82f, y + bh), strokeWidth = 3f)
        // Front face
        drawRect(palette.accentPrimary.copy(alpha = 0.16f), Offset(x, y), Size(bw, bh))
        drawRect(palette.textPrimary, Offset(x, y), Size(bw, bh), style = Stroke(3.2f))
        // Back edges (top & right perspective)
        drawLine(palette.textPrimary, Offset(x, y), Offset(x + dx, y + dy), 3f)
        drawLine(palette.textPrimary, Offset(x + bw, y), Offset(x + bw + dx, y + dy), 3f)
        drawLine(palette.textPrimary, Offset(x + dx, y + dy), Offset(x + bw + dx, y + dy), 3f)
        drawLine(palette.textPrimary, Offset(x + bw + dx, y + dy), Offset(x + bw + dx, y + bh + dy), 3f)
        drawLine(palette.textPrimary, Offset(x + bw, y + bh), Offset(x + bw + dx, y + bh + dy), 3f)

        val p = makeDiagramPaint(palette.textPrimary, 21f, bold = true)
        val e = makeDiagramPaint(palette.emeraldText, 21f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("4 m", x - 26f, y + bh / 2f, p)
            drawText("3 m", x + bw / 2f, y + bh + 24f, e)
            drawText("2 m", x + bw + dx + 26f, y + bh - 6f, e)
            drawText("Weight = 600 N", w * 0.50f, y + bh / 2f + 6f, p)
        }
    }
}

@Composable
internal fun ModelWaterTankDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val left = w * 0.36f
        val tankW = w * 0.24f
        val top = h * 0.16f
        val tankH = h * 0.72f

        drawRect(Color(0xFF0284C7).copy(alpha = 0.28f), Offset(left, top + 12f), Size(tankW, tankH - 12f))
        drawRect(palette.textPrimary, Offset(left, top), Size(tankW, tankH), style = Stroke(3.5f))
        val right = left + tankW
        val ys = listOf(top + tankH * 0.22f, top + tankH * 0.52f, top + tankH * 0.82f)
        val holeLabels = listOf("A", "B", "C")
        val p = makeDiagramPaint(palette.textPrimary, 22f, bold = true)
        ys.forEachIndexed { idx, hy ->
            drawCircle(color = palette.card, radius = 7f, center = Offset(right, hy))
            drawCircle(color = CoralRed, radius = 7f, center = Offset(right, hy), style = Stroke(3f))
            // Water jet curve hint
            drawLine(Color(0xFF0284C7), Offset(right + 8f, hy), Offset(right + 28f + idx * 14f, hy + 14f), 3f)
            drawContext.canvas.nativeCanvas.drawText(holeLabels[idx], right + 46f + idx * 14f, hy + 8f, p)
        }
    }
}

@Composable
internal fun ModelFrictionBlockDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.50f
        val groundY = h * 0.68f
        val bw = 96f
        val bh = 44f
        val cy = groundY - bh / 2f

        drawLine(palette.textSecondary, Offset(w * 0.14f, groundY), Offset(w * 0.86f, groundY), strokeWidth = 4f)
        drawRect(palette.accentPrimary.copy(alpha = 0.20f), Offset(cx - bw / 2f, groundY - bh), Size(bw, bh))
        drawRect(palette.textPrimary, Offset(cx - bw / 2f, groundY - bh), Size(bw, bh), style = Stroke(3f))

        // Arrows: F_N up, w=mg down, F right, f left
        drawArrow(palette.accentDeep, Offset(cx, groundY - bh), Offset(cx, h * 0.16f), 4f, 11f)
        drawArrow(palette.textPrimary, Offset(cx, groundY), Offset(cx, h * 0.90f), 4f, 11f)
        drawArrow(palette.emeraldText, Offset(cx + bw / 2f, cy), Offset(w * 0.82f, cy), 4f, 11f)
        drawArrow(CoralRed, Offset(cx - bw / 2f, cy), Offset(w * 0.18f, cy), 4f, 11f)

        val p = makeDiagramPaint(palette.textPrimary, 20f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("F_N", cx + 26f, h * 0.22f, p)
            drawText("w = mg", cx + 48f, h * 0.86f, p)
            drawText("F", w * 0.80f, cy - 14f, makeDiagramPaint(palette.emeraldText, 21f, true))
            drawText("f", w * 0.20f, cy - 14f, makeDiagramPaint(CoralRed, 21f, true))
            drawText("2 kg", cx, cy + 7f, p)
        }
    }
}

@Composable
internal fun ModelTensionStringsDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val wallX = w * 0.16f
        val ceilY = h * 0.16f
        val knot = Offset(w * 0.44f, h * 0.50f)
        val ceilAnchor = Offset(w * 0.72f, ceilY)

        // Walls
        drawLine(palette.textSecondary, Offset(wallX, ceilY), Offset(wallX, h * 0.86f), 5f)
        drawLine(palette.textSecondary, Offset(wallX, ceilY), Offset(w * 0.86f, ceilY), 5f)
        // Strings T1, T2, vertical drop to M
        drawLine(palette.accentDeep, Offset(wallX, knot.y), knot, 4f)
        drawLine(palette.accentDeep, knot, ceilAnchor, 4f)
        drawLine(palette.textPrimary, knot, Offset(knot.x, h * 0.72f), 4f)

        // Block M
        drawRect(palette.accentPrimary.copy(alpha = 0.22f), Offset(knot.x - 28f, h * 0.72f), Size(56f, 34f))
        drawRect(palette.textPrimary, Offset(knot.x - 28f, h * 0.72f), Size(56f, 34f), style = Stroke(3f))

        val p = makeDiagramPaint(palette.textPrimary, 20f, bold = true)
        val e = makeDiagramPaint(palette.emeraldText, 20f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("T₁", (wallX + knot.x) / 2f, knot.y - 12f, e)
            drawText("T₂", (knot.x + ceilAnchor.x) / 2f - 18f, (knot.y + ceilAnchor.y) / 2f - 6f, e)
            drawText("53°", ceilAnchor.x - 36f, ceilY + 26f, makeDiagramPaint(GoldAccent, 20f, true))
            drawText("M = 5 kg", knot.x + 68f, h * 0.82f, p)
        }
    }
}

@Composable
internal fun ModelTwoBlocksDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val groundY = h * 0.70f
        val yTop = groundY - 46f

        drawLine(palette.textSecondary, Offset(w * 0.10f, groundY), Offset(w * 0.90f, groundY), 4f)
        // M2 (8 kg) on left
        drawRect(palette.accentPrimary.copy(alpha = 0.20f), Offset(w * 0.22f, yTop), Size(74f, 46f))
        drawRect(palette.textPrimary, Offset(w * 0.22f, yTop), Size(74f, 46f), style = Stroke(3f))
        // String
        drawLine(palette.accentDeep, Offset(w * 0.22f + 74f, yTop + 23f), Offset(w * 0.54f, yTop + 23f), 3.5f)
        // M1 (4 kg) on right
        drawRect(palette.accentPrimary.copy(alpha = 0.28f), Offset(w * 0.54f, yTop), Size(64f, 46f))
        drawRect(palette.textPrimary, Offset(w * 0.54f, yTop), Size(64f, 46f), style = Stroke(3f))
        // Pull arrow 36 N
        drawArrow(CoralRed, Offset(w * 0.54f + 64f, yTop + 23f), Offset(w * 0.86f, yTop + 23f), 4.5f, 12f)

        val p = makeDiagramPaint(palette.textPrimary, 20f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("M₂ (8kg)", w * 0.22f + 37f, yTop + 29f, p)
            drawText("M₁ (4kg)", w * 0.54f + 32f, yTop + 29f, p)
            drawText("36 N", w * 0.78f, yTop + 8f, makeDiagramPaint(CoralRed, 22f, true))
        }
    }
}
