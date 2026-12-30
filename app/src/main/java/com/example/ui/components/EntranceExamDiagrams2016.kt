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
import kotlin.math.pow
import kotlin.math.sin

internal fun entrance2016DiagramCaption(diagramId: String): String? = when (diagramId) {
    // 2016 Natural Science (14)
    "e2016_nat_sat_q48_exp" -> "Figure: Exponential Graph f(x) = (7/5)ˣ Passing Through (0, 1)"
    "e2016_nat_math_q07_region" -> "Figure: Shaded Relation Region R Bounded by x − y + 1 = 0 and x + y = 0"
    "e2016_nat_math_q13_ineq" -> "Figure: Shaded Feasible Region Bounded by 2x + y = 4 and 3x − y = 6"
    "e2016_nat_math_q26_exp" -> "Figure: Exponential Curve Passing Through (0, −1) and (1, 0) with Asymptote y = −2"
    "e2016_nat_math_q46_quad" -> "Figure: Downward Quadratic Parabola f(x) = ax² + bx + c with Roots x = 2 and x = 6"
    "e2016_nat_math_q50_circle" -> "Figure: Circle Center O with Inscribed ΔABC (∠ABC = 60°, ∠ACB = 40°)"
    "e2016_nat_math_q57_secants" -> "Figure: External Secants AB and AC Intersecting Circle O at D and E"
    "e2016_nat_bio_q32_eye" -> "Figure: Human Eye Cross-Section (Identify Structure Y Above Lens; X = Optic Nerve)"
    "e2016_nat_bio_q52_pyramid" -> "Figure: Four-Tier Ecological Pyramid of Biomass (Base to Apex)"
    "e2016_nat_chem_q01_ester" -> "Figure: Structural Formula CH₃−C(=O)−O−CH₃"
    "e2016_nat_chem_q12_cell" -> "Figure: Electrolytic Cell with Anode (Left), Cathode (Right), Mg²⁺ & Cl⁻ Ions"
    "e2016_nat_chem_q22_trend" -> "Figure: Periodic Table Trend Chart (Decreases Left→Right, Increases Top→Bottom)"
    "e2016_nat_chem_q39_acid" -> "Figure: Candidate Carbonyl Functional Group Formulas (A–D)"
    "e2016_nat_chem_q63_benzene" -> "Figure: Candidate Cyclic Hydrocarbon Ring Structures (A–D)"
    // 2016 Social Science (3)
    "e2016_soc_math_q09_quad" -> "Figure: Downward Quadratic Parabola Tangent at (2, 0) with y-Intercept (0, −8)"
    "e2016_soc_math_q56_ineq" -> "Figure: Candidate Shaded Regions for 2y + x ≥ 0, x − y ≤ 3, y ≤ 0 (A–D)"
    "e2016_soc_geo_q95_topo" -> "Topographic Map (Scale 1 cm to 2 km • Contours 1050–1300 m • Points M, P, X, Z, W, K, H)"
    else -> null
}

@Composable
internal fun RenderEntrance2016Diagram(diagramId: String, palette: SmartStudentPalette) {
    when (diagramId) {
        "e2016_nat_sat_q48_exp" -> Sat2016ExpGraph(palette)
        "e2016_nat_math_q07_region" -> Math2016NatRegionQ7(palette)
        "e2016_nat_math_q13_ineq" -> Math2016NatIneqQ13(palette)
        "e2016_nat_math_q26_exp" -> Math2016NatExpQ26(palette)
        "e2016_nat_math_q46_quad" -> Math2016NatQuadQ46(palette)
        "e2016_nat_math_q50_circle" -> Math2016NatCircleQ50(palette)
        "e2016_nat_math_q57_secants" -> Math2016NatSecantsQ57(palette)
        "e2016_nat_bio_q32_eye" -> Bio2016EyeQ32(palette)
        "e2016_nat_bio_q52_pyramid" -> Bio2016PyramidQ52(palette)
        "e2016_nat_chem_q01_ester" -> Chem2016EsterQ1(palette)
        "e2016_nat_chem_q12_cell" -> Chem2016CellQ12(palette)
        "e2016_nat_chem_q22_trend" -> Chem2016TrendQ22(palette)
        "e2016_nat_chem_q39_acid" -> Chem2016AcidQ39(palette)
        "e2016_nat_chem_q63_benzene" -> Chem2016BenzeneQ63(palette)
        "e2016_soc_math_q09_quad" -> Math2016SocQuadQ9(palette)
        "e2016_soc_math_q56_ineq" -> Math2016SocIneqQ56(palette)
        "e2016_soc_geo_q95_topo" -> Geo2016SocTopoMap(palette)
    }
}

