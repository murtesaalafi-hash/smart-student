package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import com.example.ui.theme.CoralRed
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SmartStudentPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin

@Composable
internal fun RenderEntrance2017DiagramPart2(diagramId: String, palette: SmartStudentPalette) {
    when (diagramId) {
        "e2017_nat_chem_q23" -> Chem2017HaloalkaneQ23(palette)
        "e2017_nat_chem_q25" -> Chem2017AlkeneIsomersQ25(palette)
        "e2017_nat_chem_q45" -> Chem2017OrbitalsQ45(palette)
        "e2017_nat_chem_q55" -> Chem2017DiolQ55(palette)
        "e2017_nat_chem_q56" -> Chem2017DiacidQ56(palette)
        "e2017_nat_chem_q66" -> Chem2017GalvanicCellQ66(palette)
        "e2017_nat_chem_q76" -> Chem2017PolymersQ76(palette)
        "e2017_soc_math_q04" -> Math2017SocTrianglesQ04(palette)
        "e2017_soc_math_q07" -> Math2017SocParallelogramQ07(palette)
        "e2017_soc_math_q25" -> Math2017SocParabolasQ25(palette)
        "e2017_soc_math_q33" -> Math2017SocTrigGridQ33(palette)
        "e2017_soc_math_q47" -> Math2017SocCircleQ47(palette)
        "e2017_soc_math_q56" -> Math2017SocExpLogGridQ56(palette)
        "e2017_soc_geo_q98" -> Geo2017SocTopoMapQ98(palette)
        "e2017_soc_sat_q48" -> Sat2017SocRectQ48(palette)
        "e2017_soc_sat_q57" -> Sat2017SocSalaryHistQ57(palette)
    }
}

@Composable
private fun Chem2017HaloalkaneQ23(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val y = h * 0.44f
        val p = make2017Paint(palette.textPrimary, 20f, true)
        drawRect(palette.glassMint.copy(alpha = 0.25f), Offset(w * 0.04f, h * 0.16f), Size(w * 0.92f, h * 0.68f))
        drawContext.canvas.nativeCanvas.apply {
            drawText("CH₃−CH−CH₂−CH−CH₂−CH−CH₂−CH−CH₂CH₃", w * 0.50f, y, p)
            drawText("|", w * 0.21f, y + 22f, p)
            drawText("CH₃", w * 0.21f, y + 44f, make2017Paint(palette.emeraldText, 18f, true))
            drawText("|", w * 0.37f, y + 22f, p)
            drawText("Cl", w * 0.37f, y + 44f, make2017Paint(CoralRed, 18f, true))
            drawText("|", w * 0.54f, y + 22f, p)
            drawText("Cl", w * 0.54f, y + 44f, make2017Paint(CoralRed, 18f, true))
            drawText("|", w * 0.70f, y + 22f, p)
            drawText("CH₃", w * 0.70f, y + 44f, make2017Paint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun Chem2017AlkeneIsomersQ25(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cells = listOf(
            Triple("A.", Offset(w * 0.26f, h * 0.28f), "CH₃−CH(CH₃)−CH=CH₂"),
            Triple("C.", Offset(w * 0.74f, h * 0.28f), "CH₃−C(CH₃)=CH−CH₃"),
            Triple("B.", Offset(w * 0.26f, h * 0.72f), "CH₃−CH₂−C(CH₃)=CH₂"),
            Triple("D.", Offset(w * 0.74f, h * 0.72f), "CH₃−CH=CH−CH₂−CH₃"),
        )
        cells.forEach { (lbl, pos, txt) ->
            drawRect(palette.glassMint.copy(alpha = 0.3f), Offset(pos.x - w * 0.22f, pos.y - h * 0.18f), Size(w * 0.44f, h * 0.36f))
            drawRect(palette.softBorder, Offset(pos.x - w * 0.22f, pos.y - h * 0.18f), Size(w * 0.44f, h * 0.36f), style = Stroke(1.8f))
            drawContext.canvas.nativeCanvas.drawText("$lbl $txt", pos.x, pos.y + 7f, make2017Paint(palette.textPrimary, 18f, true))
        }
    }
}

@Composable
private fun Chem2017OrbitalsQ45(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val slots = listOf(
            Triple("A (2s¹ 2p¹)", Offset(w * 0.26f, h * 0.28f), listOf("↑", "↑", " ", " ")),
            Triple("B (2s¹ 2p⁰)", Offset(w * 0.74f, h * 0.28f), listOf("↑", " ", " ", " ")),
            Triple("C (sp + 2p²)", Offset(w * 0.26f, h * 0.72f), listOf("↑", "↑", " ", " ")),
            Triple("D (4×sp³)", Offset(w * 0.74f, h * 0.72f), listOf("↑", "↑", "↑", "↑")),
        )
        slots.forEachIndexed { idx, (lbl, pos, arrows) ->
            drawRect(palette.glassMint.copy(alpha = 0.22f), Offset(pos.x - w * 0.22f, pos.y - h * 0.19f), Size(w * 0.44f, h * 0.38f))
            drawRect(palette.softBorder, Offset(pos.x - w * 0.22f, pos.y - h * 0.19f), Size(w * 0.44f, h * 0.38f), style = Stroke(1.8f))
            drawContext.canvas.nativeCanvas.drawText(lbl, pos.x, pos.y - 18f, make2017Paint(palette.emeraldText, 18f, true))
            val boxSz = 26f
            val baseBx = pos.x - 58f
            arrows.forEachIndexed { bIdx, arr ->
                val bx = baseBx + bIdx * (boxSz + 4f) + (if (idx == 0 && bIdx >= 1) 8f else if (idx == 2 && bIdx >= 2) 10f else 0f)
                drawRect(palette.textPrimary, Offset(bx, pos.y - 4f), Size(boxSz, boxSz), style = Stroke(2f))
                if (arr.isNotBlank()) {
                    drawContext.canvas.nativeCanvas.drawText(arr, bx + boxSz / 2f, pos.y + 17f, make2017Paint(CoralRed, 20f, true))
                }
            }
        }
    }
}

@Composable
private fun Chem2017DiolQ55(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.5f
        val cy = size.height * 0.42f
        val p = make2017Paint(palette.textPrimary, 24f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("CH₃ − CH − CH₂ − CH − CH₃", cx, cy, p)
            drawText("|", cx - 72f, cy + 26f, p)
            drawText("OH", cx - 72f, cy + 52f, make2017Paint(CoralRed, 23f, true))
            drawText("|", cx + 68f, cy + 26f, p)
            drawText("OH", cx + 68f, cy + 52f, make2017Paint(CoralRed, 23f, true))
        }
    }
}

