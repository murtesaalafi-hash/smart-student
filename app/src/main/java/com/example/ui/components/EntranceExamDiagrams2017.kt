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
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

internal fun entrance2017DiagramCaption(diagramId: String): String? = when (diagramId) {
    // 2017 Natural Science Physics (4)
    "e2017_nat_phys_q11" -> "Figure: 2 kg Block on Smooth Horizontal Surface (F₁ →, F₂ = 1 N ←, a = 1.5 m/s² →)"
    "e2017_nat_phys_q16" -> "Figure: Box of Mass m Pushed Up Rough Inclined Plane (Angle θ, Friction μ)"
    "e2017_nat_phys_q22" -> "Figure: Mercury Barometer Column Supporting Atmospheric Pressure (h = 76 cm)"
    "e2017_nat_phys_q27" -> "Figure: DC Circuit with R₁, R₂ in Series Feeding Parallel Branch (R₃ ∥ R₄)"
    // 2017 Natural Science Mathematics (5)
    "e2017_nat_math_q13" -> "Figure: Frequency Histogram of Sample Values (12 to 17)"
    "e2017_nat_math_q15" -> "Figure: Triangle Vector Addition (V = AB, U = BC, Resultant AC)"
    "e2017_nat_math_q25" -> "Figure: Periodic Wave Graph on [−π/2, 5π/2] with Amplitude 1"
    "e2017_nat_math_q27" -> "Figure: Inscribed Angles in Circle (∠AFE = 55°, ∠CPE = 30°, Find ∠AMC)"
    "e2017_nat_math_q34" -> "Figure: Rational Function Graph with Vertical Asymptotes at x = ±1"
    // 2017 Natural Science SAT (2)
    "e2017_nat_sat_q36" -> "Figure: Square Subdivided by Both Diagonals & Horizontal/Vertical Midlines"
    "e2017_nat_sat_q46" -> "Figure: Study Patterns Bar Graph (32 Days Distribution)"
    // 2017 Natural Science Biology (5)
    "e2017_nat_bio_q10" -> "Figure: Schematic Human Heart Chambers (I, II, III, IV)"
    "e2017_nat_bio_q15" -> "Figure: Four-Tier Ecological Pyramid of Biomass (I = Base to IV = Apex)"
    "e2017_nat_bio_q39" -> "Figure: X-Linked Color Blindness Pedigree (Gen II: Carrier Female × Normal Male)"
    "e2017_nat_bio_q81" -> "Figure: DNA Nucleotide Sequence Comparison (Original vs. Mutated Codon 3)"
    "e2017_nat_bio_q90" -> "Figure: Human Eye Cross-Section (I Cornea/Lens, II Retina, III Optic Nerve, IV Iris)"
    // 2017 Natural Science Chemistry (7)
    "e2017_nat_chem_q23" -> "Figure: Branched Haloalkane Structure (10-Carbon Longest Chain)"
    "e2017_nat_chem_q25" -> "Figure: Candidate Alkene Isomer Structural Formulas (A–D)"
    "e2017_nat_chem_q45" -> "Figure: Beryllium Valence Orbital Hybridization Diagrams (A–D)"
    "e2017_nat_chem_q55" -> "Figure: Structural Formula CH₃−CH(OH)−CH₂−CH(OH)−CH₃"
    "e2017_nat_chem_q56" -> "Figure: Dicarboxylic Acid Structure HOOC−CH₂−CH(Cl)−(CH₂)₄−COOH"
    "e2017_nat_chem_q66" -> "Figure: Zn / Metal B Galvanic Cell (Voltmeter E°cell = 0.51 V)"
    "e2017_nat_chem_q76" -> "Figure: Candidate Addition Polymer Repeating Units (A–D)"
    // 2017 Social Science Mathematics (6)
    "e2017_soc_math_q04" -> "Figure: Triangles ΔABC and ΔEFD with Congruence Marks"
    "e2017_soc_math_q07" -> "Figure: Parallelogram ABCD (Base 7 cm) & Right Isosceles ΔAPB (Hypotenuse 4 cm)"
    "e2017_soc_math_q25" -> "Figure: Candidate Quadratic Graphs A–D for f(x) = (x − 1)² − 1"
    "e2017_soc_math_q33" -> "Figure: Candidate Trigonometric Graphs A–D on [−π, π]"
    "e2017_soc_math_q47" -> "Figure: Circle with External Secants ABC & AED (∠BAE = 50°, ∠CBD = 80°)"
    "e2017_soc_math_q56" -> "Figure: Candidate Logarithmic & Exponential Graphs A–D"
    // 2017 Social Science Geography (1) & SAT (2)
    "e2017_soc_geo_q98" -> "Topographic Map (4' Latitude Grid • Index Contour 'G' = 2400 m • Feature 'H')"
    "e2017_soc_sat_q48" -> "Figure: Rectangle Divided by Both Diagonals and Vertical Mid-Segment"
    "e2017_soc_sat_q57" -> "Figure: Histogram of Monthly Employee Salaries (in Thousands of Birr)"
    else -> null
}

