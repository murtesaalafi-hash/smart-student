package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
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
import com.example.ui.theme.CoralRed
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SmartStudentPalette
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

internal fun entranceSocDiagramCaption(diagramId: String): String? = when (diagramId) {
    "e2014_soc_geo_q95_contour" -> "Topographic Map (Scale 1:100,000 • C.I. = 200 m • Points C, P, Q, D, Y, T)"
    "e2014_soc_math_q24_hist" -> "Histogram: Student Test Completion Time (Minutes)"
    "e2014_soc_math_q30_circle" -> "Figure: Secants AB & BC Intersecting at B (∠ABC = 30°, ∠BCD = 45°)"
    "e2015_soc_math_q16_loggraph" -> "Figure: Graph of f(x) = log₅(x + 3) with Vertical Asymptote x = −3"
    "e2015_soc_math_q17_medians" -> "Figure: ΔABC with Medians BD & AE Concurrent at Centroid O"
    "e2015_soc_math_q41_ineq" -> "Figure: Shaded Linear Programming Feasible Region (Bounded by x+y=3 & x+4y=2)"
    "e2015_soc_geo_q95_contour" -> "Topographic Map (Scale 1:150,000 • C.I. = 100 m • Concave Slope KL, V, N)"
    else -> null
}

@Composable
internal fun RenderEntranceSocDiagram(diagramId: String, palette: SmartStudentPalette) {
    when (diagramId) {
        "e2014_soc_geo_q95_contour" -> TopoMap2014Soc(palette)
        "e2014_soc_math_q24_hist" -> TestTimeHistogram2014Soc(palette)
        "e2014_soc_math_q30_circle" -> SecantsCircle2014Soc(palette)
        "e2015_soc_math_q16_loggraph" -> LogGraph2015Soc(palette)
        "e2015_soc_math_q17_medians" -> MediansTriangle2015Soc(palette)
        "e2015_soc_math_q41_ineq" -> IneqRegion2015Soc(palette)
        "e2015_soc_geo_q95_contour" -> TopoMap2015Soc(palette)
    }
}

private fun makeSocPaint(
    color: Color,
    sizePx: Float,
    bold: Boolean = false,
    align: android.graphics.Paint.Align = android.graphics.Paint.Align.CENTER,
): android.graphics.Paint = android.graphics.Paint().apply {
    this.color = color.toArgb()
    this.textSize = sizePx
    isAntiAlias = true
    isFakeBoldText = bold
    textAlign = align
}

private fun DrawScope.drawSocArrow(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float = 3.2f,
    headSize: Float = 11f,
) {
    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    val a = atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
    val p = Path().apply {
        moveTo(end.x, end.y)
        lineTo(end.x + (headSize * cos(a + Math.toRadians(150.0))).toFloat(), end.y + (headSize * sin(a + Math.toRadians(150.0))).toFloat())
        moveTo(end.x, end.y)
        lineTo(end.x + (headSize * cos(a - Math.toRadians(150.0))).toFloat(), end.y + (headSize * sin(a - Math.toRadians(150.0))).toFloat())
    }
    drawPath(p, color = color, style = Stroke(width = strokeWidth, cap = StrokeCap.Round))
}