private fun make2016Paint(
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

private fun DrawScope.draw2016Arrow(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float = 3.0f,
    headSize: Float = 10f,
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
private fun Sat2016ExpGraph(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.54f
        val oy = h * 0.68f
        val sx = w * 0.08f
        val sy = h * 0.16f
        val axPaint = make2016Paint(palette.textSecondary, 22f)
        draw2016Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.92f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.90f), Offset(ox, h * 0.08f), 2.5f)
        for (i in -5..3) {
            if (i != 0) {
                val tx = ox + i * sx
                drawLine(palette.textSecondary, Offset(tx, oy - 4f), Offset(tx, oy + 4f), 2f)
                drawContext.canvas.nativeCanvas.drawText("$i", tx, oy + 22f, axPaint)
            }
        }
        for (j in -1..3) {
            if (j != 0) {
                val ty = oy - j * sy
                drawLine(palette.textSecondary, Offset(ox - 4f, ty), Offset(ox + 4f, ty), 2f)
                drawContext.canvas.nativeCanvas.drawText("$j", ox - 16f, ty + 7f, axPaint)
            }
        }
        val curve = Path()
        var first = true
        for (step in 0..80) {
            val xVal = -5.0 + step * 8.2 / 80.0
            val yVal = (7.0 / 5.0).pow(xVal)
            val px = ox + xVal.toFloat() * sx
            val py = oy - yVal.toFloat() * sy
            if (first) {
                curve.moveTo(px, py)
                first = false
            } else {
                curve.lineTo(px, py)
            }
        }
        drawPath(curve, palette.accentPrimary, style = Stroke(4f, cap = StrokeCap.Round))
        drawCircle(CoralRed, 5f, Offset(ox, oy - sy))
        drawContext.canvas.nativeCanvas.drawText("f(x) = (7/5)ˣ", ox + sx * 1.9f, oy - sy * 2.2f, make2016Paint(palette.emeraldText, 24f, true))
        drawContext.canvas.nativeCanvas.drawText("x", w * 0.94f, oy + 8f, make2016Paint(palette.textPrimary, 24f, true))
        drawContext.canvas.nativeCanvas.drawText("y", ox + 14f, h * 0.12f, make2016Paint(palette.textPrimary, 24f, true))
    }
}

@Composable
private fun Math2016NatRegionQ7(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.52f
        val oy = h * 0.52f
        val s = minOf(w, h) * 0.12f
        fun pt(x: Float, y: Float) = Offset(ox + x * s, oy - y * s)

        // Shaded wedge R: x <= -0.5, bounded between y = -x (bottom) and y = x+1 (top)
        // Wait: at x = -3: y_top = -2? Wait: x-y+1=0 => y = x+1; at x=-3, y=-2. And x+y=0 => y=-x; at x=-3, y=+3!
        // For x < -0.5, -x > x+1, so y = -x is the UPPER line and y = x+1 is the LOWER line!
        val region = Path().apply {
            moveTo(pt(-0.5f, 0.5f).x, pt(-0.5f, 0.5f).y)
            lineTo(pt(-3.5f, 3.5f).x, pt(-3.5f, 3.5f).y)
            lineTo(pt(-3.5f, -2.5f).x, pt(-3.5f, -2.5f).y)
            close()
        }
        drawPath(region, palette.accentPrimary.copy(alpha = 0.25f))
        draw2016Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.92f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.92f), Offset(ox, h * 0.08f), 2.5f)
        drawLine(palette.textPrimary, pt(-3.4f, -2.4f), pt(2.6f, 3.6f), 3.2f)
        drawLine(palette.textPrimary, pt(-3.4f, 3.4f), pt(3.2f, -3.2f), 3.2f)
        drawCircle(CoralRed, 5f, pt(-0.5f, 0.5f))
        drawContext.canvas.nativeCanvas.drawText("R", pt(-2.4f, 0.4f).x, pt(-2.4f, 0.4f).y, make2016Paint(palette.emeraldText, 28f, true))
        drawContext.canvas.nativeCanvas.drawText("x − y + 1 = 0", pt(1.5f, 2.8f).x, pt(1.5f, 2.8f).y, make2016Paint(palette.textPrimary, 22f, true))
        drawContext.canvas.nativeCanvas.drawText("x + y = 0", pt(1.9f, -1.3f).x, pt(1.9f, -1.3f).y, make2016Paint(palette.textPrimary, 22f, true))
        drawContext.canvas.nativeCanvas.drawText("(−½, ½)", pt(-0.5f, 0.5f).x, pt(-0.5f, 0.5f).y - 16f, make2016Paint(CoralRed, 20f, true))
    }
}

@Composable
private fun Math2016NatIneqQ13(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.48f
        val oy = h * 0.52f
        val sx = w * 0.075f
        val sy = h * 0.068f
        fun pt(x: Float, y: Float) = Offset(ox + x * sx, oy - y * sy)

        // Shaded feasible region to the left of (2,0): below 2x+y=4 and above 3x-y=6
        val shade = Path().apply {
            moveTo(pt(2f, 0f).x, pt(2f, 0f).y)
            lineTo(pt(-1f, 6f).x, pt(-1f, 6f).y)
            lineTo(pt(-5f, 6f).x, pt(-5f, 6f).y)
            lineTo(pt(-5f, -6f).x, pt(-5f, -6f).y)
            lineTo(pt(0f, -6f).x, pt(0f, -6f).y)
            close()
        }
        drawPath(shade, palette.accentPrimary.copy(alpha = 0.24f))
        draw2016Arrow(palette.textSecondary, Offset(w * 0.06f, oy), Offset(w * 0.94f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.94f), Offset(ox, h * 0.06f), 2.5f)
        drawLine(palette.textPrimary, pt(-1.2f, 6.4f), pt(4.5f, -5.0f), 3.2f)
        drawLine(palette.textPrimary, pt(-0.2f, -6.6f), pt(4.2f, 6.6f), 3.2f)
        val p = make2016Paint(palette.textSecondary, 21f)
        drawContext.canvas.nativeCanvas.drawText("(0, 4)", pt(0f, 4f).x - 24f, pt(0f, 4f).y, p)
        drawContext.canvas.nativeCanvas.drawText("(2, 0)", pt(2f, 0f).x + 24f, pt(2f, 0f).y + 22f, p)
        drawContext.canvas.nativeCanvas.drawText("(0, −6)", pt(0f, -6f).x - 32f, pt(0f, -6f).y, p)
        drawContext.canvas.nativeCanvas.drawText("R", pt(-2.2f, 1.0f).x, pt(-2.2f, 1.0f).y, make2016Paint(palette.emeraldText, 28f, true))
    }
}