@Composable
internal fun RenderEntrance2017Diagram(diagramId: String, palette: SmartStudentPalette) {
    when (diagramId) {
        "e2017_nat_phys_q11" -> Phys2017ForcesQ11(palette)
        "e2017_nat_phys_q16" -> Phys2017InclineQ16(palette)
        "e2017_nat_phys_q22" -> Phys2017BarometerQ22(palette)
        "e2017_nat_phys_q27" -> Phys2017CircuitQ27(palette)
        "e2017_nat_math_q13" -> Math2017NatHistogramQ13(palette)
        "e2017_nat_math_q15" -> Math2017NatVectorTriQ15(palette)
        "e2017_nat_math_q25" -> Math2017NatSineQ25(palette)
        "e2017_nat_math_q27" -> Math2017NatCircleQ27(palette)
        "e2017_nat_math_q34" -> Math2017NatRationalQ34(palette)
        "e2017_nat_sat_q36" -> Sat2017NatSquareQ36(palette)
        "e2017_nat_sat_q46" -> Sat2017NatStudyBarQ46(palette)
        "e2017_nat_bio_q10" -> Bio2017HeartQ10(palette)
        "e2017_nat_bio_q15" -> Bio2017PyramidQ15(palette)
        "e2017_nat_bio_q39" -> Bio2017PedigreeQ39(palette)
        "e2017_nat_bio_q81" -> Bio2017DnaMutQ81(palette)
        "e2017_nat_bio_q90" -> Bio2017EyeQ90(palette)
        else -> RenderEntrance2017DiagramPart2(diagramId, palette)
    }
}

internal fun make2017Paint(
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

internal fun DrawScope.draw2017Arrow(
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
private fun Phys2017ForcesQ11(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val floorY = h * 0.72f
        val boxW = w * 0.22f
        val boxH = h * 0.30f
        val bx = w * 0.39f
        val by = floorY - boxH
        drawLine(palette.textSecondary, Offset(w * 0.12f, floorY), Offset(w * 0.88f, floorY), 4f)
        drawRect(palette.accentPrimary.copy(alpha = 0.22f), Offset(bx, by), Size(boxW, boxH))
        drawRect(palette.accentDeep, Offset(bx, by), Size(boxW, boxH), style = Stroke(3f))
        val midY = by + boxH / 2f
        draw2017Arrow(palette.emeraldText, Offset(bx + boxW, midY), Offset(bx + boxW + w * 0.18f, midY), 4f, 12f)
        draw2017Arrow(CoralRed, Offset(bx, midY), Offset(bx - w * 0.14f, midY), 4f, 12f)
        draw2017Arrow(GoldAccent, Offset(bx, by - 22f), Offset(bx + boxW, by - 22f), 3f, 10f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("2 kg", bx + boxW / 2f, midY + 8f, make2017Paint(palette.textPrimary, 24f, true))
            drawText("F₁ = ?", bx + boxW + w * 0.10f, midY - 14f, make2017Paint(palette.emeraldText, 22f, true))
            drawText("F₂ = 1 N", bx - w * 0.08f, midY - 14f, make2017Paint(CoralRed, 22f, true))
            drawText("a = 1.5 m/s²", bx + boxW / 2f, by - 30f, make2017Paint(GoldAccent, 21f, true))
            drawText("Frictionless Surface", w * 0.50f, floorY + 26f, make2017Paint(palette.textSecondary, 18f))
        }
    }
}

@Composable
private fun Phys2017InclineQ16(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val p0 = Offset(w * 0.16f, h * 0.82f)
        val p1 = Offset(w * 0.84f, h * 0.82f)
        val p2 = Offset(w * 0.84f, h * 0.24f)
        val ramp = Path().apply { moveTo(p0.x, p0.y); lineTo(p1.x, p1.y); lineTo(p2.x, p2.y); close() }
        drawPath(ramp, palette.glassMint.copy(alpha = 0.35f))
        drawPath(ramp, palette.textPrimary, style = Stroke(3f))
        drawArc(GoldAccent, 180f, 32f, false, Offset(p0.x - 40f, p0.y - 40f), Size(80f, 80f), style = Stroke(3f))
        val cx = w * 0.52f
        val cy = h * 0.50f
        drawCircle(palette.accentPrimary.copy(alpha = 0.28f), 22f, Offset(cx, cy))
        drawCircle(palette.accentDeep, 22f, Offset(cx, cy), style = Stroke(3f))
        draw2017Arrow(palette.emeraldText, Offset(cx, cy), Offset(cx + 68f, cy - 58f), 4f, 11f)
        draw2017Arrow(CoralRed, Offset(cx, cy), Offset(cx - 52f, cy + 44f), 3.5f, 10f)
        draw2017Arrow(palette.textSecondary, Offset(cx, cy), Offset(cx, cy + 56f), 3f, 9f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("m", cx, cy + 7f, make2017Paint(palette.textPrimary, 21f, true))
            drawText("F (effort)", cx + 92f, cy - 60f, make2017Paint(palette.emeraldText, 20f, true))
            drawText("f_k = μN", cx - 72f, cy + 36f, make2017Paint(CoralRed, 19f, true))
            drawText("mg", cx + 18f, cy + 58f, make2017Paint(palette.textSecondary, 19f, true))
            drawText("θ", p0.x + 56f, p0.y - 12f, make2017Paint(GoldAccent, 24f, true))
        }
    }
}