@Composable
private fun TopoMap2014Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val padL = w * 0.08f
        val padT = h * 0.08f
        val mw = w * 0.84f
        val mh = h * 0.74f
        drawRect(palette.glassMint.copy(alpha = 0.20f), Offset(padL, padT), Size(mw, mh))
        drawRect(palette.textSecondary, Offset(padL, padT), Size(mw, mh), style = Stroke(2.2f))

        // Nested contours peaking at P (center-right highland 5000m) with V-bends Y->T valley
        val peak = Offset(w * 0.56f, h * 0.44f)
        val levels = listOf(1.0f to "2000m", 0.76f to "3000m", 0.52f to "4000m", 0.28f to "5000m")
        levels.forEachIndexed { idx, (scale, lbl) ->
            val rx = mw * 0.44f * scale
            val ry = mh * 0.42f * scale
            val path = Path().apply {
                // Indented oval on bottom-left for valley Y-T
                moveTo(peak.x, peak.y - ry)
                cubicTo(peak.x + rx, peak.y - ry, peak.x + rx, peak.y + ry, peak.x, peak.y + ry)
                cubicTo(peak.x - rx * 0.35f, peak.y + ry * 0.85f, peak.x - rx * 0.45f, peak.y + ry * 0.20f, peak.x - rx * 0.22f, peak.y + ry * 0.22f)
                cubicTo(peak.x - rx, peak.y + ry * 0.15f, peak.x - rx, peak.y - ry, peak.x, peak.y - ry)
            }
            drawPath(path, palette.accentDeep.copy(alpha = 0.45f + idx * 0.16f), style = Stroke(if (idx % 2 == 0) 2.5f else 1.8f))
            drawContext.canvas.nativeCanvas.drawText(lbl, peak.x + rx * 0.65f, peak.y - ry * 0.55f, makeSocPaint(palette.emeraldText, 13f, true))
        }

        // Key points C, P, Q, D, Y, T
        val ptC = Offset(w * 0.32f, h * 0.34f)
        val ptP = peak
        val ptQ = Offset(w * 0.18f, h * 0.20f)
        val ptD = Offset(w * 0.78f, h * 0.68f)
        val ptY = Offset(w * 0.40f, h * 0.55f)
        val ptT = Offset(w * 0.26f, h * 0.72f)
        drawLine(CoralRed, ptC, ptP, 2.2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))
        drawLine(palette.textMuted, ptY, ptT, 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 4f)))
        listOf(ptC to "C", ptP to "P", ptQ to "Q", ptD to "D", ptY to "Y", ptT to "T").forEach { (pt, lbl) ->
            drawCircle(CoralRed, 4.5f, pt)
            drawContext.canvas.nativeCanvas.drawText(lbl, pt.x + 12f, pt.y - 6f, makeSocPaint(CoralRed, 16f, true))
        }
        // North Arrow top-right & Scale bar bottom
        val nx = w * 0.87f
        drawSocArrow(palette.textPrimary, Offset(nx, h * 0.28f), Offset(nx, h * 0.12f), 2.5f, 8f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("N", nx, h * 0.11f, makeSocPaint(palette.textPrimary, 16f, true))
            drawText("Scale 1:100,000  |  C.I. = 200 m  |  1 cm = 1 km", w * 0.50f, h * 0.94f, makeSocPaint(palette.textSecondary, 15f, true))
        }
    }
}

@Composable
private fun TestTimeHistogram2014Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.14f
        val rx = w * 0.92f
        val by = h * 0.78f
        drawLine(palette.textSecondary, Offset(ox, h * 0.12f), Offset(ox, by), 3f)
        drawLine(palette.textSecondary, Offset(ox, by), Offset(rx, by), 3f)
        // Bins centered at 20, 30, 40, 50, 60 min -> percentages 10%, 15%, 25%, 30%, 20% (<50 min sums to 50%)
        val bins = listOf(20 to 10, 30 to 15, 40 to 25, 50 to 30, 60 to 20)
        val bw = (rx - ox) / (bins.size + 0.8f)
        val maxH = by - h * 0.22f
        bins.forEachIndexed { idx, (mins, pct) ->
            val x = ox + bw * 0.4f + idx * bw
            val bh = (pct / 30f) * maxH
            val isUnder50 = mins < 50
            drawRect(
                if (isUnder50) palette.accentPrimary.copy(alpha = 0.70f) else GoldAccent.copy(alpha = 0.65f),
                topLeft = Offset(x, by - bh),
                size = Size(bw * 0.84f, bh),
            )
            drawContext.canvas.nativeCanvas.apply {
                drawText("${mins}m", x + bw * 0.42f, by + 22f, makeSocPaint(palette.textPrimary, 16f, true))
                drawText("$pct%", x + bw * 0.42f, by - bh - 6f, makeSocPaint(palette.textPrimary, 15f, true))
            }
        }
        drawContext.canvas.nativeCanvas.drawText("50% finish in < 50 min", w * 0.36f, h * 0.14f, makeSocPaint(palette.emeraldText, 16f, true))
    }
}