@Composable
private fun Math2016NatExpQ26(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.50f
        val oy = h * 0.45f
        val sx = w * 0.14f
        val sy = h * 0.16f
        drawLine(CoralRed.copy(alpha = 0.6f), Offset(w * 0.08f, oy + 2f * sy), Offset(w * 0.92f, oy + 2f * sy), 2.2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
        draw2016Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.92f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.92f), Offset(ox, h * 0.08f), 2.5f)
        val path = Path()
        var first = true
        for (i in 0..80) {
            val xv = -2.5 + i * 4.5 / 80.0
            val yv = 2.0.pow(xv) - 2.0
            val px = ox + xv.toFloat() * sx
            val py = oy - yv.toFloat() * sy
            if (first) { path.moveTo(px, py); first = false } else path.lineTo(px, py)
        }
        drawPath(path, palette.accentPrimary, style = Stroke(4f, cap = StrokeCap.Round))
        drawCircle(CoralRed, 5f, Offset(ox, oy + sy))
        drawCircle(CoralRed, 5f, Offset(ox + sx, oy))
        val p = make2016Paint(palette.textSecondary, 21f)
        drawContext.canvas.nativeCanvas.drawText("−1", ox - 18f, oy + sy + 6f, p)
        drawContext.canvas.nativeCanvas.drawText("−2", ox - 18f, oy + 2f * sy + 6f, p)
        drawContext.canvas.nativeCanvas.drawText("1", ox + sx, oy + 22f, p)
        drawContext.canvas.nativeCanvas.drawText("2", ox + 2f * sx, oy + 22f, p)
    }
}

@Composable
private fun Math2016NatQuadQ46(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.38f
        val oy = h * 0.56f
        val sx = w * 0.07f
        val sy = h * 0.085f
        draw2016Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.94f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.92f), Offset(ox, h * 0.08f), 2.5f)
        val path = Path()
        var first = true
        for (i in 0..80) {
            val xv = 0.2 + i * 7.6 / 80.0
            val yv = -0.38 * (xv - 2.0) * (xv - 6.0)
            val px = ox + xv.toFloat() * sx
            val py = oy - yv.toFloat() * sy
            if (first) { path.moveTo(px, py); first = false } else path.lineTo(px, py)
        }
        drawPath(path, palette.accentPrimary, style = Stroke(4f, cap = StrokeCap.Round))
        drawCircle(CoralRed, 5f, Offset(ox + 2f * sx, oy))
        drawCircle(CoralRed, 5f, Offset(ox + 6f * sx, oy))
        val p = make2016Paint(palette.textPrimary, 22f, true)
        drawContext.canvas.nativeCanvas.drawText("2", ox + 2f * sx, oy + 22f, p)
        drawContext.canvas.nativeCanvas.drawText("4", ox + 4f * sx, oy + 22f, make2016Paint(palette.textSecondary, 20f))
        drawContext.canvas.nativeCanvas.drawText("6", ox + 6f * sx, oy + 22f, p)
        drawContext.canvas.nativeCanvas.drawText("f(x) = ax²+bx+c", ox + 4.4f * sx, oy - 3.0f * sy, make2016Paint(palette.emeraldText, 22f, true))
    }
}