@Composable
private fun Phys2017BarometerQ22(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val dishX = w * 0.28f
        val dishW = w * 0.44f
        val dishTop = h * 0.68f
        val dishBot = h * 0.88f
        val liqSurface = h * 0.74f
        drawRect(palette.accentPrimary.copy(alpha = 0.25f), Offset(dishX, liqSurface), Size(dishW, dishBot - liqSurface))
        drawRect(palette.textPrimary, Offset(dishX, dishTop), Size(dishW, dishBot - dishTop), style = Stroke(3f))
        val tubeX = w * 0.46f
        val tubeW = w * 0.08f
        val tubeTop = h * 0.14f
        val colTop = h * 0.28f
        drawRect(palette.card, Offset(tubeX, tubeTop), Size(tubeW, liqSurface - tubeTop))
        drawRect(palette.accentPrimary.copy(alpha = 0.45f), Offset(tubeX, colTop), Size(tubeW, liqSurface - colTop))
        drawRect(palette.textPrimary, Offset(tubeX, tubeTop), Size(tubeW, dishBot - tubeTop - 10f), style = Stroke(3f))
        draw2017Arrow(CoralRed, Offset(dishX + 24f, dishTop - 30f), Offset(dishX + 24f, liqSurface - 4f), 3f, 9f)
        draw2017Arrow(CoralRed, Offset(dishX + dishW - 24f, dishTop - 30f), Offset(dishX + dishW - 24f, liqSurface - 4f), 3f, 9f)
        drawLine(palette.emeraldText, Offset(tubeX + tubeW + 18f, colTop), Offset(tubeX + tubeW + 18f, liqSurface), 3f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("Vacuum", tubeX + tubeW / 2f, tubeTop + 18f, make2017Paint(palette.textSecondary, 17f, true))
            drawText("h = 76 cm", tubeX + tubeW + 64f, (colTop + liqSurface) / 2f, make2017Paint(palette.emeraldText, 21f, true))
            drawText("P_atm", dishX + 24f, dishTop - 36f, make2017Paint(CoralRed, 19f, true))
            drawText("P_atm", dishX + dishW - 24f, dishTop - 36f, make2017Paint(CoralRed, 19f, true))
            drawText("Hg (ρ = 13.6×10³)", w * 0.50f, dishBot - 8f, make2017Paint(palette.textPrimary, 17f, true))
        }
    }
}