@Composable
private fun SecantsCircle2014Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val c = Offset(w * 0.36f, h * 0.50f)
        val r = h * 0.38f
        drawCircle(palette.accentDeep, r, c, style = Stroke(3.2f))

        val ptB = Offset(w * 0.84f, h * 0.50f)
        // Upper secant A-D-B
        val ptA = Offset(c.x - r * 0.65f, c.y - r * 0.76f)
        val ptD = Offset(c.x + r * 0.78f, c.y - r * 0.62f)
        // Lower secant C-E-B
        val ptC = Offset(c.x - r * 0.65f, c.y + r * 0.76f)
        val ptE = Offset(c.x + r * 0.78f, c.y + r * 0.62f)

        drawLine(palette.textPrimary, ptA, ptB, 3f)
        drawLine(palette.textPrimary, ptC, ptB, 3f)
        drawLine(CoralRed, ptC, ptD, 2.8f)

        listOf(ptA to "A", ptB to "B", ptC to "C", ptD to "D", ptE to "E").forEach { (pt, lbl) ->
            drawCircle(palette.accentPrimary, 5f, pt)
            drawContext.canvas.nativeCanvas.drawText(lbl, pt.x + (if (pt.x > c.x) 14f else -14f), pt.y, makeSocPaint(palette.textPrimary, 19f, true))
        }
        drawContext.canvas.nativeCanvas.apply {
            drawText("30°", ptB.x - 42f, ptB.y + 6f, makeSocPaint(CoralRed, 19f, true))
            drawText("45°", ptC.x + 38f, ptC.y - 10f, makeSocPaint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun LogGraph2015Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun px(x: Float) = w * 0.52f + x * (w * 0.09f)
        fun py(y: Float) = h * 0.54f - y * (h * 0.16f)

        drawSocArrow(palette.textSecondary, Offset(w * 0.10f, py(0f)), Offset(w * 0.90f, py(0f)), 2.5f, 9f)
        drawSocArrow(palette.textSecondary, Offset(px(0f), h * 0.92f), Offset(px(0f), h * 0.10f), 2.5f, 9f)
        // Vertical asymptote x = -3
        drawLine(CoralRed, Offset(px(-3f), h * 0.10f), Offset(px(-3f), h * 0.92f), 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
        // Curve log5(x + 3)
        val path = Path()
        for (i in 0..40) {
            val x = -2.92f + i * (6.8f / 40f)
            val y = kotlin.math.ln(x + 3f) / kotlin.math.ln(5f)
            val pt = Offset(px(x), py(y))
            if (i == 0) path.moveTo(pt.x, pt.y) else path.lineTo(pt.x, pt.y)
        }
        drawPath(path, palette.accentDeep, style = Stroke(3.8f, cap = StrokeCap.Round))
        drawCircle(palette.emeraldText, 6f, Offset(px(-2f), py(0f)))

        drawContext.canvas.nativeCanvas.apply {
            drawText("x = −3", px(-3f) - 24f, h * 0.20f, makeSocPaint(CoralRed, 18f, true))
            drawText("−2", px(-2f) + 12f, py(0f) + 22f, makeSocPaint(palette.emeraldText, 18f, true))
            drawText("y = log₅(x + 3)", px(2.2f), h * 0.22f, makeSocPaint(palette.accentDeep, 17f, true))
        }
    }
}

@Composable
private fun MediansTriangle2015Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ptA = Offset(w * 0.22f, h * 0.80f)
        val ptC = Offset(w * 0.78f, h * 0.80f)
        val ptB = Offset(w * 0.50f, h * 0.18f)
        val ptD = Offset((ptA.x + ptC.x) / 2f, (ptA.y + ptC.y) / 2f)
        val ptE = Offset((ptB.x + ptC.x) / 2f, (ptB.y + ptC.y) / 2f)
        val ptO = Offset((ptA.x + ptB.x + ptC.x) / 3f, (ptA.y + ptB.y + ptC.y) / 3f)

        val tri = Path().apply { moveTo(ptA.x, ptA.y); lineTo(ptB.x, ptB.y); lineTo(ptC.x, ptC.y); close() }
        drawPath(tri, palette.textPrimary, style = Stroke(3.2f))
        drawLine(palette.accentDeep, ptB, ptD, 3f)
        drawLine(CoralRed, ptA, ptE, 3f)
        drawCircle(GoldAccent, 6.5f, ptO)

        val p = makeSocPaint(palette.textPrimary, 19f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("A", ptA.x - 16f, ptA.y + 8f, p)
            drawText("B", ptB.x, ptB.y - 10f, p)
            drawText("C", ptC.x + 16f, ptC.y + 8f, p)
            drawText("D", ptD.x, ptD.y + 22f, p)
            drawText("E", ptE.x + 16f, ptE.y, p)
            drawText("O", ptO.x + 14f, ptO.y + 18f, makeSocPaint(GoldAccent, 20f, true))
        }
    }
}