@Composable
private fun Math2016NatCircleQ50(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.5f
        val cy = size.height * 0.52f
        val r = minOf(size.width, size.height) * 0.38f
        drawCircle(palette.accentPrimary, r, Offset(cx, cy), style = Stroke(3.5f))
        drawCircle(CoralRed, 5f, Offset(cx, cy))
        val a = Offset(cx + r * cos(Math.toRadians(170.0)).toFloat(), cy + r * sin(Math.toRadians(170.0)).toFloat())
        val b = Offset(cx + r * cos(Math.toRadians(95.0)).toFloat(), cy + r * sin(Math.toRadians(95.0)).toFloat())
        val c = Offset(cx + r * cos(Math.toRadians(-35.0)).toFloat(), cy + r * sin(Math.toRadians(-35.0)).toFloat())
        drawLine(palette.textPrimary, a, b, 3f)
        drawLine(palette.textPrimary, b, c, 3f)
        drawLine(palette.textPrimary, a, c, 3f)
        drawLine(CoralRed, Offset(cx, cy), b, 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
        drawLine(CoralRed, Offset(cx, cy), c, 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
        val p = make2016Paint(palette.textPrimary, 24f, true)
        drawContext.canvas.nativeCanvas.drawText("A", a.x - 18f, a.y + 6f, p)
        drawContext.canvas.nativeCanvas.drawText("B", b.x - 6f, b.y + 24f, p)
        drawContext.canvas.nativeCanvas.drawText("C", c.x + 18f, c.y - 4f, p)
        drawContext.canvas.nativeCanvas.drawText("O", cx - 12f, cy - 10f, make2016Paint(CoralRed, 22f, true))
        drawContext.canvas.nativeCanvas.drawText("60°", b.x + 14f, b.y - 26f, make2016Paint(palette.emeraldText, 21f, true))
        drawContext.canvas.nativeCanvas.drawText("40°", c.x - 36f, c.y + 18f, make2016Paint(palette.emeraldText, 21f, true))
    }
}

@Composable
private fun Math2016NatSecantsQ57(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.68f
        val cy = size.height * 0.50f
        val r = minOf(size.width, size.height) * 0.36f
        drawCircle(palette.accentPrimary, r, Offset(cx, cy), style = Stroke(3.5f))
        drawCircle(CoralRed, 4.5f, Offset(cx, cy))
        val a = Offset(size.width * 0.14f, cy)
        val e = Offset(cx + r * cos(Math.toRadians(-115.0)).toFloat(), cy + r * sin(Math.toRadians(-115.0)).toFloat())
        val c = Offset(cx + r * cos(Math.toRadians(-40.0)).toFloat(), cy + r * sin(Math.toRadians(-40.0)).toFloat())
        val d = Offset(cx + r * cos(Math.toRadians(125.0)).toFloat(), cy + r * sin(Math.toRadians(125.0)).toFloat())
        val b = Offset(cx + r * cos(Math.toRadians(35.0)).toFloat(), cy + r * sin(Math.toRadians(35.0)).toFloat())
        drawLine(palette.textPrimary, a, c, 3f)
        drawLine(palette.textPrimary, a, b, 3f)
        drawLine(palette.emeraldText, b, e, 2.5f)
        drawLine(palette.emeraldText, c, d, 2.5f)
        val p = make2016Paint(palette.textPrimary, 23f, true)
        drawContext.canvas.nativeCanvas.drawText("A", a.x - 16f, a.y + 8f, p)
        drawContext.canvas.nativeCanvas.drawText("E", e.x - 8f, e.y - 12f, p)
        drawContext.canvas.nativeCanvas.drawText("C", c.x + 16f, c.y - 8f, p)
        drawContext.canvas.nativeCanvas.drawText("D", d.x - 8f, d.y + 24f, p)
        drawContext.canvas.nativeCanvas.drawText("B", b.x + 16f, b.y + 18f, p)
        drawContext.canvas.nativeCanvas.drawText("O", cx + 12f, cy + 6f, make2016Paint(CoralRed, 20f, true))
    }
}

@Composable
private fun Bio2016EyeQ32(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.54f
        val cy = size.height * 0.50f
        val rx = size.width * 0.24f
        val ry = size.height * 0.36f
        // Eyeball outer sclera
        drawOval(palette.accentPrimary, Offset(cx - rx, cy - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.5f))
        // Cornea bulge on left
        drawArc(palette.accentPrimary, 120f, 120f, false, Offset(cx - rx - 18f, cy - ry * 0.55f), Size(36f, ry * 1.1f), style = Stroke(3.2f))
        // Lens
        drawOval(palette.glassMint, Offset(cx - rx * 0.62f, cy - ry * 0.38f), Size(22f, ry * 0.76f))
        drawOval(palette.textPrimary, Offset(cx - rx * 0.62f, cy - ry * 0.38f), Size(22f, ry * 0.76f), style = Stroke(2.5f))
        // Ciliary muscles (top & bottom bulges above/below lens)
        val topMuscle = Offset(cx - rx * 0.56f, cy - ry * 0.62f)
        drawCircle(CoralRed, 8f, topMuscle)
        drawCircle(palette.textSecondary, 8f, Offset(cx - rx * 0.56f, cy + ry * 0.62f))
        drawLine(palette.textSecondary, topMuscle, Offset(cx - rx * 0.56f, cy - ry * 0.38f), 2f)
        // Optic nerve exit (X)
        drawLine(palette.textPrimary, Offset(cx + rx - 4f, cy - 10f), Offset(cx + rx + 36f, cy - 18f), 3f)
        drawLine(palette.textPrimary, Offset(cx + rx - 4f, cy + 10f), Offset(cx + rx + 36f, cy + 2f), 3f)
        draw2016Arrow(CoralRed, Offset(cx - rx - 58f, topMuscle.y), Offset(topMuscle.x - 10f, topMuscle.y), 2.8f)
        drawContext.canvas.nativeCanvas.drawText("Y", cx - rx - 74f, topMuscle.y + 8f, make2016Paint(CoralRed, 26f, true))
        drawContext.canvas.nativeCanvas.drawText("X", cx + rx + 48f, cy - 4f, make2016Paint(palette.textPrimary, 26f, true))
        drawContext.canvas.nativeCanvas.drawText("Lens", cx - rx * 0.32f, cy + 6f, make2016Paint(palette.textSecondary, 20f))
    }
}