@Composable
private fun Chem2017DiacidQ56(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.5f
        val cy = size.height * 0.42f
        val p = make2017Paint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("HOOC − CH₂ − CH − (CH₂)₄ − COOH", cx, cy, p)
            drawText("|", cx - 44f, cy + 26f, p)
            drawText("Cl", cx - 44f, cy + 52f, make2017Paint(CoralRed, 22f, true))
            drawText("¹          ²        ³       ⁴⁻⁷        ⁸", cx, cy - 28f, make2017Paint(palette.emeraldText, 17f, true))
        }
    }
}

@Composable
private fun Chem2017GalvanicCellQ66(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val bTop = h * 0.44f
        val bBot = h * 0.86f
        val bw = w * 0.26f
        val lx = w * 0.14f
        val rx = w * 0.60f
        drawRect(palette.accentPrimary.copy(alpha = 0.14f), Offset(lx, bTop + 14f), Size(bw, bBot - bTop - 14f))
        drawRect(palette.textPrimary, Offset(lx, bTop), Size(bw, bBot - bTop), style = Stroke(2.8f))
        drawRect(palette.emeraldText.copy(alpha = 0.14f), Offset(rx, bTop + 14f), Size(bw, bBot - bTop - 14f))
        drawRect(palette.textPrimary, Offset(rx, bTop), Size(bw, bBot - bTop), style = Stroke(2.8f))
        // Electrodes & salt bridge
        val aX = lx + bw * 0.35f
        val cX = rx + bw * 0.65f
        drawRect(palette.textSecondary, Offset(aX - 7f, h * 0.30f), Size(14f, h * 0.46f))
        drawRect(GoldAccent, Offset(cX - 7f, h * 0.30f), Size(14f, h * 0.46f))
        drawArc(palette.softBorder, 180f, 180f, false, Offset(lx + bw * 0.68f, bTop - 28f), Size(rx - lx - bw * 0.36f, 70f), style = Stroke(12f))
        // Voltmeter wire
        drawLine(palette.textPrimary, Offset(aX, h * 0.30f), Offset(aX, h * 0.14f), 2.5f)
        drawLine(palette.textPrimary, Offset(cX, h * 0.30f), Offset(cX, h * 0.14f), 2.5f)
        drawLine(palette.textPrimary, Offset(aX, h * 0.14f), Offset(cX, h * 0.14f), 2.5f)
        draw2017Arrow(CoralRed, Offset(aX + 18f, h * 0.14f), Offset(w * 0.41f, h * 0.14f), 3f, 9f)
        drawCircle(palette.card, 22f, Offset(w * 0.50f, h * 0.14f))
        drawCircle(CoralRed, 22f, Offset(w * 0.50f, h * 0.14f), style = Stroke(2.8f))
        drawContext.canvas.nativeCanvas.apply {
            drawText("0.51V", w * 0.50f, h * 0.14f + 7f, make2017Paint(CoralRed, 16f, true))
            drawText("e⁻ →", w * 0.35f, h * 0.11f, make2017Paint(CoralRed, 17f, true))
            drawText("Zn (Anode)", lx + bw * 0.5f, bBot + 20f, make2017Paint(palette.textPrimary, 17f, true))
            drawText("B (Cathode)", rx + bw * 0.5f, bBot + 20f, make2017Paint(palette.emeraldText, 17f, true))
        }
    }
}