@Composable
private fun IneqRegion2015Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun px(x: Float) = w * 0.34f + x * (w * 0.12f)
        fun py(y: Float) = h * 0.72f - y * (h * 0.16f)

        // Shaded upper region: above both x+y=3 and x+4y=2 (intersection at (10/3, -1/3))
        val shade = Path().apply {
            moveTo(px(-1f), py(4f))
            lineTo(px(3f), py(0f))
            lineTo(px(10f / 3f), py(-1f / 3f))
            lineTo(px(5f), py(-0.75f))
            lineTo(px(5f), py(4f))
            close()
        }
        drawPath(shade, palette.accentPrimary.copy(alpha = 0.24f))
        drawSocArrow(palette.textSecondary, Offset(w * 0.10f, py(0f)), Offset(w * 0.90f, py(0f)), 2.5f, 9f)
        drawSocArrow(palette.textSecondary, Offset(px(0f), h * 0.92f), Offset(px(0f), h * 0.08f), 2.5f, 9f)
        // Line x + y = 3
        drawLine(palette.accentDeep, Offset(px(-1f), py(4f)), Offset(px(4.2f), py(-1.2f)), 3.2f)
        // Line x + 4y = 2
        drawLine(CoralRed, Offset(px(-2f), py(1f)), Offset(px(4.8f), py(-0.7f)), 3.2f)

        drawContext.canvas.nativeCanvas.apply {
            drawText("(0, 3)", px(0f) - 24f, py(3f) - 4f, makeSocPaint(palette.accentDeep, 16f, true))
            drawText("(3, 0)", px(3f) + 12f, py(0f) + 20f, makeSocPaint(palette.accentDeep, 16f, true))
            drawText("(2, 0)", px(2f) - 8f, py(0f) + 20f, makeSocPaint(CoralRed, 16f, true))
            drawText("(0, ½)", px(0f) - 28f, py(0.5f) - 4f, makeSocPaint(CoralRed, 16f, true))
            drawText("Feasible", px(2.5f), py(2.2f), makeSocPaint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun TopoMap2015Soc(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val padL = w * 0.14f
        val padT = h * 0.14f
        val mw = w * 0.72f
        val mh = h * 0.68f
        drawRect(palette.glassMint.copy(alpha = 0.22f), Offset(padL, padT), Size(mw, mh))
        drawRect(palette.textSecondary, Offset(padL, padT), Size(mw, mh), style = Stroke(2.2f))

        // Concave hill L (>2500m) near top-left/center, contours tightly packed at peak L and wide near K bottom-left
        val peakL = Offset(padL + mw * 0.36f, padT + mh * 0.34f)
        val radii = listOf(0.14f to "2500m", 0.22f to "2100m", 0.34f to "1700m", 0.48f to "1500m", 0.64f to "1400m")
        radii.forEachIndexed { idx, (rScale, lbl) ->
            drawOval(
                palette.accentDeep.copy(alpha = 0.48f + idx * 0.08f),
                Offset(peakL.x - mw * rScale * 0.52f, peakL.y - mh * rScale * 0.45f),
                Size(mw * rScale * 1.15f, mh * rScale),
                style = Stroke(if (idx == 0 || idx == 3) 2.5f else 1.7f),
            )
            if (idx == 0 || idx == 3 || idx == 4) {
                drawContext.canvas.nativeCanvas.drawText(lbl, peakL.x + mw * rScale * 0.56f, peakL.y + mh * rScale * 0.18f, makeSocPaint(palette.emeraldText, 12f, true))
            }
        }
        // 1000 m contour in bottom-right corner
        drawArc(palette.accentPrimary, 170f, 100f, false, Offset(padL + mw * 0.72f, padT + mh * 0.66f), Size(mw * 0.44f, mh * 0.55f), style = Stroke(2.4f))

        // Key points L, K, N, V
        val ptL = peakL
        val ptK = Offset(padL + mw * 0.18f, padT + mh * 0.80f)
        val ptN = Offset(padL + mw * 0.54f, padT + mh * 0.58f)
        val ptV = Offset(padL + mw * 0.50f, padT + mh * 0.34f)
        drawLine(CoralRed, ptK, ptL, 2.2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))
        listOf(ptL to "L (>2500)", ptK to "K", ptN to "N", ptV to "V").forEach { (pt, lbl) ->
            drawCircle(CoralRed, 4.5f, pt)
            drawContext.canvas.nativeCanvas.drawText(lbl, pt.x + 16f, pt.y - 4f, makeSocPaint(CoralRed, 14f, true))
        }
        // North arrow top-right inside map + graticule coordinates on margins
        val nx = padL + mw * 0.90f
        drawSocArrow(palette.textPrimary, Offset(nx, padT + mh * 0.24f), Offset(nx, padT + mh * 0.06f), 2.5f, 8f)
        val coordPaint = makeSocPaint(palette.textSecondary, 12.5f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("N", nx, padT + mh * 0.05f, makeSocPaint(palette.textPrimary, 14f, true))
            drawText("33°36'E", padL + mw * 0.18f, padT - 6f, coordPaint)
            drawText("33°42'E", padL + mw * 0.50f, padT - 6f, coordPaint)
            drawText("33°48'E", padL + mw * 0.84f, padT - 6f, coordPaint)
            drawText("9°0'S", padL - 26f, padT + mh * 0.12f, coordPaint)
            drawText("9°6'S", padL - 26f, padT + mh * 0.36f, coordPaint)
            drawText("9°18'S", padL - 28f, padT + mh * 0.88f, coordPaint)
            drawText("1000m", padL + mw * 0.88f, padT + mh * 0.88f, makeSocPaint(palette.accentPrimary, 12f, true))
            drawText("RF 1:150,000  |  C.I. = 100 m", w * 0.50f, h * 0.94f, makeSocPaint(palette.textSecondary, 14f, true))
        }
    }
}