@Composable
private fun Phys2017CircuitQ27(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val lx = w * 0.16f
        val jx = w * 0.56f
        val rx = w * 0.84f
        val ty = h * 0.24f
        val my = h * 0.50f
        val by = h * 0.78f
        val wire = palette.textPrimary
        drawLine(wire, Offset(lx, ty), Offset(jx, ty), 3f)
        drawLine(wire, Offset(lx, ty), Offset(lx, my - 18f), 3f)
        drawLine(wire, Offset(lx, my + 18f), Offset(lx, by), 3f)
        drawLine(wire, Offset(lx, by), Offset(rx, by), 3f)
        // Battery symbol at left
        drawLine(CoralRed, Offset(lx - 18f, my - 8f), Offset(lx + 18f, my - 8f), 4f)
        drawLine(palette.textPrimary, Offset(lx - 10f, my + 8f), Offset(lx + 10f, my + 8f), 4f)
        // R1 & R2 boxes on top branch
        drawRect(palette.glassMint, Offset(w * 0.25f, ty - 12f), Size(46f, 24f))
        drawRect(palette.accentDeep, Offset(w * 0.25f, ty - 12f), Size(46f, 24f), style = Stroke(2.5f))
        drawRect(palette.glassMint, Offset(w * 0.41f, ty - 12f), Size(46f, 24f))
        drawRect(palette.accentDeep, Offset(w * 0.41f, ty - 12f), Size(46f, 24f), style = Stroke(2.5f))
        // Parallel split R3 & R4 between jx and rx
        val y3 = h * 0.18f
        val y4 = h * 0.52f
        drawLine(wire, Offset(jx, ty), Offset(jx, y3), 3f)
        drawLine(wire, Offset(jx, ty), Offset(jx, y4), 3f)
        drawLine(wire, Offset(jx, y3), Offset(rx, y3), 3f)
        drawLine(wire, Offset(jx, y4), Offset(rx, y4), 3f)
        drawLine(wire, Offset(rx, y3), Offset(rx, by), 3f)
        drawRect(palette.glassMint, Offset((jx + rx) / 2f - 24f, y3 - 12f), Size(48f, 24f))
        drawRect(palette.emeraldText, Offset((jx + rx) / 2f - 24f, y3 - 12f), Size(48f, 24f), style = Stroke(2.5f))
        drawRect(palette.glassMint, Offset((jx + rx) / 2f - 24f, y4 - 12f), Size(48f, 24f))
        drawRect(palette.emeraldText, Offset((jx + rx) / 2f - 24f, y4 - 12f), Size(48f, 24f), style = Stroke(2.5f))
        drawCircle(CoralRed, 4.5f, Offset(jx, ty))
        drawCircle(CoralRed, 4.5f, Offset(rx, y4))
        drawContext.canvas.nativeCanvas.apply {
            drawText("V", lx - 28f, my + 6f, make2017Paint(CoralRed, 22f, true))
            drawText("R₁", w * 0.25f + 23f, ty - 20f, make2017Paint(palette.textPrimary, 20f, true))
            drawText("R₂", w * 0.41f + 23f, ty - 20f, make2017Paint(palette.textPrimary, 20f, true))
            drawText("R₃", (jx + rx) / 2f, y3 + 30f, make2017Paint(palette.emeraldText, 20f, true))
            drawText("R₄", (jx + rx) / 2f, y4 + 30f, make2017Paint(palette.emeraldText, 20f, true))
        }
    }
}