@Composable
private fun Bio2016PyramidQ52(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val tierH = h * 0.18f
        val topY = h * 0.14f
        val widths = listOf(w * 0.18f, w * 0.32f, w * 0.48f, w * 0.66f)
        val labels = listOf("4th Trophic (Top)", "3rd Trophic Level", "2nd Trophic Level", "1st Trophic (Base)")
        widths.forEachIndexed { idx, tw ->
            val y = topY + idx * tierH
            drawRect(palette.accentPrimary.copy(alpha = 0.14f + idx * 0.05f), Offset(cx - tw / 2f, y), Size(tw, tierH))
            drawRect(palette.textPrimary, Offset(cx - tw / 2f, y), Size(tw, tierH), style = Stroke(2.6f))
            drawContext.canvas.nativeCanvas.drawText(labels[idx], cx, y + tierH * 0.62f, make2016Paint(palette.textPrimary, 21f, idx == 3))
        }
    }
}

@Composable
private fun Chem2016EsterQ1(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cy = size.height * 0.58f
        val cx = size.width * 0.50f
        val p = make2016Paint(palette.textPrimary, 28f, true)
        drawContext.canvas.nativeCanvas.drawText("CH₃", cx - 150f, cy + 10f, p)
        drawLine(palette.textPrimary, Offset(cx - 115f, cy), Offset(cx - 60f, cy), 3.2f)
        drawContext.canvas.nativeCanvas.drawText("C", cx - 42f, cy + 10f, p)
        drawLine(palette.textPrimary, Offset(cx - 46f, cy - 18f), Offset(cx - 46f, cy - 64f), 3f)
        drawLine(palette.textPrimary, Offset(cx - 38f, cy - 18f), Offset(cx - 38f, cy - 64f), 3f)
        drawContext.canvas.nativeCanvas.drawText("O", cx - 42f, cy - 72f, make2016Paint(CoralRed, 28f, true))
        drawLine(palette.textPrimary, Offset(cx - 22f, cy), Offset(cx + 35f, cy), 3.2f)
        drawContext.canvas.nativeCanvas.drawText("O", cx + 52f, cy + 10f, make2016Paint(CoralRed, 28f, true))
        drawLine(palette.textPrimary, Offset(cx + 72f, cy), Offset(cx + 125f, cy), 3.2f)
        drawContext.canvas.nativeCanvas.drawText("CH₃", cx + 160f, cy + 10f, p)
    }
}

@Composable
private fun Chem2016CellQ12(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val bx = w * 0.28f
        val by = h * 0.34f
        val bw = w * 0.44f
        val bh = h * 0.56f
        drawRect(palette.accentPrimary.copy(alpha = 0.12f), Offset(bx, by + bh * 0.22f), Size(bw, bh * 0.78f))
        drawRect(palette.textPrimary, Offset(bx, by), Size(bw, bh), style = Stroke(3f))
        // Electrodes
        val ax = bx + bw * 0.22f
        val cx = bx + bw * 0.78f
        drawRect(palette.textSecondary, Offset(ax - 8f, by + 16f), Size(16f, bh * 0.65f))
        drawRect(palette.textSecondary, Offset(cx - 8f, by + 16f), Size(16f, bh * 0.65f))
        // Battery & electron flow arrows
        drawLine(palette.textPrimary, Offset(ax, by + 16f), Offset(ax, h * 0.14f), 2.5f)
        drawLine(palette.textPrimary, Offset(cx, by + 16f), Offset(cx, h * 0.14f), 2.5f)
        drawLine(palette.textPrimary, Offset(ax, h * 0.14f), Offset(cx, h * 0.14f), 2.5f)
        drawRect(palette.card, Offset(w * 0.45f, h * 0.08f), Size(w * 0.10f, h * 0.12f))
        drawRect(CoralRed, Offset(w * 0.45f, h * 0.08f), Size(w * 0.10f, h * 0.12f), style = Stroke(2.8f))
        draw2016Arrow(CoralRed, Offset(cx + 22f, h * 0.14f), Offset(cx + 22f, h * 0.30f), 2.5f)
        drawContext.canvas.nativeCanvas.drawText("Electrons (e⁻)", cx + 92f, h * 0.22f, make2016Paint(CoralRed, 20f, true))
        draw2016Arrow(palette.emeraldText, Offset(w * 0.50f, by + bh * 0.42f), Offset(cx - 18f, by + bh * 0.42f), 2.5f)
        drawContext.canvas.nativeCanvas.drawText("Mg²⁺", w * 0.47f, by + bh * 0.36f, make2016Paint(palette.emeraldText, 22f, true))
        draw2016Arrow(CoralRed, Offset(w * 0.50f, by + bh * 0.66f), Offset(ax + 18f, by + bh * 0.66f), 2.5f)
        drawContext.canvas.nativeCanvas.drawText("Cl⁻", w * 0.53f, by + bh * 0.60f, make2016Paint(CoralRed, 22f, true))
        drawContext.canvas.nativeCanvas.drawText("Anode", ax, by + bh + 22f, make2016Paint(palette.textPrimary, 21f, true))
        drawContext.canvas.nativeCanvas.drawText("Cathode", cx, by + bh + 22f, make2016Paint(palette.textPrimary, 21f, true))
    }
}