@Composable
private fun Chem2017PolymersQ76(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cells = listOf(
            Triple("A.", Offset(w * 0.26f, h * 0.28f), "[−CH₂−CH₂−]ₙ"),
            Triple("C.", Offset(w * 0.74f, h * 0.28f), "[−CH₂−CH(CH₃)−]ₙ"),
            Triple("B.", Offset(w * 0.26f, h * 0.72f), "[−CH₂−CH(Cl)−]ₙ"),
            Triple("D.", Offset(w * 0.74f, h * 0.72f), "[−CH₂−C(CH₃)(COOCH₃)−]ₙ"),
        )
        cells.forEach { (lbl, pos, txt) ->
            drawRect(palette.glassMint.copy(alpha = 0.3f), Offset(pos.x - w * 0.22f, pos.y - h * 0.18f), Size(w * 0.44f, h * 0.36f))
            drawRect(palette.softBorder, Offset(pos.x - w * 0.22f, pos.y - h * 0.18f), Size(w * 0.44f, h * 0.36f), style = Stroke(1.8f))
            drawContext.canvas.nativeCanvas.drawText("$lbl $txt", pos.x, pos.y + 7f, make2017Paint(palette.textPrimary, 17f, true))
        }
    }
}

@Composable
private fun Math2017SocTrianglesQ04(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val a = Offset(w * 0.14f, h * 0.76f)
        val b = Offset(w * 0.28f, h * 0.24f)
        val c = Offset(w * 0.42f, h * 0.76f)
        val d = Offset(w * 0.58f, h * 0.76f)
        val e = Offset(w * 0.86f, h * 0.64f)
        val f = Offset(w * 0.66f, h * 0.24f)
        drawLine(palette.textPrimary, a, b, 3f); drawLine(palette.textPrimary, b, c, 3f); drawLine(palette.textPrimary, a, c, 3f)
        drawLine(palette.textPrimary, d, e, 3f); drawLine(palette.textPrimary, e, f, 3f); drawLine(palette.textPrimary, d, f, 3f)
        // Side AC = DE tick
        drawLine(CoralRed, Offset((a.x + c.x) / 2f, a.y - 7f), Offset((a.x + c.x) / 2f, a.y + 7f), 3f)
        drawLine(CoralRed, Offset((d.x + e.x) / 2f - 4f, (d.y + e.y) / 2f - 7f), Offset((d.x + e.x) / 2f + 4f, (d.y + e.y) / 2f + 7f), 3f)
        val p = make2017Paint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("A", a.x - 14f, a.y + 10f, p); drawText("B", b.x, b.y - 10f, p); drawText("C", c.x + 14f, c.y + 10f, p)
            drawText("D", d.x - 14f, d.y + 12f, p); drawText("E", e.x + 14f, e.y + 8f, p); drawText("F", f.x, f.y - 10f, p)
            drawText("∠A≅∠E", a.x + 14f, a.y + 24f, make2017Paint(palette.emeraldText, 17f, true))
            drawText("∠C≅∠D", d.x + 28f, d.y + 24f, make2017Paint(GoldAccent, 17f, true))
        }
    }
}