@Composable
private fun Math2017NatHistogramQ13(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.16f
        val endX = w * 0.90f
        val baseY = h * 0.78f
        val topY = h * 0.16f
        val freqs = listOf(12 to 2, 13 to 2, 14 to 1, 15 to 0, 16 to 2, 17 to 1)
        val step = (endX - ox) / freqs.size
        val barW = step * 0.72f
        val unitH = (baseY - topY) / 2.2f
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(endX + 16f, baseY), 2.5f)
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(ox, topY - 16f), 2.5f)
        freqs.forEachIndexed { idx, (value, f) ->
            val bx = ox + idx * step + step * 0.14f
            if (f > 0) {
                val bh = f * unitH
                drawRect(palette.accentPrimary.copy(alpha = 0.35f), Offset(bx, baseY - bh), Size(barW, bh))
                drawRect(palette.accentDeep, Offset(bx, baseY - bh), Size(barW, bh), style = Stroke(2.5f))
            }
            drawContext.canvas.nativeCanvas.drawText("$value", bx + barW / 2f, baseY + 24f, make2017Paint(palette.textPrimary, 20f, true))
        }
        drawContext.canvas.nativeCanvas.apply {
            drawText("1", ox - 18f, baseY - unitH + 6f, make2017Paint(palette.textSecondary, 20f))
            drawText("2", ox - 18f, baseY - 2f * unitH + 6f, make2017Paint(palette.textSecondary, 20f))
            drawText("Freq", ox - 24f, topY - 4f, make2017Paint(palette.textPrimary, 17f, true))
            drawText("Value (x)", w * 0.54f, h * 0.95f, make2017Paint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun Math2017NatVectorTriQ15(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val a = Offset(w * 0.20f, h * 0.76f)
        val b = Offset(w * 0.74f, h * 0.76f)
        val c = Offset(w * 0.58f, h * 0.22f)
        draw2017Arrow(palette.accentDeep, a, b, 4f, 12f)
        draw2017Arrow(palette.emeraldText, b, c, 4f, 12f)
        drawLine(CoralRed, a, c, 3.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
        draw2017Arrow(CoralRed, Offset((a.x + c.x) * 0.5f, (a.y + c.y) * 0.5f), c, 3.5f, 12f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("A", a.x - 18f, a.y + 8f, make2017Paint(palette.textPrimary, 24f, true))
            drawText("B", b.x + 18f, b.y + 8f, make2017Paint(palette.textPrimary, 24f, true))
            drawText("C", c.x, c.y - 12f, make2017Paint(palette.textPrimary, 24f, true))
            drawText("V = AB", (a.x + b.x) / 2f, a.y + 26f, make2017Paint(palette.accentDeep, 21f, true))
            drawText("U = BC", (b.x + c.x) / 2f + 44f, (b.y + c.y) / 2f, make2017Paint(palette.emeraldText, 21f, true))
            drawText("AC = V + U", (a.x + c.x) / 2f - 48f, (a.y + c.y) / 2f - 10f, make2017Paint(CoralRed, 21f, true))
        }
    }
}

@Composable
private fun Math2017NatSineQ25(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val oy = h * 0.50f
        val sx = w * 0.78f / (3f * PI.toFloat())
        val ox = w * 0.24f
        val sy = h * 0.34f
        draw2017Arrow(palette.textSecondary, Offset(w * 0.06f, oy), Offset(w * 0.94f, oy), 2.5f)
        draw2017Arrow(palette.textSecondary, Offset(ox, h * 0.90f), Offset(ox, h * 0.08f), 2.5f)
        val path = Path()
        for (i in 0..120) {
            val xv = -PI / 2.0 + i * (3.0 * PI) / 120.0
            val yv = sin(xv)
            val px = ox + xv.toFloat() * sx
            val py = oy - yv.toFloat() * sy
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        drawPath(path, palette.accentPrimary, style = Stroke(4f, cap = StrokeCap.Round))
        val p = make2017Paint(palette.textSecondary, 18f, true)
        listOf(-0.5f to "-π/2", 0.5f to "π/2", 1.0f to "π", 1.5f to "3π/2", 2.0f to "2π").forEach { (m, lbl) ->
            val tx = ox + m * PI.toFloat() * sx
            drawLine(palette.textSecondary, Offset(tx, oy - 4f), Offset(tx, oy + 4f), 2f)
            drawContext.canvas.nativeCanvas.drawText(lbl, tx, oy + 22f, p)
        }
        drawContext.canvas.nativeCanvas.apply {
            drawText("1", ox - 16f, oy - sy + 6f, p)
            drawText("−1", ox - 20f, oy + sy + 6f, p)
            drawText("y = sin x", w * 0.72f, h * 0.16f, make2017Paint(palette.emeraldText, 21f, true))
        }
    }
}

@Composable
private fun Math2017NatCircleQ27(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.50f
        val cy = size.height * 0.52f
        val r = minOf(size.width, size.height) * 0.39f
        drawCircle(palette.accentPrimary, r, Offset(cx, cy), style = Stroke(3.2f))
        fun ptDeg(deg: Double) = Offset(cx + r * cos(Math.toRadians(deg)).toFloat(), cy + r * sin(Math.toRadians(deg)).toFloat())
        val f = ptDeg(-130.0)
        val a = ptDeg(160.0)
        val e = ptDeg(25.0)
        val c = ptDeg(-35.0)
        val p = ptDeg(95.0)
        val m = ptDeg(-80.0)
        drawLine(palette.textPrimary, f, a, 2.5f)
        drawLine(palette.textPrimary, f, e, 2.5f)
        drawLine(palette.emeraldText, p, c, 2.5f)
        drawLine(palette.emeraldText, p, e, 2.5f)
        drawLine(CoralRed, m, a, 2.5f)
        drawLine(CoralRed, m, c, 2.5f)
        val lblP = make2017Paint(palette.textPrimary, 20f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("F", f.x - 14f, f.y - 8f, lblP)
            drawText("M", m.x + 8f, m.y - 10f, make2017Paint(CoralRed, 20f, true))
            drawText("C", c.x + 14f, c.y - 4f, lblP)
            drawText("E", e.x + 14f, e.y + 10f, lblP)
            drawText("P", p.x, p.y + 20f, lblP)
            drawText("A", a.x - 14f, a.y + 8f, lblP)
            drawText("55°", f.x + 10f, f.y + 28f, make2017Paint(palette.textSecondary, 18f, true))
            drawText("30°", p.x + 6f, p.y - 22f, make2017Paint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun Math2017NatRationalQ34(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.50f
        val oy = h * 0.50f
        val sx = w * 0.14f
        val sy = h * 0.14f
        val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
        drawLine(CoralRed.copy(alpha = 0.65f), Offset(ox - sx, h * 0.08f), Offset(ox - sx, h * 0.92f), 2.2f, pathEffect = dash)
        drawLine(CoralRed.copy(alpha = 0.65f), Offset(ox + sx, h * 0.08f), Offset(ox + sx, h * 0.92f), 2.2f, pathEffect = dash)
        draw2017Arrow(palette.textSecondary, Offset(w * 0.08f, oy), Offset(w * 0.92f, oy), 2.5f)
        draw2017Arrow(palette.textSecondary, Offset(ox, h * 0.92f), Offset(ox, h * 0.08f), 2.5f)
        fun plotBranch(xStart: Double, xEnd: Double) {
            val path = Path()
            var first = true
            for (i in 0..40) {
                val x = xStart + i * (xEnd - xStart) / 40.0
                val y = (x / (x * x - 1.0)).coerceIn(-2.7, 2.7)
                val px = ox + x.toFloat() * sx
                val py = oy - y.toFloat() * sy
                if (first) { path.moveTo(px, py); first = false } else path.lineTo(px, py)
            }
            drawPath(path, palette.accentPrimary, style = Stroke(3.6f, cap = StrokeCap.Round))
        }
        plotBranch(-2.8, -1.16)
        plotBranch(-0.84, 0.84)
        plotBranch(1.16, 2.8)
        drawCircle(palette.emeraldText, 4.5f, Offset(ox, oy))
        drawContext.canvas.nativeCanvas.apply {
            drawText("−1", ox - sx - 12f, oy + 20f, make2017Paint(CoralRed, 19f, true))
            drawText("1", ox + sx + 10f, oy + 20f, make2017Paint(CoralRed, 19f, true))
            drawText("y = f(x)", w * 0.78f, h * 0.16f, make2017Paint(palette.emeraldText, 20f, true))
        }
    }
}

@Composable
private fun Sat2017NatSquareQ36(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val side = minOf(size.width, size.height) * 0.74f
        val left = (size.width - side) / 2f
        val top = (size.height - side) / 2f
        val right = left + side
        val bottom = top + side
        val midX = left + side / 2f
        val midY = top + side / 2f
        drawRect(palette.glassMint.copy(alpha = 0.22f), Offset(left, top), Size(side, side))
        drawRect(palette.textPrimary, Offset(left, top), Size(side, side), style = Stroke(3.5f))
        drawLine(palette.accentDeep, Offset(left, top), Offset(right, bottom), 3f)
        drawLine(palette.accentDeep, Offset(right, top), Offset(left, bottom), 3f)
        drawLine(palette.emeraldText, Offset(midX, top), Offset(midX, bottom), 3f)
        drawLine(palette.emeraldText, Offset(left, midY), Offset(right, midY), 3f)
    }
}

@Composable
private fun Sat2017NatStudyBarQ46(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.16f
        val endX = w * 0.90f
        val baseY = h * 0.78f
        val topY = h * 0.18f
        val bars = listOf("2h" to 10, "4h" to 7, "6h" to 7, "8h" to 5, "10h" to 3)
        val step = (endX - ox) / bars.size
        val barW = step * 0.64f
        val unitH = (baseY - topY) / 11f
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(endX + 12f, baseY), 2.5f)
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(ox, topY - 12f), 2.5f)
        bars.forEachIndexed { idx, (lbl, days) ->
            val bx = ox + idx * step + step * 0.18f
            val bh = days * unitH
            drawRect(palette.accentPrimary.copy(alpha = 0.35f), Offset(bx, baseY - bh), Size(barW, bh))
            drawRect(palette.accentDeep, Offset(bx, baseY - bh), Size(barW, bh), style = Stroke(2.4f))
            drawContext.canvas.nativeCanvas.drawText("$days", bx + barW / 2f, baseY - bh - 6f, make2017Paint(CoralRed, 19f, true))
            drawContext.canvas.nativeCanvas.drawText(lbl, bx + barW / 2f, baseY + 22f, make2017Paint(palette.textPrimary, 19f, true))
        }
        drawContext.canvas.nativeCanvas.drawText("Days", ox - 20f, topY - 2f, make2017Paint(palette.textSecondary, 17f, true))
        drawContext.canvas.nativeCanvas.drawText("Study Hours / Day (Total = 32 Days)", w * 0.54f, h * 0.96f, make2017Paint(palette.emeraldText, 17f, true))
    }
}