@Composable
private fun Chem2016TrendQ22(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val px = w * 0.26f
        val py = h * 0.34f
        val pw = w * 0.56f
        val ph = h * 0.52f
        val pt = Path().apply {
            moveTo(px, py)
            lineTo(px + pw * 0.12f, py)
            lineTo(px + pw * 0.12f, py + ph * 0.28f)
            lineTo(px + pw * 0.72f, py + ph * 0.28f)
            lineTo(px + pw * 0.72f, py)
            lineTo(px + pw, py)
            lineTo(px + pw, py + ph)
            lineTo(px, py + ph)
            close()
        }
        drawPath(pt, palette.accentPrimary.copy(alpha = 0.14f))
        drawPath(pt, palette.textPrimary, style = Stroke(2.8f))
        draw2016Arrow(CoralRed, Offset(px, h * 0.20f), Offset(px + pw, h * 0.20f), 3.4f)
        drawContext.canvas.nativeCanvas.drawText("Decrease →", px + pw * 0.50f, h * 0.14f, make2016Paint(CoralRed, 23f, true))
        draw2016Arrow(palette.emeraldText, Offset(w * 0.16f, py), Offset(w * 0.16f, py + ph), 3.4f)
        drawContext.canvas.nativeCanvas.drawText("Increases ↓", w * 0.10f, py + ph * 0.54f, make2016Paint(palette.emeraldText, 21f, true))
        drawContext.canvas.nativeCanvas.drawText("Periodic Properties", px + pw * 0.48f, py + ph * 0.70f, make2016Paint(palette.textPrimary, 22f, true))
    }
}

@Composable
private fun Chem2016AcidQ39(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cells = listOf(
            Triple("A.", Offset(w * 0.26f, h * 0.30f), "R − C(=O) − OR"),
            Triple("C.", Offset(w * 0.74f, h * 0.30f), "R − C(=O) − H"),
            Triple("B.", Offset(w * 0.26f, h * 0.74f), "R − C(=O) − OH"),
            Triple("D.", Offset(w * 0.74f, h * 0.74f), "R − C(=O) − R"),
        )
        cells.forEach { (lbl, pos, txt) ->
            drawRect(palette.glassMint.copy(alpha = 0.35f), Offset(pos.x - w * 0.21f, pos.y - h * 0.17f), Size(w * 0.42f, h * 0.34f))
            drawRect(palette.softBorder, Offset(pos.x - w * 0.21f, pos.y - h * 0.17f), Size(w * 0.42f, h * 0.34f), style = Stroke(1.8f))
            drawContext.canvas.nativeCanvas.drawText("$lbl  $txt", pos.x, pos.y + 8f, make2016Paint(palette.textPrimary, 23f, true))
        }
    }
}

@Composable
private fun Chem2016BenzeneQ63(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun drawHex(cx: Float, cy: Float, r: Float, innerRing: Boolean = false, extraBond: Boolean = false, stubUp: Boolean = false) {
            val hex = Path()
            for (k in 0..5) {
                val ang = Math.toRadians(60.0 * k - 90.0)
                val x = cx + r * cos(ang).toFloat()
                val y = cy + r * sin(ang).toFloat()
                if (k == 0) hex.moveTo(x, y) else hex.lineTo(x, y)
            }
            hex.close()
            drawPath(hex, palette.textPrimary, style = Stroke(2.8f))
            if (innerRing) drawCircle(palette.accentPrimary, r * 0.48f, Offset(cx, cy), style = Stroke(2.5f))
            if (extraBond) {
                val x1 = cx + r * 0.72f * cos(Math.toRadians(30.0)).toFloat()
                val y1 = cy + r * 0.72f * sin(Math.toRadians(30.0)).toFloat()
                val x2 = cx + r * 0.72f * cos(Math.toRadians(-30.0)).toFloat()
                val y2 = cy + r * 0.72f * sin(Math.toRadians(-30.0)).toFloat()
                drawLine(palette.textPrimary, Offset(x1, y1), Offset(x2, y2), 2.5f)
            }
            if (stubUp) drawLine(palette.textPrimary, Offset(cx, cy - r), Offset(cx, cy - r - 12f), 2.8f)
        }
        val r = minOf(w, h) * 0.15f
        // A: naphthalene
        drawContext.canvas.nativeCanvas.drawText("A.", w * 0.14f, h * 0.28f, make2016Paint(palette.textPrimary, 23f, true))
        drawHex(w * 0.26f, h * 0.26f, r, innerRing = true)
        drawHex(w * 0.26f + r * 1.72f, h * 0.26f, r, innerRing = false)
        // B: cyclohexane derivative
        drawContext.canvas.nativeCanvas.drawText("B.", w * 0.14f, h * 0.74f, make2016Paint(palette.textPrimary, 23f, true))
        drawHex(w * 0.30f, h * 0.74f, r, stubUp = true)
        // C: benzene
        drawContext.canvas.nativeCanvas.drawText("C.", w * 0.60f, h * 0.28f, make2016Paint(palette.textPrimary, 23f, true))
        drawHex(w * 0.74f, h * 0.26f, r, innerRing = true)
        // D: cyclohexene
        drawContext.canvas.nativeCanvas.drawText("D.", w * 0.60f, h * 0.74f, make2016Paint(palette.textPrimary, 23f, true))
        drawHex(w * 0.74f, h * 0.74f, r, extraBond = true)
    }
}