@Composable
private fun Math2017SocParallelogramQ07(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val p = Offset(w * 0.22f, h * 0.76f)
        val b = Offset(w * 0.42f, h * 0.76f)
        val c = Offset(w * 0.80f, h * 0.76f)
        val a = Offset(w * 0.22f, h * 0.26f)
        val d = Offset(w * 0.60f, h * 0.26f)
        val para = Path().apply { moveTo(a.x, a.y); lineTo(d.x, d.y); lineTo(c.x, c.y); lineTo(b.x, b.y); close() }
        drawPath(para, palette.accentPrimary.copy(alpha = 0.20f))
        drawPath(para, palette.textPrimary, style = Stroke(3f))
        drawLine(palette.textSecondary, a, p, 3f)
        drawLine(palette.textSecondary, p, b, 3f)
        drawRect(palette.emeraldText, Offset(p.x, p.y - 16f), Size(16f, 16f), style = Stroke(2.4f))
        val lbl = make2017Paint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("A", a.x - 14f, a.y, lbl); drawText("D", d.x + 14f, d.y, lbl)
            drawText("P", p.x - 12f, p.y + 20f, lbl); drawText("B", b.x, b.y + 22f, lbl); drawText("C", c.x + 14f, c.y + 18f, lbl)
            drawText("4 cm", (a.x + b.x) / 2f + 26f, (a.y + b.y) / 2f - 6f, make2017Paint(CoralRed, 19f, true))
            drawText("7 cm", (b.x + c.x) / 2f, b.y + 24f, make2017Paint(palette.emeraldText, 19f, true))
        }
    }
}

@Composable
private fun Math2017SocParabolasQ25(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val specs = listOf(
            Triple("A", Offset(w * 0.26f, h * 0.28f), 1f to 1f),
            Triple("C", Offset(w * 0.74f, h * 0.28f), -1f to 1f),
            Triple("B", Offset(w * 0.26f, h * 0.74f), -1f to -1f),
            Triple("D", Offset(w * 0.74f, h * 0.74f), 1f to -1f),
        )
        specs.forEach { (lbl, c, v) ->
            val ox = c.x
            val oy = c.y + 6f
            val s = 14f
            drawLine(palette.textSecondary, Offset(ox - 36f, oy), Offset(ox + 44f, oy), 1.8f)
            drawLine(palette.textSecondary, Offset(ox, oy + 28f), Offset(ox, oy - 36f), 1.8f)
            val curve = Path()
            for (i in 0..32) {
                val dx = -1.6 + i * 3.2 / 32.0
                val xv = v.first + dx.toFloat()
                val yv = v.second + (dx * dx).toFloat()
                val px = ox + xv * s
                val py = oy - yv * s
                if (i == 0) curve.moveTo(px, py) else curve.lineTo(px, py)
            }
            drawPath(curve, if (lbl == "D") palette.emeraldText else palette.accentPrimary, style = Stroke(3f))
            drawContext.canvas.nativeCanvas.drawText("$lbl.", ox - 56f, oy, make2017Paint(palette.textPrimary, 20f, true))
        }
    }
}

@Composable
private fun Math2017SocTrigGridQ33(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cells = listOf(
            Triple("A", Offset(w * 0.26f, h * 0.27f), 0),
            Triple("C", Offset(w * 0.74f, h * 0.27f), 1),
            Triple("B", Offset(w * 0.26f, h * 0.74f), 2),
            Triple("D", Offset(w * 0.74f, h * 0.74f), 3),
        )
        cells.forEach { (lbl, c, mode) ->
            val ox = c.x + 8f
            val oy = c.y
            val sx = 44f / PI.toFloat()
            val sy = 24f
            drawLine(palette.textSecondary, Offset(ox - 48f, oy), Offset(ox + 48f, oy), 1.8f)
            drawLine(palette.textSecondary, Offset(ox, oy - 32f), Offset(ox, oy + 32f), 1.8f)
            val path = Path()
            for (i in 0..40) {
                val xv = -PI + i * (2.0 * PI) / 40.0
                val yv = when (mode) {
                    0 -> -sin(xv)
                    1 -> cos(xv)
                    2 -> sin(xv)
                    else -> -cos(xv)
                }
                val px = ox + xv.toFloat() * sx
                val py = oy - yv.toFloat() * sy
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(path, if (mode == 1) palette.emeraldText else palette.accentPrimary, style = Stroke(3f))
            drawContext.canvas.nativeCanvas.drawText("$lbl.", ox - 68f, oy + 6f, make2017Paint(palette.textPrimary, 20f, true))
        }
    }
}