@Composable
private fun Bio2017HeartQ10(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.50f
        val cy = h * 0.52f
        val rx = w * 0.22f
        val ry = h * 0.36f
        // Outer schematic heart oval divided into 4 chambers: I (RA), II (RV), III (LV, thick wall), IV (LA)
        drawOval(palette.accentPrimary.copy(alpha = 0.14f), Offset(cx - rx, cy - ry), Size(rx * 2f, ry * 2f))
        drawOval(palette.textPrimary, Offset(cx - rx, cy - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.2f))
        // Thick muscular wall for III (Left Ventricle on anatomical left = viewer right)
        drawArc(CoralRed, 5f, 85f, false, Offset(cx - rx + 4f, cy - ry + 4f), Size(rx * 2f - 8f, ry * 2f - 8f), style = Stroke(7f))
        drawLine(palette.textPrimary, Offset(cx, cy - ry + 6f), Offset(cx, cy + ry - 6f), 4f)
        drawLine(palette.textPrimary, Offset(cx - rx + 8f, cy - 6f), Offset(cx + rx - 8f, cy - 6f), 3f)
        val p = make2017Paint(palette.textPrimary, 23f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("I", cx - rx * 0.45f, cy - ry * 0.30f, p)
            drawText("II", cx - rx * 0.45f, cy + ry * 0.46f, p)
            drawText("IV", cx + rx * 0.45f, cy - ry * 0.30f, p)
            drawText("III", cx + rx * 0.45f, cy + ry * 0.46f, make2017Paint(CoralRed, 25f, true))
            drawText("Right Side", cx - rx - 52f, cy, make2017Paint(palette.textSecondary, 17f))
            drawText("Left Side (Aorta ↑)", cx + rx + 66f, cy, make2017Paint(palette.emeraldText, 17f, true))
        }
    }
}