@Composable
private fun Math2016SocQuadQ9(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.34f
        val oy = h * 0.24f
        val sx = w * 0.10f
        val sy = h * 0.065f
        draw2016Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.92f, oy), 2.5f)
        draw2016Arrow(palette.textSecondary, Offset(ox, h * 0.94f), Offset(ox, h * 0.06f), 2.5f)
        val path = Path()
        var first = true
        for (i in 0..80) {
            val xv = -0.2 + i * 4.4 / 80.0
            val yv = -2.0 * (xv - 2.0) * (xv - 2.0)
            val px = ox + xv.toFloat() * sx
            val py = oy - yv.toFloat() * sy
            if (first) { path.moveTo(px, py); first = false } else path.lineTo(px, py)
        }
        drawPath(path, palette.accentPrimary, style = Stroke(4f, cap = StrokeCap.Round))
        drawCircle(CoralRed, 5f, Offset(ox + 2f * sx, oy))
        drawCircle(CoralRed, 5f, Offset(ox, oy + 8f * sy))
        val p = make2016Paint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.drawText("2", ox + 2f * sx, oy - 12f, p)
        drawContext.canvas.nativeCanvas.drawText("4", ox + 4f * sx, oy - 12f, make2016Paint(palette.textSecondary, 20f))
        drawContext.canvas.nativeCanvas.drawText("−8", ox - 24f, oy + 8f * sy + 6f, p)
    }
}

@Composable
private fun Math2016SocIneqQ56(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val quads = listOf(
            Triple("A", Offset(w * 0.25f, h * 0.26f), 0),
            Triple("C", Offset(w * 0.74f, h * 0.26f), 1),
            Triple("B", Offset(w * 0.25f, h * 0.74f), 2),
            Triple("D", Offset(w * 0.74f, h * 0.74f), 3),
        )
        quads.forEach { (lbl, center, mode) ->
            val ox = center.x - 16f
            val oy = center.y - 6f
            val s = 14f
            fun pt(x: Float, y: Float) = Offset(ox + x * s, oy - y * s)
            val shade = Path()
            when (mode) {
                0 -> {
                    // Triangle (0,0), (3,0), (2,-1) — Correct Answer A
                    shade.moveTo(pt(0f, 0f).x, pt(0f, 0f).y)
                    shade.lineTo(pt(3f, 0f).x, pt(3f, 0f).y)
                    shade.lineTo(pt(2f, -1f).x, pt(2f, -1f).y)
                    shade.close()
                }
                1 -> {
                    // Right wedge
                    shade.moveTo(pt(2f, -1f).x, pt(2f, -1f).y)
                    shade.lineTo(pt(4.5f, 1.5f).x, pt(4.5f, 1.5f).y)
                    shade.lineTo(pt(4.5f, -2.2f).x, pt(4.5f, -2.2f).y)
                    shade.close()
                }
                2 -> {
                    // Left quadrant below y=0 and left of x-y=3
                    shade.moveTo(pt(-1.5f, 0f).x, pt(-1.5f, 0f).y)
                    shade.lineTo(pt(0f, 0f).x, pt(0f, 0f).y)
                    shade.lineTo(pt(2f, -1f).x, pt(2f, -1f).y)
                    shade.lineTo(pt(0f, -3f).x, pt(0f, -3f).y)
                    shade.lineTo(pt(-1.5f, -3f).x, pt(-1.5f, -3f).y)
                    shade.close()
                }
                else -> {
                    // Bottom wedge below (2,-1)
                    shade.moveTo(pt(2f, -1f).x, pt(2f, -1f).y)
                    shade.lineTo(pt(-0.5f, -3.5f).x, pt(-0.5f, -3.5f).y)
                    shade.lineTo(pt(4.5f, -3.5f).x, pt(4.5f, -3.5f).y)
                    shade.lineTo(pt(4.5f, -2.25f).x, pt(4.5f, -2.25f).y)
                    shade.close()
                }
            }
            drawPath(shade, palette.accentPrimary.copy(alpha = 0.28f))
            drawLine(palette.textSecondary, Offset(ox - 24f, oy), Offset(ox + 68f, oy), 1.8f)
            drawLine(palette.textSecondary, Offset(ox, oy + 46f), Offset(ox, oy - 24f), 1.8f)
            drawLine(palette.textPrimary, pt(-1.2f, 0.6f), pt(4.4f, -2.2f), 2f)
            drawLine(palette.textPrimary, pt(-0.4f, -3.4f), pt(4.4f, 1.4f), 2f)
            drawContext.canvas.nativeCanvas.drawText("$lbl.", ox - 44f, oy + 6f, make2016Paint(palette.textPrimary, 21f, true))
        }
    }
}