@Composable
private fun Math2017SocCircleQ47(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cx = size.width * 0.64f
        val cy = size.height * 0.50f
        val r = minOf(size.width, size.height) * 0.36f
        drawCircle(palette.accentPrimary, r, Offset(cx, cy), style = Stroke(3.2f))
        val a = Offset(size.width * 0.14f, cy)
        val b = Offset(cx + r * cos(Math.toRadians(-125.0)).toFloat(), cy + r * sin(Math.toRadians(-125.0)).toFloat())
        val c = Offset(cx + r * cos(Math.toRadians(-35.0)).toFloat(), cy + r * sin(Math.toRadians(-35.0)).toFloat())
        val e = Offset(cx + r * cos(Math.toRadians(125.0)).toFloat(), cy + r * sin(Math.toRadians(125.0)).toFloat())
        val d = Offset(cx + r * cos(Math.toRadians(35.0)).toFloat(), cy + r * sin(Math.toRadians(35.0)).toFloat())
        val xPt = Offset(cx - r, cy)
        drawLine(palette.textPrimary, a, c, 2.8f)
        drawLine(palette.textPrimary, a, d, 2.8f)
        drawLine(palette.emeraldText, b, d, 2.8f)
        drawCircle(CoralRed, 4.5f, xPt)
        val p = make2017Paint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("A", a.x - 16f, a.y + 8f, p); drawText("B", b.x - 8f, b.y - 12f, p)
            drawText("C", c.x + 14f, c.y - 8f, p); drawText("E", e.x - 8f, e.y + 22f, p)
            drawText("D", d.x + 14f, d.y + 18f, p); drawText("X", xPt.x + 14f, xPt.y + 6f, make2017Paint(CoralRed, 19f, true))
            drawText("50°", a.x + 42f, a.y + 6f, make2017Paint(GoldAccent, 19f, true))
            drawText("80°", b.x + 28f, b.y + 22f, make2017Paint(palette.emeraldText, 19f, true))
        }
    }
}

@Composable
private fun Math2017SocExpLogGridQ56(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cells = listOf(
            Triple("A", Offset(w * 0.26f, h * 0.27f), 0),
            Triple("C", Offset(w * 0.74f, h * 0.27f), 1),
            Triple("B", Offset(w * 0.26f, h * 0.74f), 2),
            Triple("D", Offset(w * 0.74f, h * 0.74f), 3),
        )
        cells.forEach { (lbl, c, mode) ->
            val ox = c.x
            val oy = c.y + 10f
            drawLine(palette.textSecondary, Offset(ox - 42f, oy), Offset(ox + 48f, oy), 1.8f)
            drawLine(palette.textSecondary, Offset(ox, oy + 26f), Offset(ox, oy - 36f), 1.8f)
            val path = Path()
            for (i in 0..30) {
                val t = i / 30.0
                val (xv, yv) = when (mode) {
                    0 -> (0.25 + t * 3.0) to kotlin.math.ln(0.25 + t * 3.0)
                    1 -> (0.25 + t * 3.0) to -kotlin.math.ln(0.25 + t * 3.0)
                    2 -> (-1.6 + t * 3.2) to (0.45).pow(-1.6 + t * 3.2)
                    else -> (-1.6 + t * 3.2) to (2.1).pow(-1.6 + t * 3.2)
                }
                val px = ox + xv.toFloat() * 14f
                val py = oy - yv.toFloat() * 11f
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(path, if (mode == 0) palette.emeraldText else palette.accentPrimary, style = Stroke(3f))
            drawContext.canvas.nativeCanvas.drawText("$lbl.", ox - 58f, oy, make2017Paint(palette.textPrimary, 20f, true))
        }
    }
}