@Composable
private fun Bio2017PyramidQ15(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val tierH = h * 0.18f
        val topY = h * 0.14f
        val tiers = listOf(
            Triple(w * 0.18f, "IV (Tertiary)", 0.32f),
            Triple(w * 0.34f, "III (Secondary)", 0.24f),
            Triple(w * 0.50f, "II (Primary)", 0.18f),
            Triple(w * 0.68f, "I (Producers)", 0.12f),
        )
        tiers.forEachIndexed { idx, (tw, lbl, alpha) ->
            val y = topY + idx * tierH
            drawRect(palette.accentPrimary.copy(alpha = alpha), Offset(cx - tw / 2f, y), Size(tw, tierH))
            drawRect(palette.textPrimary, Offset(cx - tw / 2f, y), Size(tw, tierH), style = Stroke(2.6f))
            drawContext.canvas.nativeCanvas.drawText(lbl, cx, y + tierH * 0.64f, make2017Paint(palette.textPrimary, 20f, idx >= 1))
        }
    }
}

@Composable
private fun Bio2017PedigreeQ39(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val r = 17f
        val y1 = h * 0.22f
        val y2 = h * 0.58f
        // Gen I: Normal Carrier Female (circle) x Normal Male (square)
        val p1x = w * 0.28f
        val p2x = w * 0.44f
        drawLine(palette.textPrimary, Offset(p1x + r, y1), Offset(p2x - r, y1), 2.5f)
        drawArc(palette.textPrimary, 90f, 180f, true, Offset(p1x - r, y1 - r), Size(2f * r, 2f * r))
        drawCircle(palette.textPrimary, r, Offset(p1x, y1), style = Stroke(2.8f))
        drawRect(palette.card, Offset(p2x - r, y1 - r), Size(2f * r, 2f * r))
        drawRect(palette.textPrimary, Offset(p2x - r, y1 - r), Size(2f * r, 2f * r), style = Stroke(2.8f))
        val midI = (p1x + p2x) / 2f
        drawLine(palette.textPrimary, Offset(midI, y1), Offset(midI, h * 0.40f), 2.5f)
        drawLine(palette.textPrimary, Offset(w * 0.24f, h * 0.40f), Offset(w * 0.54f, h * 0.40f), 2.5f)
        // Gen II: Carrier Female x Normal Male (highlighted cross)
        val cFemX = w * 0.54f
        val cMaleX = w * 0.74f
        drawLine(palette.textPrimary, Offset(cFemX, h * 0.40f), Offset(cFemX, y2 - r), 2.5f)
        drawLine(palette.textPrimary, Offset(w * 0.24f, h * 0.40f), Offset(w * 0.24f, y2 - r), 2.5f)
        drawRect(CoralRed, Offset(w * 0.24f - r, y2 - r), Size(2f * r, 2f * r))
        drawArc(palette.emeraldText, 90f, 180f, true, Offset(cFemX - r, y2 - r), Size(2f * r, 2f * r))
        drawCircle(palette.emeraldText, r, Offset(cFemX, y2), style = Stroke(3f))
        drawLine(palette.emeraldText, Offset(cFemX + r, y2), Offset(cMaleX - r, y2), 3f)
        drawRect(palette.card, Offset(cMaleX - r, y2 - r), Size(2f * r, 2f * r))
        drawRect(palette.emeraldText, Offset(cMaleX - r, y2 - r), Size(2f * r, 2f * r), style = Stroke(3f))
        val midII = (cFemX + cMaleX) / 2f
        drawLine(CoralRed, Offset(midII, y2), Offset(midII, h * 0.84f), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        drawContext.canvas.nativeCanvas.apply {
            drawText("Gen I", w * 0.12f, y1 + 6f, make2017Paint(palette.textSecondary, 18f, true))
            drawText("Gen II", w * 0.12f, y2 + 6f, make2017Paint(palette.emeraldText, 18f, true))
            drawText("XᴴXʰ × XᴴY", midII, y2 - 26f, make2017Paint(palette.emeraldText, 19f, true))
            drawText("Offspring ?", midII, h * 0.94f, make2017Paint(CoralRed, 19f, true))
        }
    }
}