@Composable
private fun Geo2016SocTopoMap(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val padL = w * 0.12f
        val padT = h * 0.08f
        val mw = w * 0.78f
        val mh = h * 0.78f
        drawRect(palette.glassMint.copy(alpha = 0.18f), Offset(padL, padT), Size(mw, mh))
        drawRect(palette.textSecondary, Offset(padL, padT), Size(mw, mh), style = Stroke(2.2f))

        // Peak at P on left-center (1300m, 1250m)
        val pPt = Offset(padL + mw * 0.20f, padT + mh * 0.44f)
        drawOval(palette.textPrimary, Offset(pPt.x - mw * 0.10f, pPt.y - mh * 0.22f), Size(mw * 0.20f, mh * 0.44f), style = Stroke(2.8f))
        drawOval(palette.textSecondary, Offset(pPt.x - mw * 0.15f, pPt.y - mh * 0.34f), Size(mw * 0.30f, mh * 0.68f), style = Stroke(2.0f))

        // 1200m, 1150m, 1100m, H dashed, 1050m sloping east with valley U around K
        val c1200 = Path().apply {
            moveTo(padL + mw * 0.28f, padT)
            cubicTo(padL + mw * 0.42f, padT + mh * 0.35f, padL + mw * 0.42f, padT + mh * 0.70f, padL + mw * 0.48f, padT + mh)
        }
        drawPath(c1200, palette.textPrimary, style = Stroke(2.8f))

        val c1150 = Path().apply {
            moveTo(padL + mw * 0.42f, padT)
            cubicTo(padL + mw * 0.50f, padT + mh * 0.35f, padL + mw * 0.52f, padT + mh * 0.68f, padL + mw * 0.56f, padT + mh)
        }
        drawPath(c1150, palette.textSecondary, style = Stroke(2.0f))

        // 1100m contour forming valley U pointing upslope around K
        val c1100 = Path().apply {
            moveTo(padL + mw * 0.58f, padT)
            quadraticTo(padL + mw * 0.72f, padT + mh * 0.20f, padL + mw, padT + mh * 0.22f)
            moveTo(padL + mw, padT + mh * 0.36f)
            quadraticTo(padL + mw * 0.58f, padT + mh * 0.30f, padL + mw * 0.68f, padT + mh)
        }
        drawPath(c1100, palette.textSecondary, style = Stroke(2.0f))

        // Supplementary dashed contour H between 1100m and 1050m
        val cH = Path().apply {
            moveTo(padL + mw * 0.72f, padT + mh * 0.52f)
            quadraticTo(padL + mw * 0.76f, padT + mh * 0.72f, padL + mw * 0.78f, padT + mh)
        }
        drawPath(cH, CoralRed, style = Stroke(2.2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))))

        val c1050 = Path().apply {
            moveTo(padL + mw * 0.80f, padT + mh * 0.58f)
            quadraticTo(padL + mw * 0.84f, padT + mh * 0.80f, padL + mw * 0.86f, padT + mh)
        }
        drawPath(c1050, palette.textSecondary, style = Stroke(2.0f))

        // Points: M (school flag top-left), P, X, Z, W, K, H
        val mPt = Offset(padL + mw * 0.06f, padT + mh * 0.10f)
        drawRect(palette.textPrimary, Offset(mPt.x - 6f, mPt.y), Size(12f, 8f))
        drawLine(palette.textPrimary, Offset(mPt.x, mPt.y), Offset(mPt.x, mPt.y - 11f), 2f)
        drawLine(CoralRed, Offset(mPt.x, mPt.y - 11f), Offset(mPt.x + 8f, mPt.y - 8f), 2.5f)

        val xPt = Offset(padL + mw * 0.41f, padT + mh * 0.58f)
        val zPt = Offset(padL + mw * 0.14f, padT + mh * 0.86f)
        val wPt = Offset(padL + mw * 0.56f, padT + mh * 0.82f)
        val kPt = Offset(padL + mw * 0.64f, padT + mh * 0.25f)
        val hPt = Offset(padL + mw * 0.75f, padT + mh * 0.68f)

        drawLine(palette.emeraldText, pPt, wPt, 2.0f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f)))
        listOf(pPt to "P", xPt to "X", zPt to "Z", wPt to "W", kPt to "K", hPt to "H").forEach { (pt, name) ->
            drawCircle(CoralRed, 4.5f, pt)
            drawContext.canvas.nativeCanvas.drawText(name, pt.x + 10f, pt.y - 6f, make2016Paint(palette.textPrimary, 19f, true))
        }
        drawContext.canvas.nativeCanvas.drawText("M", mPt.x + 14f, mPt.y + 4f, make2016Paint(palette.textPrimary, 19f, true))
        drawContext.canvas.nativeCanvas.drawText("1300", pPt.x + 12f, pPt.y - 36f, make2016Paint(palette.textPrimary, 16f, true))
        drawContext.canvas.nativeCanvas.drawText("1200", padL + mw * 0.42f, padT + mh * 0.52f, make2016Paint(palette.textSecondary, 16f))
        drawContext.canvas.nativeCanvas.drawText("1150", padL + mw * 0.51f, padT + mh * 0.42f, make2016Paint(palette.textSecondary, 16f))
        drawContext.canvas.nativeCanvas.drawText("1100", padL + mw * 0.68f, padT + mh * 0.84f, make2016Paint(palette.textSecondary, 16f))
        drawContext.canvas.nativeCanvas.drawText("1050", padL + mw * 0.87f, padT + mh * 0.88f, make2016Paint(palette.textSecondary, 16f))

        // North arrow & scale
        draw2016Arrow(palette.textPrimary, Offset(padL + mw + 18f, padT + 38f), Offset(padL + mw + 18f, padT + 6f), 2.5f, 8f)
        drawContext.canvas.nativeCanvas.drawText("N", padL + mw + 18f, padT + 56f, make2016Paint(palette.textPrimary, 18f, true))
        drawContext.canvas.nativeCanvas.drawText("Scale: 1 cm to 2 km", w * 0.50f, h * 0.96f, make2016Paint(palette.emeraldText, 19f, true))
    }
}