@Composable
private fun Geo2017SocTopoMapQ98(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ml = w * 0.18f
        val mt = h * 0.10f
        val mw = w * 0.68f
        val mh = h * 0.72f
        drawRect(palette.glassMint.copy(alpha = 0.16f), Offset(ml, mt), Size(mw, mh))
        drawRect(palette.textSecondary, Offset(ml, mt), Size(mw, mh), style = Stroke(2.2f))
        // Two hill peaks & saddle H in center + thick index contour G (2400 m)
        val hill1 = Offset(ml + mw * 0.36f, mt + mh * 0.48f)
        val hill2 = Offset(ml + mw * 0.64f, mt + mh * 0.56f)
        drawOval(palette.textPrimary, Offset(hill1.x - 28f, hill1.y - 20f), Size(56f, 40f), style = Stroke(2.2f))
        drawOval(palette.textPrimary, Offset(hill2.x - 24f, hill2.y - 18f), Size(48f, 36f), style = Stroke(2.2f))
        // Saddle H between hill1 and hill2
        val hPt = Offset((hill1.x + hill2.x) / 2f, (hill1.y + hill2.y) / 2f)
        // Index contour G (thick loop enclosing both peaks at 2400 m)
        drawOval(palette.textPrimary, Offset(ml + mw * 0.14f, mt + mh * 0.22f), Size(mw * 0.72f, mh * 0.60f), style = Stroke(4.2f))
        drawOval(palette.textSecondary, Offset(ml + mw * 0.08f, mt + mh * 0.12f), Size(mw * 0.84f, mh * 0.78f), style = Stroke(1.8f))
        drawCircle(CoralRed, 5f, hPt)
        val gPt = Offset(ml + mw * 0.50f, mt + mh * 0.22f)
        drawCircle(CoralRed, 5f, gPt)
        val axP = make2017Paint(palette.textSecondary, 15f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("19°00'N", ml - 36f, mt + mh * 0.28f, axP)
            drawText("18°56'N", ml - 36f, mt + mh * 0.74f, axP)
            drawText("37°20'E", ml + mw * 0.25f, mt + mh + 20f, axP)
            drawText("37°24'E", ml + mw * 0.75f, mt + mh + 20f, axP)
            drawText("G (2400 m)", gPt.x + 28f, gPt.y - 10f, make2017Paint(CoralRed, 18f, true))
            drawText("H (Col)", hPt.x, hPt.y - 14f, make2017Paint(palette.emeraldText, 18f, true))
        }
        draw2017Arrow(palette.textPrimary, Offset(ml + mw + 22f, mt + 36f), Offset(ml + mw + 22f, mt + 6f), 2.5f, 8f)
        drawContext.canvas.nativeCanvas.drawText("N", ml + mw + 22f, mt + 54f, make2017Paint(palette.textPrimary, 17f, true))
    }
}

@Composable
private fun Sat2017SocRectQ48(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val rw = size.width * 0.62f
        val rh = size.height * 0.66f
        val left = (size.width - rw) / 2f
        val top = (size.height - rh) / 2f
        val right = left + rw
        val bottom = top + rh
        drawRect(palette.glassMint.copy(alpha = 0.20f), Offset(left, top), Size(rw, rh))
        drawRect(palette.textPrimary, Offset(left, top), Size(rw, rh), style = Stroke(3.5f))
        drawLine(palette.accentDeep, Offset(left, top), Offset(right, bottom), 3f)
        drawLine(palette.accentDeep, Offset(right, top), Offset(left, bottom), 3f)
        // Line segment passing through center intersecting top and bottom sides (total 12 triangles)
        drawLine(palette.emeraldText, Offset(left + rw * 0.34f, top), Offset(left + rw * 0.66f, bottom), 3f)
    }
}

@Composable
private fun Sat2017SocSalaryHistQ57(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.14f
        val endX = w * 0.92f
        val baseY = h * 0.78f
        val topY = h * 0.16f
        val bins = listOf("4–8" to 30, "8–12" to 20, "12–16" to 20, "16–20" to 15, "20–24" to 10, "24–28" to 5)
        val step = (endX - ox) / bins.size
        val unitH = (baseY - topY) / 34f
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(endX + 12f, baseY), 2.5f)
        draw2017Arrow(palette.textSecondary, Offset(ox, baseY), Offset(ox, topY - 10f), 2.5f)
        bins.forEachIndexed { idx, (lbl, count) ->
            val bx = ox + idx * step
            val bh = count * unitH
            drawRect(palette.accentPrimary.copy(alpha = 0.32f), Offset(bx, baseY - bh), Size(step, bh))
            drawRect(palette.accentDeep, Offset(bx, baseY - bh), Size(step, bh), style = Stroke(2.2f))
            drawContext.canvas.nativeCanvas.drawText("$count", bx + step / 2f, baseY - bh - 6f, make2017Paint(CoralRed, 17f, true))
            drawContext.canvas.nativeCanvas.drawText(lbl, bx + step / 2f, baseY + 20f, make2017Paint(palette.textPrimary, 16f, true))
        }
        drawContext.canvas.nativeCanvas.drawText("Emp.", ox - 20f, topY - 2f, make2017Paint(palette.textSecondary, 16f, true))
        drawContext.canvas.nativeCanvas.drawText("Monthly Salary (Thousands of Birr)", w * 0.54f, h * 0.96f, make2017Paint(palette.emeraldText, 17f, true))
    }
}