@Composable
private fun Bio2017DnaMutQ81(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val codonsOrig = listOf("GAC", "GGG", "ATT", "GAG", "GAG")
        val codonsMut = listOf("GAC", "GGG", "ATG", "GAG", "GAG")
        val bw = w * 0.15f
        val gap = w * 0.025f
        val startX = (w - (5 * bw + 4 * gap)) / 2f
        val y1 = h * 0.24f
        val y2 = h * 0.64f
        codonsOrig.forEachIndexed { idx, txt ->
            val x = startX + idx * (bw + gap)
            val isTarget = idx == 2
            drawRect(if (isTarget) GoldAccent.copy(alpha = 0.25f) else palette.glassMint, Offset(x, y1), Size(bw, 38f))
            drawRect(if (isTarget) GoldAccent else palette.softBorder, Offset(x, y1), Size(bw, 38f), style = Stroke(2f))
            drawContext.canvas.nativeCanvas.drawText(txt, x + bw / 2f, y1 + 26f, make2017Paint(palette.textPrimary, 21f, true))
        }
        codonsMut.forEachIndexed { idx, txt ->
            val x = startX + idx * (bw + gap)
            val isTarget = idx == 2
            drawRect(if (isTarget) CoralRed.copy(alpha = 0.22f) else palette.glassMint, Offset(x, y2), Size(bw, 38f))
            drawRect(if (isTarget) CoralRed else palette.softBorder, Offset(x, y2), Size(bw, 38f), style = Stroke(2.4f))
            drawContext.canvas.nativeCanvas.drawText(txt, x + bw / 2f, y2 + 26f, make2017Paint(if (isTarget) CoralRed else palette.textPrimary, 21f, true))
        }
        val mid3 = startX + 2 * (bw + gap) + bw / 2f
        draw2017Arrow(CoralRed, Offset(mid3, y1 + 40f), Offset(mid3, y2 - 4f), 2.8f, 9f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("Original Strand", w * 0.5f, h * 0.14f, make2017Paint(palette.emeraldText, 19f, true))
            drawText("Mutated Strand (T → G)", w * 0.5f, h * 0.94f, make2017Paint(CoralRed, 19f, true))
        }
    }
}

@Composable
private fun Bio2017EyeQ90(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.48f
        val cy = size.height * 0.50f
        val rx = size.width * 0.23f
        val ry = size.height * 0.36f
        drawOval(palette.accentPrimary, Offset(cx - rx, cy - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.5f))
        drawArc(palette.accentDeep, 120f, 120f, false, Offset(cx - rx - 16f, cy - ry * 0.55f), Size(32f, ry * 1.1f), style = Stroke(3.2f))
        drawOval(palette.glassMint, Offset(cx - rx * 0.55f, cy - ry * 0.34f), Size(20f, ry * 0.68f))
        drawOval(palette.textPrimary, Offset(cx - rx * 0.55f, cy - ry * 0.34f), Size(20f, ry * 0.68f), style = Stroke(2.4f))
        // Iris diaphragm IV (upper & lower flaps in front of lens)
        val irisTop = Offset(cx - rx * 0.72f, cy - ry * 0.34f)
        val irisBot = Offset(cx - rx * 0.72f, cy + ry * 0.34f)
        drawLine(CoralRed, Offset(irisTop.x, irisTop.y - 24f), irisTop, 7f, cap = StrokeCap.Round)
        drawLine(CoralRed, irisBot, Offset(irisBot.x, irisBot.y + 24f), 7f, cap = StrokeCap.Round)
        // Optic nerve III
        drawLine(palette.textPrimary, Offset(cx + rx - 4f, cy - 10f), Offset(cx + rx + 36f, cy - 16f), 3f)
        drawLine(palette.textPrimary, Offset(cx + rx - 4f, cy + 10f), Offset(cx + rx + 36f, cy + 4f), 3f)
        draw2017Arrow(CoralRed, Offset(cx - rx - 66f, irisTop.y - 8f), Offset(irisTop.x - 8f, irisTop.y - 8f), 2.8f)
        drawContext.canvas.nativeCanvas.apply {
            drawText("I (Lens)", cx - rx * 0.34f, cy - ry - 10f, make2017Paint(palette.textPrimary, 19f, true))
            drawText("II (Retina)", cx + rx * 0.56f, cy - ry * 0.68f, make2017Paint(palette.emeraldText, 19f, true))
            drawText("III", cx + rx + 48f, cy, make2017Paint(palette.textPrimary, 22f, true))
            drawText("IV", cx - rx - 82f, irisTop.y, make2017Paint(CoralRed, 24f, true))
        }
    }
}
