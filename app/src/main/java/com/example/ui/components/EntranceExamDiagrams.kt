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

internal fun entranceDiagramCaption(diagramId: String): String? = when (diagramId) {
    // 2014 Natural Science (13)
    "e2014_bio_q65_ear" -> "Figure: Human Ear Anatomy (Outer, Middle & Inner Ear — Identify Label F)"
    "e2014_bio_q70_chloroplast" -> "Figure: Chloroplast Ultrastructure (1 = Stroma, 2 = Granum/Thylakoid, 3–4 = Envelope)"
    "e2014_nat_math_q23_region" -> "Figure: Shaded Relation Region R Bounded by Two Lines Intersecting at (2, 0)"
    "e2014_nat_phys_q01_mirror" -> "Figure: Object Triangle Near Plane Mirror & Candidate Virtual Images (A–D)"
    "e2014_nat_phys_q08_block" -> "Figure: Block (mass m) Pulled at Angle θ on Rough Horizontal Surface (μ)"
    "e2014_nat_phys_q09_wall" -> "Figure: Elastic Reflection of Mass m Striking Hard Wall at Angle θ to Wall"
    "e2014_nat_phys_q15_circuit" -> "Figure: DC Circuit (14 V Source, Series R₃ = 2 Ω, Parallel R₁ = 1 Ω || R₂ = 4 Ω)"
    "e2014_nat_phys_q27_ohms" -> "Figure: Candidate Ohm's Law Measurement Circuits (A–D)"
    "e2014_nat_phys_q28_magfield" -> "Figure: Charged Particles q₁ and q₂ Moving in Uniform Magnetic Field B (× into page)"
    "e2014_nat_chem_q09_heating" -> "Figure: Heating Curve Showing Temperature vs. Heat Added (Segments 1–5)"
    "e2014_nat_chem_q18_lewis" -> "Figure: Candidate Lewis Structures for Diazomethane CH₂N₂ (A–D)"
    "e2014_nat_chem_q35_coord" -> "Figure: Chemical Bond Formation Schemes (A–D)"
    "e2014_nat_chem_q75_carbs" -> "Figure: Carbohydrate Structural Formulas (A–D)"
    // 2015 Natural Science (22)
    "e2015_nat_math_q03_hist" -> "Figure: Temperature Distribution Histogram for First 15 Days of March 2023"
    "e2015_nat_math_q15_solid" -> "Figure: Composite Solid (Hemisphere + Cylinder d=6 cm, h=12 cm − Inner Cone h=8 cm)"
    "e2015_nat_phys_q05_cm" -> "Figure: Two Point Masses M₁ (4, 5) and M₂ (6, 3) on x-y Plane (M₁ = 0.5 M₂)"
    "e2015_nat_phys_q07_caps" -> "Figure: Capacitor Network Between Terminals a and b (μF)"
    "e2015_nat_phys_q15_beam" -> "Figure: Uniform Beam Under Coplanar Couple (30 N Forces, d = 0.80 m)"
    "e2015_nat_phys_q16_pipe" -> "Figure: Converging Water Pipe (A₂ = 25 cm² → A₁ = 5 cm², Q = 500 cm³/s)"
    "e2015_nat_phys_q18_shm" -> "Figure: Uniform Circular Motion Projected onto Horizontal Diameter QR"
    "e2015_nat_phys_q25_vt" -> "Figure: Motorcycle Velocity–Time Graph (Regions I, II, III over 0–14 s)"
    "e2015_nat_phys_q36_circuit" -> "Figure: DC Circuit (14 V, 1 Ω, Parallel 3 Ω || 6 Ω, Series 4 Ω)"
    "e2015_nat_phys_q49_spring" -> "Figure: Horizontal Spring–Mass Oscillator (Equilibrium O, Point Q, Extreme P)"
    "e2015_nat_chem_q13_bohr" -> "Figure: Candidate Electron Shell Diagrams for ³⁵₁₇Cl (A–D)"
    "e2015_nat_chem_q17_iupac" -> "Figure: Branched Alkane Structure for IUPAC Naming"
    "e2015_nat_chem_q32_fat" -> "Figure: Triglyceride Ester General Formula (R₁, R₂, R₃)"
    "e2015_nat_chem_q49_rate" -> "Figure: Candidate Reactant Concentration vs. Time Graphs (A–D)"
    "e2015_nat_chem_q58_hybrid" -> "Figure: Valence Orbital Hybridization Schemes for Oxygen in H₂O (A–D)"
    "e2015_bio_q09_dna" -> "Figure: Semi-Conservative DNA Replication (Parent Helix C → Daughters A & B)"
    "e2015_bio_q12_pyramid" -> "Figure: Ecological Pyramid of Energy & Trophic Heat Losses"
    "e2015_bio_q40_cellulose" -> "Figure: Parallel β-1,4-Linked Glucose Chains with Cross-Chain Hydrogen Bonds"
    "e2015_bio_q48_belljar" -> "Figure: Bell-Jar Thorax Breathing Model (Y-Tube, Balloons, Rubber Sheet)"
    "e2015_bio_q51_circ" -> "Figure: Human Double Circulation Pathway (Vessels 1, 2, 3, and 4)"
    "e2015_bio_q72_catalase" -> "Figure: Catalase Reaction Rate vs. Substrate Concentration (%)"
    "e2015_bio_q79_watercycle" -> "Figure: Hydrological Cycle Processes (A, B, C, D)"
    else -> null
}

@Composable
internal fun RenderEntranceNatDiagram(diagramId: String, palette: SmartStudentPalette) {
    when (diagramId) {
        // 2014 Nat
        "e2014_bio_q65_ear" -> EarDiagram2014(palette)
        "e2014_bio_q70_chloroplast" -> ChloroplastDiagram2014(palette)
        "e2014_nat_math_q23_region" -> RegionRelation2014(palette)
        "e2014_nat_phys_q01_mirror" -> PlaneMirror2014(palette)
        "e2014_nat_phys_q08_block" -> PulledBlock2014(palette)
        "e2014_nat_phys_q09_wall" -> WallRebound2014(palette)
        "e2014_nat_phys_q15_circuit" -> Circuit2014Q15(palette)
        "e2014_nat_phys_q27_ohms" -> OhmsCircuits2014(palette)
        "e2014_nat_phys_q28_magfield" -> MagFieldCharges2014(palette)
        "e2014_nat_chem_q09_heating" -> HeatingCurve2014(palette)
        "e2014_nat_chem_q18_lewis" -> LewisDiazomethane2014(palette)
        "e2014_nat_chem_q35_coord" -> CoordinateBond2014(palette)
        "e2014_nat_chem_q75_carbs" -> CarbsStructures2014(palette)
        // 2015 Nat
        "e2015_nat_math_q03_hist" -> TempHistogram2015(palette)
        "e2015_nat_math_q15_solid" -> CompositeSolid2015(palette)
        "e2015_nat_phys_q05_cm" -> CenterOfMass2015(palette)
        "e2015_nat_phys_q07_caps" -> CapacitorNetwork2015(palette)
        "e2015_nat_phys_q15_beam" -> CoupleBeam2015(palette)
        "e2015_nat_phys_q16_pipe" -> PipeContinuity2015(palette)
        "e2015_nat_phys_q18_shm" -> CircularShm2015(palette)
        "e2015_nat_phys_q25_vt" -> VtGraph2015(palette)
        "e2015_nat_phys_q36_circuit" -> Circuit2015Q36(palette)
        "e2015_nat_phys_q49_spring" -> SpringOscillator2015(palette)
        "e2015_nat_chem_q13_bohr" -> BohrChlorine2015(palette)
        "e2015_nat_chem_q17_iupac" -> IupacAlkane2015(palette)
        "e2015_nat_chem_q32_fat" -> Triglyceride2015(palette)
        "e2015_nat_chem_q49_rate" -> RateGraphs2015(palette)
        "e2015_nat_chem_q58_hybrid" -> HybridizationSchemes2015(palette)
        "e2015_bio_q09_dna" -> DnaReplication2015(palette)
        "e2015_bio_q12_pyramid" -> EnergyPyramid2015(palette)
        "e2015_bio_q40_cellulose" -> CelluloseStructure2015(palette)
        "e2015_bio_q48_belljar" -> BellJarLungs2015(palette)
        "e2015_bio_q51_circ" -> DoubleCirculation2015(palette)
        "e2015_bio_q72_catalase" -> CatalaseGraph2015(palette)
        "e2015_bio_q79_watercycle" -> WaterCycle2015(palette)
    }
}

private fun makePaint(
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

private fun DrawScope.drawVectorArrow(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float = 3.5f,
    headSize: Float = 12f,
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

private fun DrawScope.drawZigZagResistor(
    color: Color,
    p1: Offset,
    p2: Offset,
    coils: Int = 5,
    amp: Float = 10f,
) {
    val dx = p2.x - p1.x
    val dy = p2.y - p1.y
    val len = kotlin.math.hypot(dx, dy).coerceAtLeast(1f)
    val ux = dx / len
    val uy = dy / len
    val nx = -uy
    val ny = ux
    val path = Path().apply {
        moveTo(p1.x, p1.y)
        val lead = len * 0.18f
        lineTo(p1.x + ux * lead, p1.y + uy * lead)
        val body = len - 2 * lead
        val step = body / (coils * 2f)
        for (i in 0 until coils * 2) {
            val s = lead + step * (i + 0.5f)
            val sign = if (i % 2 == 0) 1f else -1f
            lineTo(p1.x + ux * s + nx * amp * sign, p1.y + uy * s + ny * amp * sign)
        }
        lineTo(p2.x - ux * lead, p2.y - uy * lead)
        lineTo(p2.x, p2.y)
    }
    drawPath(path, color = color, style = Stroke(width = 3.2f, cap = StrokeCap.Round))
}

private fun DrawScope.drawQuadPanels(palette: SmartStudentPalette): List<Pair<Offset, Size>> {
    val w = size.width
    val h = size.height
    val gap = 8f
    val pw = (w - gap) / 2f
    val ph = (h - gap) / 2f
    val boxes = listOf(
        Offset(0f, 0f) to Size(pw, ph),
        Offset(pw + gap, 0f) to Size(pw, ph),
        Offset(0f, ph + gap) to Size(pw, ph),
        Offset(pw + gap, ph + gap) to Size(pw, ph),
    )
    val labels = listOf("A", "B", "C", "D")
    boxes.forEachIndexed { idx, (tl, sz) ->
        drawRect(palette.glassMint.copy(alpha = 0.25f), topLeft = tl, size = sz)
        drawRect(palette.softBorder, topLeft = tl, size = sz, style = Stroke(1.8f))
        drawContext.canvas.nativeCanvas.drawText(
            labels[idx],
            tl.x + 16f,
            tl.y + 22f,
            makePaint(palette.emeraldText, 20f, true),
        )
    }
    return boxes
}

// ---------------------------------------------------------------------------
// 2014 NATURAL SCIENCE DIAGRAMS (13)
// ---------------------------------------------------------------------------

@Composable
private fun EarDiagram2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // Pinna curve
        val pinna = Path().apply {
            moveTo(w * 0.14f, h * 0.24f)
            cubicTo(w * 0.04f, h * 0.20f, w * 0.04f, h * 0.78f, w * 0.15f, h * 0.75f)
        }
        drawPath(pinna, palette.accentDeep, style = Stroke(5f, cap = StrokeCap.Round))
        // Auditory canal walls
        drawLine(palette.textSecondary, Offset(w * 0.14f, h * 0.42f), Offset(w * 0.42f, h * 0.45f), 4f)
        drawLine(palette.textSecondary, Offset(w * 0.14f, h * 0.60f), Offset(w * 0.42f, h * 0.58f), 4f)
        // Eardrum oval
        drawOval(CoralRed.copy(alpha = 0.3f), Offset(w * 0.40f, h * 0.41f), Size(w * 0.04f, h * 0.20f))
        drawOval(CoralRed, Offset(w * 0.40f, h * 0.41f), Size(w * 0.04f, h * 0.20f), style = Stroke(3f))
        // Ossicles A, B, C
        drawLine(palette.textPrimary, Offset(w * 0.43f, h * 0.48f), Offset(w * 0.50f, h * 0.40f), 4f)
        drawLine(palette.textPrimary, Offset(w * 0.50f, h * 0.40f), Offset(w * 0.56f, h * 0.46f), 4f)
        drawLine(palette.textPrimary, Offset(w * 0.56f, h * 0.46f), Offset(w * 0.62f, h * 0.47f), 4f)
        // Eustachian tube
        drawLine(palette.textMuted, Offset(w * 0.48f, h * 0.60f), Offset(w * 0.56f, h * 0.88f), 3f)
        // Semicircular canals (D)
        drawArc(GoldAccent, 180f, 220f, false, Offset(w * 0.61f, h * 0.16f), Size(w * 0.12f, h * 0.24f), style = Stroke(4f))
        drawArc(GoldAccent, 200f, 200f, false, Offset(w * 0.65f, h * 0.22f), Size(w * 0.10f, h * 0.18f), style = Stroke(3.5f))
        // Vestibule (E)
        drawCircle(palette.accentPrimary.copy(alpha = 0.25f), 16f, Offset(w * 0.66f, h * 0.48f))
        drawCircle(palette.accentDeep, 16f, Offset(w * 0.66f, h * 0.48f), style = Stroke(3f))
        // Cochlea spiral (F)
        val cx = w * 0.77f
        val cy = h * 0.55f
        val spiral = Path()
        for (i in 0..85) {
            val ang = i * 0.22f
            val r = 42f - i * 0.44f
            val px = cx + r * cos(ang)
            val py = cy + r * sin(ang)
            if (i == 0) spiral.moveTo(px, py) else spiral.lineTo(px, py)
        }
        drawPath(spiral, palette.accentPrimary, style = Stroke(4.2f, cap = StrokeCap.Round))
        // Auditory nerve out to right
        drawLine(palette.emeraldText, Offset(w * 0.84f, h * 0.50f), Offset(w * 0.95f, h * 0.46f), 4f)
        drawLine(palette.emeraldText, Offset(w * 0.84f, h * 0.56f), Offset(w * 0.95f, h * 0.54f), 4f)

        val p = makePaint(palette.textPrimary, 19f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("Pinna", w * 0.10f, h * 0.17f, makePaint(palette.textSecondary, 17f, true))
            drawText("A", w * 0.46f, h * 0.34f, p)
            drawText("B", w * 0.52f, h * 0.34f, p)
            drawText("C", w * 0.58f, h * 0.37f, p)
            drawText("D", w * 0.67f, h * 0.14f, p)
            drawText("E", w * 0.63f, h * 0.66f, p)
            drawText("F (?)", cx, cy + 56f, makePaint(CoralRed, 22f, true))
            drawVectorArrow(CoralRed, Offset(cx, cy + 40f), Offset(cx, cy + 16f), 3f, 9f)
            drawText("Nerve", w * 0.91f, h * 0.40f, makePaint(palette.emeraldText, 16f, true))
        }
    }
}

@Composable
private fun ChloroplastDiagram2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // Outer & inner envelope (4 & 3)
        drawOval(palette.glassMint.copy(alpha = 0.5f), Offset(w * 0.14f, h * 0.15f), Size(w * 0.72f, h * 0.70f))
        drawOval(palette.emeraldText, Offset(w * 0.14f, h * 0.15f), Size(w * 0.72f, h * 0.70f), style = Stroke(3.5f))
        drawOval(palette.accentPrimary, Offset(w * 0.17f, h * 0.20f), Size(w * 0.66f, h * 0.60f), style = Stroke(2.5f))

        // Three granum stacks (2)
        val stacks = listOf(w * 0.34f, w * 0.52f, w * 0.68f)
        stacks.forEachIndexed { idx, sx ->
            val count = if (idx == 1) 5 else 4
            for (d in 0 until count) {
                val dy = h * 0.34f + d * 15f
                drawRoundRect(
                    palette.accentDeep.copy(alpha = 0.75f),
                    topLeft = Offset(sx - 22f, dy),
                    size = Size(44f, 10f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(5f, 5f),
                )
            }
        }
        // Stroma lamellae bridge
        drawLine(palette.accentDeep, Offset(w * 0.36f, h * 0.48f), Offset(w * 0.70f, h * 0.48f), 3f)

        val lblPaint = makePaint(palette.textPrimary, 21f, true)
        drawContext.canvas.nativeCanvas.apply {
            // 1 -> Stroma
            drawLine(palette.textSecondary, Offset(w * 0.27f, h * 0.62f), Offset(w * 0.21f, h * 0.78f), 2.5f)
            drawText("1 (Stroma?)", w * 0.18f, h * 0.89f, lblPaint)
            // 2 -> Granum
            drawLine(CoralRed, Offset(w * 0.52f, h * 0.34f), Offset(w * 0.52f, h * 0.12f), 2.5f)
            drawText("2 (Stack?)", w * 0.52f, h * 0.10f, makePaint(CoralRed, 21f, true))
            // 3 -> Inner membrane, 4 -> Outer membrane
            drawLine(palette.textSecondary, Offset(w * 0.80f, h * 0.34f), Offset(w * 0.90f, h * 0.26f), 2.5f)
            drawText("3", w * 0.93f, h * 0.28f, lblPaint)
            drawLine(palette.textSecondary, Offset(w * 0.86f, h * 0.52f), Offset(w * 0.94f, h * 0.52f), 2.5f)
            drawText("4", w * 0.96f, h * 0.56f, lblPaint)
        }
    }
}

@Composable
private fun RegionRelation2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun px(x: Float) = w * (0.52f + x * 0.08f)
        fun py(y: Float) = h * (0.50f - y * 0.11f)

        // Axes
        drawVectorArrow(palette.textSecondary, Offset(w * 0.08f, py(0f)), Offset(w * 0.92f, py(0f)), 2.5f, 9f)
        drawVectorArrow(palette.textSecondary, Offset(px(0f), h * 0.92f), Offset(px(0f), h * 0.08f), 2.5f, 9f)

        // Shaded wedge for x <= 2 opening left
        val wedge = Path().apply {
            moveTo(px(2f), py(0f))
            lineTo(px(-5f), py(3.5f))
            lineTo(px(-5f), py(-3.5f))
            close()
        }
        drawPath(wedge, palette.accentPrimary.copy(alpha = 0.24f))
        drawLine(palette.accentDeep, Offset(px(2f), py(0f)), Offset(px(-5f), py(3.5f)), 3.5f)
        drawLine(palette.accentDeep, Offset(px(2f), py(0f)), Offset(px(-5f), py(-3.5f)), 3.5f)
        drawCircle(CoralRed, 6f, Offset(px(2f), py(0f)))

        drawContext.canvas.nativeCanvas.apply {
            drawText("(2, 0)", px(2.55f), py(-0.55f), makePaint(CoralRed, 20f, true))
            drawText("R", px(-2.4f), py(0.25f), makePaint(palette.emeraldText, 26f, true))
            drawText("y", px(0.32f), h * 0.13f, makePaint(palette.textPrimary, 19f, true))
            drawText("x", w * 0.94f, py(-0.22f), makePaint(palette.textPrimary, 19f, true))
        }
    }
}

@Composable
private fun PlaneMirror2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
        panels.forEachIndexed { idx, (tl, sz) ->
            val mx = tl.x + sz.width * 0.52f
            val base = tl.y + sz.height * 0.78f
            val top = tl.y + sz.height * 0.24f
            // Mirror vertical line
            drawLine(palette.textPrimary, Offset(mx, tl.y + 8f), Offset(mx, tl.y + sz.height - 8f), 3f)
            // Baseline
            drawLine(palette.textMuted, Offset(tl.x + 12f, base), Offset(tl.x + sz.width - 12f, base), 1.5f, pathEffect = dash)
            // Object on left: vertical stem left, hypotenuse down-right (I shape)
            val ox1 = mx - sz.width * 0.30f
            val ox2 = mx - sz.width * 0.14f
            val obj = Path().apply {
                moveTo(ox1, base)
                lineTo(ox1, top)
                lineTo(ox2, base)
                close()
            }
            drawPath(obj, palette.accentDeep, style = Stroke(3f))
            // Candidate image on right
            val ixNear = mx + sz.width * 0.14f
            val ixFar = mx + sz.width * 0.30f
            val img = Path().apply {
                when (idx) {
                    0 -> { // A: same orientation (NOT laterally inverted)
                        moveTo(ixNear, base); lineTo(ixNear, top); lineTo(ixFar, base); close()
                    }
                    1 -> { // B: upside down + elevated
                        moveTo(ixNear, top); lineTo(ixFar, top); lineTo(ixFar, base - 16f); close()
                    }
                    2 -> { // C: laterally inverted! Vertical face on far right, equal distance & upright
                        moveTo(ixFar, base); lineTo(ixFar, top); lineTo(ixNear, base); close()
                    }
                    else -> { // D: tiny elevated triangle
                        moveTo(ixNear, top + 18f); lineTo(ixFar, top + 18f); lineTo(ixFar, top + 4f); close()
                    }
                }
            }
            drawPath(img, CoralRed, style = Stroke(3f))
        }
    }
}

@Composable
private fun PulledBlock2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val yFloor = h * 0.74f
        drawLine(palette.textSecondary, Offset(w * 0.10f, yFloor), Offset(w * 0.90f, yFloor), 4f)
        // Hatch floor
        for (i in 0..12) {
            val x = w * 0.14f + i * (w * 0.06f)
            drawLine(palette.textMuted, Offset(x, yFloor), Offset(x - 10f, yFloor + 12f), 2f)
        }
        val bx = w * 0.34f
        val bw = w * 0.22f
        val bh = h * 0.26f
        drawRect(palette.accentPrimary.copy(alpha = 0.22f), Offset(bx, yFloor - bh), Size(bw, bh))
        drawRect(palette.accentDeep, Offset(bx, yFloor - bh), Size(bw, bh), style = Stroke(3.5f))

        val anchor = Offset(bx + bw, yFloor - bh * 0.55f)
        val fEnd = Offset(anchor.x + w * 0.22f, anchor.y - h * 0.26f)
        drawLine(palette.textMuted, anchor, Offset(fEnd.x, anchor.y), 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        drawVectorArrow(CoralRed, anchor, fEnd, 4.5f, 13f)
        drawArc(GoldAccent, -45f, 45f, false, Offset(anchor.x - 32f, anchor.y - 32f), Size(64f, 64f), style = Stroke(3f))

        drawContext.canvas.nativeCanvas.apply {
            drawText("m", bx + bw / 2f, yFloor - bh / 2f + 8f, makePaint(palette.textPrimary, 24f, true))
            drawText("F", fEnd.x + 14f, fEnd.y, makePaint(CoralRed, 24f, true))
            drawText("θ", anchor.x + 42f, anchor.y - 10f, makePaint(GoldAccent, 22f, true))
            drawText("μ (rough surface)", w * 0.50f, h * 0.92f, makePaint(palette.textSecondary, 18f, true))
        }
    }
}

@Composable
private fun WallRebound2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val wx = w * 0.72f
        val hit = Offset(wx, h * 0.50f)
        // Wall
        drawLine(palette.textPrimary, Offset(wx, h * 0.12f), Offset(wx, h * 0.88f), 6f)
        for (i in 0..8) {
            val y = h * 0.15f + i * (h * 0.085f)
            drawLine(palette.textMuted, Offset(wx, y), Offset(wx + 14f, y + 10f), 2f)
        }
        // Normal line
        drawLine(palette.textMuted, Offset(w * 0.22f, hit.y), hit, 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 6f)))
        // Incoming & reflected rays
        val inStart = Offset(w * 0.25f, h * 0.20f)
        val outEnd = Offset(w * 0.25f, h * 0.80f)
        drawVectorArrow(palette.accentDeep, inStart, hit, 4f, 13f)
        drawVectorArrow(CoralRed, hit, outEnd, 4f, 13f)
        drawCircle(palette.accentPrimary, 11f, Offset(w * 0.36f, h * 0.27f))
        drawCircle(CoralRed, 11f, Offset(w * 0.36f, h * 0.73f))

        drawContext.canvas.nativeCanvas.apply {
            drawText("v, m", w * 0.36f, h * 0.18f, makePaint(palette.accentDeep, 21f, true))
            drawText("v, m", w * 0.36f, h * 0.90f, makePaint(CoralRed, 21f, true))
            drawText("θ", wx - 22f, hit.y - 34f, makePaint(GoldAccent, 22f, true))
            drawText("θ", wx - 22f, hit.y + 46f, makePaint(GoldAccent, 22f, true))
            drawText("Wall", wx + 36f, hit.y, makePaint(palette.textSecondary, 19f, true))
        }
    }
}

@Composable
private fun Circuit2014Q15(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val lx = w * 0.16f
        val rx = w * 0.84f
        val ty = h * 0.24f
        val by = h * 0.78f
        val wire = palette.textPrimary

        // Battery on left
        drawLine(wire, Offset(lx, ty), Offset(lx, h * 0.45f), 3.5f)
        drawLine(wire, Offset(lx, h * 0.57f), Offset(lx, by), 3.5f)
        drawLine(CoralRed, Offset(lx - 18f, h * 0.45f), Offset(lx + 18f, h * 0.45f), 5f)
        drawLine(wire, Offset(lx - 10f, h * 0.57f), Offset(lx + 10f, h * 0.57f), 5f)

        // Bottom return wire
        drawLine(wire, Offset(lx, by), Offset(rx, by), 3.5f)
        // Top wire with R3 = 2 ohm
        drawZigZagResistor(palette.accentDeep, Offset(lx, ty), Offset(w * 0.45f, ty))
        drawLine(wire, Offset(w * 0.45f, ty), Offset(rx, ty), 3.5f)
        // Parallel R1 (x=0.58w) and R2 (x=0.84w)
        val p1x = w * 0.58f
        drawZigZagResistor(palette.accentPrimary, Offset(p1x, ty), Offset(p1x, by))
        drawZigZagResistor(palette.accentPrimary, Offset(rx, ty), Offset(rx, by))

        drawContext.canvas.nativeCanvas.apply {
            drawText("14 V", lx - 36f, h * 0.53f, makePaint(CoralRed, 20f, true))
            drawText("R₃ = 2 Ω", w * 0.30f, ty - 16f, makePaint(palette.textPrimary, 20f, true))
            drawText("R₁ = 1 Ω", p1x - 42f, h * 0.53f, makePaint(palette.emeraldText, 19f, true))
            drawText("R₂ = 4 Ω", rx + 42f, h * 0.53f, makePaint(palette.emeraldText, 19f, true))
        }
    }
}

@Composable
private fun OhmsCircuits2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        panels.forEachIndexed { idx, (tl, sz) ->
            val x1 = tl.x + sz.width * 0.16f
            val x2 = tl.x + sz.width * 0.84f
            val y1 = tl.y + sz.height * 0.30f
            val y2 = tl.y + sz.height * 0.78f
            val wire = palette.textPrimary
            drawRect(wire, Offset(x1, y1), Size(x2 - x1, y2 - y1), style = Stroke(2.2f))
            // R box on top
            val rx = (x1 + x2) / 2f
            drawRect(palette.card, Offset(rx - 14f, y1 - 8f), Size(28f, 16f))
            drawRect(palette.accentDeep, Offset(rx - 14f, y1 - 8f), Size(28f, 16f), style = Stroke(2.2f))
            drawContext.canvas.nativeCanvas.drawText("R", rx, y1 + 5f, makePaint(palette.textPrimary, 14f, true))

            when (idx) {
                0 -> { // A: A in series left, V in parallel across R only (CORRECT)
                    drawCircle(palette.accentPrimary, 9f, Offset(x1 + 14f, y1))
                    drawContext.canvas.nativeCanvas.drawText("A", x1 + 14f, y1 + 5f, makePaint(Color.White, 13f, true))
                    drawLine(palette.emeraldText, Offset(rx - 20f, y1), Offset(rx - 20f, y1 + 22f), 2f)
                    drawLine(palette.emeraldText, Offset(rx + 20f, y1), Offset(rx + 20f, y1 + 22f), 2f)
                    drawLine(palette.emeraldText, Offset(rx - 20f, y1 + 22f), Offset(rx + 20f, y1 + 22f), 2f)
                    drawCircle(palette.emeraldText, 9f, Offset(rx, y1 + 22f))
                    drawContext.canvas.nativeCanvas.drawText("V", rx, y1 + 27f, makePaint(Color.White, 13f, true))
                }
                1 -> { // B: V spans across both A and R
                    drawCircle(palette.accentPrimary, 9f, Offset(x1 + 20f, y1))
                    drawContext.canvas.nativeCanvas.drawText("A", x1 + 20f, y1 + 5f, makePaint(Color.White, 13f, true))
                    drawLine(CoralRed, Offset(x1 + 6f, y1), Offset(x1 + 6f, y1 + 24f), 2f)
                    drawLine(CoralRed, Offset(x2 - 8f, y1), Offset(x2 - 8f, y1 + 24f), 2f)
                    drawLine(CoralRed, Offset(x1 + 6f, y1 + 24f), Offset(x2 - 8f, y1 + 24f), 2f)
                    drawCircle(CoralRed, 9f, Offset(rx, y1 + 24f))
                    drawContext.canvas.nativeCanvas.drawText("V", rx, y1 + 29f, makePaint(Color.White, 13f, true))
                }
                2 -> { // C: V and A both in series
                    drawCircle(CoralRed, 9f, Offset(x1 + 16f, y1))
                    drawCircle(palette.accentPrimary, 9f, Offset(x2 - 16f, y1))
                    drawContext.canvas.nativeCanvas.drawText("V", x1 + 16f, y1 + 5f, makePaint(Color.White, 13f, true))
                    drawContext.canvas.nativeCanvas.drawText("A", x2 - 16f, y1 + 5f, makePaint(Color.White, 13f, true))
                }
                else -> { // D: A in parallel across R, V in series
                    drawCircle(CoralRed, 9f, Offset(x1 + 14f, y1))
                    drawContext.canvas.nativeCanvas.drawText("V", x1 + 14f, y1 + 5f, makePaint(Color.White, 13f, true))
                    drawLine(CoralRed, Offset(rx - 20f, y1), Offset(rx - 20f, y1 + 22f), 2f)
                    drawLine(CoralRed, Offset(rx + 20f, y1), Offset(rx + 20f, y1 + 22f), 2f)
                    drawLine(CoralRed, Offset(rx - 20f, y1 + 22f), Offset(rx + 20f, y1 + 22f), 2f)
                    drawCircle(CoralRed, 9f, Offset(rx, y1 + 22f))
                    drawContext.canvas.nativeCanvas.drawText("A", rx, y1 + 27f, makePaint(Color.White, 13f, true))
                }
            }
        }
    }
}

@Composable
private fun MagFieldCharges2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val xPaint = makePaint(palette.textMuted, 18f, true)
        drawContext.canvas.nativeCanvas.apply {
            for (row in 0..3) {
                for (col in 0..7) {
                    drawText("×", w * 0.10f + col * w * 0.115f, h * 0.22f + row * h * 0.22f, xPaint)
                }
            }
        }
        // q1 larger radius circle (clockwise)
        val c1 = Offset(w * 0.32f, h * 0.50f)
        val r1 = h * 0.34f
        drawCircle(CoralRed, r1, c1, style = Stroke(3.5f))
        drawVectorArrow(CoralRed, Offset(c1.x, c1.y - r1), Offset(c1.x + 28f, c1.y - r1), 4f, 11f)
        // q2 smaller radius circle (counter-clockwise)
        val c2 = Offset(w * 0.72f, h * 0.50f)
        val r2 = h * 0.20f
        drawCircle(palette.accentDeep, r2, c2, style = Stroke(3.5f))
        drawVectorArrow(palette.accentDeep, Offset(c2.x, c2.y - r2), Offset(c2.x - 26f, c2.y - r2), 4f, 11f)

        drawContext.canvas.nativeCanvas.apply {
            drawText("q₁ (CW)", c1.x, c1.y + 6f, makePaint(CoralRed, 21f, true))
            drawText("q₂ (CCW)", c2.x, c2.y + 6f, makePaint(palette.accentDeep, 21f, true))
            drawText("B (into page ×)", w * 0.50f, h * 0.94f, makePaint(palette.textSecondary, 18f, true))
        }
    }
}

@Composable
private fun HeatingCurve2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.14f
        val by = h * 0.84f
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(w * 0.92f, by), 3f, 10f)
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(ox, h * 0.10f), 3f, 10f)

        val p0 = Offset(w * 0.16f, h * 0.78f)
        val p1 = Offset(w * 0.28f, h * 0.62f)
        val p2 = Offset(w * 0.44f, h * 0.62f)
        val p3 = Offset(w * 0.62f, h * 0.34f)
        val p4 = Offset(w * 0.78f, h * 0.34f)
        val p5 = Offset(w * 0.90f, h * 0.18f)
        val pts = listOf(p0, p1, p2, p3, p4, p5)
        for (i in 0 until pts.size - 1) {
            val segColor = if (i == 2) CoralRed else palette.accentDeep
            drawLine(segColor, pts[i], pts[i + 1], if (i == 2) 5.5f else 4f, cap = StrokeCap.Round)
        }
        val numPaint = makePaint(palette.textPrimary, 20f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("Temp (°C)", ox + 28f, h * 0.14f, makePaint(palette.textSecondary, 17f, true))
            drawText("Heat Added", w * 0.84f, by + 24f, makePaint(palette.textSecondary, 17f, true))
            drawText("1", (p0.x + p1.x) / 2f - 14f, (p0.y + p1.y) / 2f, numPaint)
            drawText("2", (p1.x + p2.x) / 2f, p1.y - 10f, numPaint)
            drawText("3", (p2.x + p3.x) / 2f - 16f, (p2.y + p3.y) / 2f, makePaint(CoralRed, 22f, true))
            drawText("4", (p3.x + p4.x) / 2f, p3.y - 10f, numPaint)
            drawText("5", (p4.x + p5.x) / 2f - 14f, (p4.y + p5.y) / 2f, numPaint)
        }
    }
}

@Composable
private fun LewisDiazomethane2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        val formulas = listOf(
            "H₂C–N≡N:" to "(incomplete)",
            "H₂C=N⁺=N⁻::" to "(all octets ✓)",
            "H₂C=N(..)–N:" to "(incomplete)",
            "H₂C⁻–N⁺≡N:" to "(missing C e⁻)",
        )
        panels.forEachIndexed { idx, (tl, sz) ->
            val cx = tl.x + sz.width * 0.54f
            val cy = tl.y + sz.height * 0.56f
            val mainColor = if (idx == 1) palette.emeraldText else palette.textPrimary
            drawContext.canvas.nativeCanvas.apply {
                drawText(formulas[idx].first, cx, cy, makePaint(mainColor, 18f, true))
                drawText(formulas[idx].second, cx, cy + 20f, makePaint(palette.textSecondary, 13f, false))
            }
        }
    }
}

@Composable
private fun CoordinateBond2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        val items = listOf(
            "Na⁺ + Cl⁻ → Na⁺Cl⁻",
            "H• + •H → H:H",
            ":N•• + 3H• → NH₃",
            "BF₃ + :NH₃ → F₃B←NH₃",
        )
        panels.forEachIndexed { idx, (tl, sz) ->
            val cx = tl.x + sz.width * 0.54f
            val cy = tl.y + sz.height * 0.58f
            val c = if (idx == 3) palette.emeraldText else palette.textPrimary
            drawContext.canvas.nativeCanvas.drawText(items[idx], cx, cy, makePaint(c, 16.5f, true))
        }
    }
}

@Composable
private fun CarbsStructures2014(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        fun drawHex(cx: Float, cy: Float, r: Float, col: Color) {
            val p = Path()
            for (i in 0..5) {
                val a = Math.toRadians(60.0 * i)
                val x = cx + (r * cos(a)).toFloat()
                val y = cy + (r * sin(a)).toFloat()
                if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
            }
            p.close()
            drawPath(p, col, style = Stroke(2.8f))
        }
        // A: long fatty tail
        val a = panels[0]
        drawLine(palette.textPrimary, Offset(a.first.x + 28f, a.first.y + 42f), Offset(a.first.x + a.second.width - 20f, a.first.y + 42f), 3f)
        drawContext.canvas.nativeCanvas.drawText("Acyl lipid chain", a.first.x + a.second.width * 0.55f, a.first.y + 68f, makePaint(palette.textSecondary, 13f, false))
        // B: Two rings joined by -O-
        val b = panels[1]
        val bcx = b.first.x + b.second.width * 0.52f
        val bcy = b.first.y + b.second.height * 0.56f
        drawHex(bcx - 28f, bcy, 17f, palette.emeraldText)
        drawHex(bcx + 28f, bcy, 17f, palette.emeraldText)
        drawLine(CoralRed, Offset(bcx - 11f, bcy), Offset(bcx + 11f, bcy), 2.5f)
        drawContext.canvas.nativeCanvas.drawText("O", bcx, bcy - 6f, makePaint(CoralRed, 14f, true))
        // C: open chain Fischer
        val c = panels[2]
        val ccx = c.first.x + c.second.width * 0.52f
        drawLine(palette.textPrimary, Offset(ccx, c.first.y + 18f), Offset(ccx, c.first.y + c.second.height - 14f), 2.5f)
        for (k in 0..2) {
            val y = c.first.y + 28f + k * 14f
            drawLine(palette.textPrimary, Offset(ccx - 16f, y), Offset(ccx + 16f, y), 2f)
        }
        drawContext.canvas.nativeCanvas.drawText("CHO", ccx + 26f, c.first.y + 22f, makePaint(palette.textSecondary, 12f, true))
        // D: single ring
        val d = panels[3]
        drawHex(d.first.x + d.second.width * 0.54f, d.first.y + d.second.height * 0.56f, 20f, palette.accentDeep)
    }
}

// ---------------------------------------------------------------------------
// 2015 NATURAL SCIENCE DIAGRAMS (22)
// ---------------------------------------------------------------------------

@Composable
private fun TempHistogram2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val lx = w * 0.14f
        val rx = w * 0.92f
        val by = h * 0.80f
        drawLine(palette.textSecondary, Offset(lx, h * 0.12f), Offset(lx, by), 3f)
        drawLine(palette.textSecondary, Offset(lx, by), Offset(rx, by), 3f)
        // Temps 19..24 with freqs summing to 15: 19(1), 20(2), 21(3), 22(5), 23(3), 24(1)
        val bars = listOf(19 to 1, 20 to 2, 21 to 3, 22 to 5, 23 to 3, 24 to 1)
        val bw = (rx - lx) / (bars.size + 1)
        val maxH = by - h * 0.20f
        bars.forEachIndexed { idx, (temp, freq) ->
            val x = lx + bw * 0.6f + idx * bw
            val bh = (freq / 5f) * maxH
            val isMode = temp == 22
            drawRect(
                if (isMode) palette.accentPrimary else palette.accentPrimary.copy(alpha = 0.45f),
                topLeft = Offset(x, by - bh),
                size = Size(bw * 0.78f, bh),
            )
            drawContext.canvas.nativeCanvas.apply {
                drawText("$temp°", x + bw * 0.39f, by + 22f, makePaint(palette.textPrimary, 17f, true))
                drawText("$freq", x + bw * 0.39f, by - bh - 7f, makePaint(if (isMode) CoralRed else palette.textSecondary, 17f, true))
            }
        }
        drawContext.canvas.nativeCanvas.drawText("Days", lx - 24f, h * 0.16f, makePaint(palette.textSecondary, 16f, true))
    }
}

@Composable
private fun CompositeSolid2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.46f
        val topCy = h * 0.32f
        val botCy = h * 0.82f
        val rx = w * 0.14f
        val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 5f))

        // Hemisphere dome
        drawArc(palette.accentPrimary.copy(alpha = 0.22f), 180f, 180f, true, Offset(cx - rx, topCy - rx * 0.75f), Size(rx * 2f, rx * 1.5f))
        drawArc(palette.accentDeep, 180f, 180f, false, Offset(cx - rx, topCy - rx * 0.75f), Size(rx * 2f, rx * 1.5f), style = Stroke(3.5f))
        // Cylinder walls & bottom ellipse
        drawLine(palette.accentDeep, Offset(cx - rx, topCy), Offset(cx - rx, botCy), 3.5f)
        drawLine(palette.accentDeep, Offset(cx + rx, topCy), Offset(cx + rx, botCy), 3.5f)
        drawOval(palette.accentDeep, Offset(cx - rx, topCy - 10f), Size(rx * 2f, 20f), style = Stroke(2.2f, pathEffect = dash))
        drawOval(palette.accentDeep, Offset(cx - rx, botCy - 10f), Size(rx * 2f, 20f), style = Stroke(3f))
        // Inner cone cut upward from bottom
        val apex = Offset(cx, botCy - (botCy - topCy) * 0.67f)
        drawLine(CoralRed, Offset(cx - rx, botCy), apex, 3f, pathEffect = dash)
        drawLine(CoralRed, Offset(cx + rx, botCy), apex, 3f, pathEffect = dash)

        drawContext.canvas.nativeCanvas.apply {
            drawText("d = 6 cm", cx, botCy + 28f, makePaint(palette.textPrimary, 18f, true))
            drawText("h_cyl = 12 cm", cx + rx + 62f, (topCy + botCy) / 2f, makePaint(palette.accentDeep, 18f, true))
            drawText("h_cone = 8 cm", cx - rx - 66f, (apex.y + botCy) / 2f, makePaint(CoralRed, 18f, true))
        }
    }
}

@Composable
private fun CenterOfMass2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.16f
        val by = h * 0.84f
        fun px(x: Float) = ox + (x / 8f) * (w * 0.74f)
        fun py(y: Float) = by - (y / 7f) * (h * 0.72f)
        // Grid
        for (i in 1..7) {
            drawLine(palette.softBorder, Offset(px(i.toFloat()), h * 0.12f), Offset(px(i.toFloat()), by), 1f)
            if (i <= 6) drawLine(palette.softBorder, Offset(ox, py(i.toFloat())), Offset(w * 0.90f, py(i.toFloat())), 1f)
        }
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(w * 0.92f, by), 3f, 9f)
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(ox, h * 0.08f), 3f, 9f)

        val p1 = Offset(px(4f), py(5f))
        val p2 = Offset(px(6f), py(3f))
        drawLine(palette.textMuted, p1, p2, 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        drawCircle(palette.accentDeep, 9f, p1)
        drawCircle(CoralRed, 13f, p2)

        drawContext.canvas.nativeCanvas.apply {
            drawText("M₁ (4, 5)", p1.x, p1.y - 14f, makePaint(palette.accentDeep, 19f, true))
            drawText("M₂ (6, 3)", p2.x + 12f, p2.y + 28f, makePaint(CoralRed, 19f, true))
            drawText("y (cm)", ox + 28f, h * 0.13f, makePaint(palette.textSecondary, 16f, true))
            drawText("x (cm)", w * 0.88f, by + 24f, makePaint(palette.textSecondary, 16f, true))
        }
    }
}

@Composable
private fun CapacitorNetwork2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cy = h * 0.50f
        fun drawCap(x: Float, y: Float, label: String, col: Color) {
            drawLine(col, Offset(x - 4f, y - 16f), Offset(x - 4f, y + 16f), 4f)
            drawLine(col, Offset(x + 4f, y - 16f), Offset(x + 4f, y + 16f), 4f)
            drawContext.canvas.nativeCanvas.drawText(label, x, y - 22f, makePaint(col, 17f, true))
        }
        val wire = palette.textPrimary
        drawLine(wire, Offset(w * 0.10f, cy), Offset(w * 0.25f, cy), 3f)
        drawCap(w * 0.27f, cy, "3/7 μF", palette.accentDeep)
        drawLine(wire, Offset(w * 0.29f, cy), Offset(w * 0.40f, cy), 3f)
        // Parallel branch 2 and 1
        drawLine(wire, Offset(w * 0.40f, h * 0.30f), Offset(w * 0.40f, h * 0.70f), 3f)
        drawLine(wire, Offset(w * 0.40f, h * 0.30f), Offset(w * 0.60f, h * 0.30f), 3f)
        drawLine(wire, Offset(w * 0.40f, h * 0.70f), Offset(w * 0.60f, h * 0.70f), 3f)
        drawLine(wire, Offset(w * 0.60f, h * 0.30f), Offset(w * 0.60f, h * 0.70f), 3f)
        drawCap(w * 0.50f, h * 0.30f, "2 μF", palette.emeraldText)
        drawCap(w * 0.50f, h * 0.70f, "1 μF", palette.emeraldText)
        drawLine(wire, Offset(w * 0.60f, cy), Offset(w * 0.71f, cy), 3f)
        drawCap(w * 0.73f, cy, "3/4 μF", palette.accentDeep)
        drawLine(wire, Offset(w * 0.75f, cy), Offset(w * 0.90f, cy), 3f)

        drawCircle(CoralRed, 6f, Offset(w * 0.10f, cy))
        drawCircle(CoralRed, 6f, Offset(w * 0.90f, cy))
        drawContext.canvas.nativeCanvas.apply {
            drawText("a", w * 0.06f, cy + 6f, makePaint(CoralRed, 22f, true))
            drawText("b", w * 0.94f, cy + 6f, makePaint(CoralRed, 22f, true))
        }
    }
}

@Composable
private fun CoupleBeam2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val x1 = w * 0.24f
        val x2 = w * 0.76f
        val y = h * 0.52f
        drawLine(palette.textPrimary, Offset(x1, y), Offset(x2, y), 7f, cap = StrokeCap.Round)
        drawCircle(GoldAccent, 7f, Offset((x1 + x2) / 2f, y))
        drawVectorArrow(CoralRed, Offset(x1, y), Offset(x1, h * 0.18f), 4.5f, 12f)
        drawVectorArrow(palette.accentDeep, Offset(x2, y), Offset(x2, h * 0.86f), 4.5f, 12f)

        drawContext.canvas.nativeCanvas.apply {
            drawText("F₁ = 30 N", x1 - 12f, h * 0.14f, makePaint(CoralRed, 19f, true))
            drawText("F₂ = 30 N", x2 + 12f, h * 0.95f, makePaint(palette.accentDeep, 19f, true))
            drawText("d = 0.80 m", (x1 + x2) / 2f, y - 16f, makePaint(palette.emeraldText, 20f, true))
        }
    }
}

@Composable
private fun PipeContinuity2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cy = h * 0.50f
        val pipe = Path().apply {
            moveTo(w * 0.12f, cy - 46f)
            lineTo(w * 0.42f, cy - 46f)
            lineTo(w * 0.58f, cy - 20f)
            lineTo(w * 0.88f, cy - 20f)
            lineTo(w * 0.88f, cy + 20f)
            lineTo(w * 0.58f, cy + 20f)
            lineTo(w * 0.42f, cy + 46f)
            lineTo(w * 0.12f, cy + 46f)
            close()
        }
        drawPath(pipe, palette.accentPrimary.copy(alpha = 0.22f))
        drawPath(pipe, palette.accentDeep, style = Stroke(3.5f))
        drawVectorArrow(palette.emeraldText, Offset(w * 0.18f, cy), Offset(w * 0.36f, cy), 4f, 11f)
        drawVectorArrow(CoralRed, Offset(w * 0.64f, cy), Offset(w * 0.84f, cy), 4f, 11f)

        drawContext.canvas.nativeCanvas.apply {
            drawText("A₂ = 25 cm²", w * 0.27f, cy - 56f, makePaint(palette.textPrimary, 19f, true))
            drawText("A₁ = 5 cm²", w * 0.74f, cy - 30f, makePaint(CoralRed, 19f, true))
            drawText("v₂", w * 0.27f, cy + 24f, makePaint(palette.emeraldText, 20f, true))
            drawText("v₁", w * 0.74f, cy + 44f, makePaint(CoralRed, 20f, true))
        }
    }
}

@Composable
private fun CircularShm2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val c = Offset(w * 0.50f, h * 0.50f)
        val r = h * 0.38f
        drawCircle(palette.accentDeep, r, c, style = Stroke(3f))
        drawLine(palette.textPrimary, Offset(c.x - r, c.y), Offset(c.x + r, c.y), 3.5f)
        val ang = -Math.toRadians(50.0)
        val px = c.x + (r * cos(ang)).toFloat()
        val py = c.y + (r * sin(ang)).toFloat()
        drawLine(palette.textMuted, Offset(px, py), Offset(px, c.y), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        drawLine(palette.emeraldText, c, Offset(px, py), 3f)
        drawCircle(CoralRed, 9f, Offset(px, py))
        drawCircle(palette.accentPrimary, 7f, Offset(px, c.y))

        drawContext.canvas.nativeCanvas.apply {
            drawText("Q", c.x - r - 18f, c.y + 6f, makePaint(palette.textPrimary, 20f, true))
            drawText("R", c.x + r + 18f, c.y + 6f, makePaint(palette.textPrimary, 20f, true))
            drawText("P (ω)", px + 26f, py - 8f, makePaint(CoralRed, 19f, true))
            drawText("M (SHM)", px, c.y + 24f, makePaint(palette.emeraldText, 18f, true))
        }
    }
}

@Composable
private fun VtGraph2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.14f
        val rx = w * 0.92f
        val by = h * 0.80f
        val ty = h * 0.22f
        fun tx(t: Float) = ox + (t / 14f) * (rx - ox)

        val trap = Path().apply {
            moveTo(tx(0f), by); lineTo(tx(6f), ty); lineTo(tx(10f), ty); lineTo(tx(14f), by); close()
        }
        drawPath(trap, palette.accentPrimary.copy(alpha = 0.20f))
        drawLine(palette.textSecondary, Offset(ox, h * 0.10f), Offset(ox, by), 3f)
        drawLine(palette.textSecondary, Offset(ox, by), Offset(rx, by), 3f)
        drawLine(palette.accentDeep, Offset(tx(0f), by), Offset(tx(6f), ty), 4.5f)
        drawLine(palette.accentDeep, Offset(tx(6f), ty), Offset(tx(10f), ty), 4.5f)
        drawLine(palette.accentDeep, Offset(tx(10f), ty), Offset(tx(14f), by), 4.5f)
        val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
        drawLine(palette.textMuted, Offset(tx(6f), ty), Offset(tx(6f), by), 2f, pathEffect = dash)
        drawLine(palette.textMuted, Offset(tx(10f), ty), Offset(tx(10f), by), 2f, pathEffect = dash)

        drawContext.canvas.nativeCanvas.apply {
            drawText("I", tx(3.8f), h * 0.62f, makePaint(palette.emeraldText, 21f, true))
            drawText("II", tx(8f), h * 0.52f, makePaint(palette.emeraldText, 21f, true))
            drawText("III", tx(11.4f), h * 0.62f, makePaint(palette.emeraldText, 21f, true))
            listOf(0, 6, 10, 14).forEach { t ->
                drawText("${t}s", tx(t.toFloat()), by + 24f, makePaint(palette.textSecondary, 17f, true))
            }
            drawText("v", ox - 18f, h * 0.18f, makePaint(palette.textPrimary, 19f, true))
        }
    }
}

@Composable
private fun Circuit2015Q36(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val lx = w * 0.14f
        val rx = w * 0.86f
        val ty = h * 0.26f
        val by = h * 0.78f
        val wire = palette.textPrimary

        // Left 14 V source
        drawLine(wire, Offset(lx, ty), Offset(lx, h * 0.44f), 3.5f)
        drawLine(wire, Offset(lx, h * 0.58f), Offset(lx, by), 3.5f)
        drawLine(CoralRed, Offset(lx - 18f, h * 0.44f), Offset(lx + 18f, h * 0.44f), 5f)
        drawLine(wire, Offset(lx - 10f, h * 0.58f), Offset(lx + 10f, h * 0.58f), 5f)

        // Top 1 ohm series
        drawZigZagResistor(palette.accentDeep, Offset(lx, ty), Offset(w * 0.42f, ty))
        // Parallel 3 ohm || 6 ohm in top right
        drawLine(wire, Offset(w * 0.42f, ty), Offset(w * 0.46f, ty), 3f)
        drawLine(wire, Offset(w * 0.46f, ty - 22f), Offset(w * 0.46f, ty + 22f), 3f)
        drawZigZagResistor(palette.emeraldText, Offset(w * 0.46f, ty - 22f), Offset(w * 0.82f, ty - 22f), 4, 8f)
        drawZigZagResistor(palette.emeraldText, Offset(w * 0.46f, ty + 22f), Offset(w * 0.82f, ty + 22f), 4, 8f)
        drawLine(wire, Offset(w * 0.82f, ty - 22f), Offset(w * 0.82f, ty + 22f), 3f)
        drawLine(wire, Offset(w * 0.82f, ty), Offset(rx, ty), 3f)
        // Right wire + bottom 4 ohm return
        drawLine(wire, Offset(rx, ty), Offset(rx, by), 3.5f)
        drawZigZagResistor(CoralRed, Offset(rx, by), Offset(lx, by))

        drawContext.canvas.nativeCanvas.apply {
            drawText("14 V", lx + 34f, h * 0.52f, makePaint(CoralRed, 19f, true))
            drawText("1 Ω", w * 0.28f, ty - 16f, makePaint(palette.textPrimary, 19f, true))
            drawText("3 Ω", w * 0.64f, ty - 34f, makePaint(palette.emeraldText, 18f, true))
            drawText("6 Ω", w * 0.64f, ty + 44f, makePaint(palette.emeraldText, 18f, true))
            drawText("4 Ω", w * 0.50f, by - 16f, makePaint(CoralRed, 19f, true))
        }
    }
}

@Composable
private fun SpringOscillator2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val yFloor = h * 0.66f
        val wx = w * 0.14f
        drawLine(palette.textPrimary, Offset(wx, h * 0.22f), Offset(wx, yFloor), 5f)
        drawLine(palette.textSecondary, Offset(wx, yFloor), Offset(w * 0.90f, yFloor), 3.5f)
        // Spring coils
        drawZigZagResistor(palette.accentDeep, Offset(wx, yFloor - 20f), Offset(w * 0.50f, yFloor - 20f), 7, 11f)
        // Mass M at Q
        drawRect(palette.accentPrimary.copy(alpha = 0.25f), Offset(w * 0.50f, yFloor - 40f), Size(44f, 40f))
        drawRect(palette.accentDeep, Offset(w * 0.50f, yFloor - 40f), Size(44f, 40f), style = Stroke(3f))
        // Markers O, Q, P
        drawContext.canvas.nativeCanvas.apply {
            drawText("K", w * 0.32f, yFloor - 42f, makePaint(palette.accentDeep, 20f, true))
            drawText("M", w * 0.50f + 22f, yFloor - 14f, makePaint(palette.textPrimary, 20f, true))
            drawText("O (eq)", w * 0.42f, yFloor + 26f, makePaint(palette.emeraldText, 18f, true))
            drawText("Q", w * 0.55f, yFloor + 26f, makePaint(GoldAccent, 19f, true))
            drawText("P (x = A)", w * 0.78f, yFloor + 26f, makePaint(CoralRed, 19f, true))
        }
        drawCircle(CoralRed, 5f, Offset(w * 0.78f, yFloor))
    }
}

@Composable
private fun BohrChlorine2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        val shells = listOf("2, 6, 8", "2, 6, 8*", "2, 8, 8", "2, 8, 7 (Cl ✓)")
        panels.forEachIndexed { idx, (tl, sz) ->
            val c = Offset(tl.x + sz.width * 0.55f, tl.y + sz.height * 0.52f)
            val col = if (idx == 3) palette.emeraldText else palette.accentDeep
            listOf(12f, 22f, 32f).forEach { r ->
                drawCircle(col.copy(alpha = 0.55f), r, c, style = Stroke(1.8f))
            }
            drawCircle(col, 6f, c)
            drawContext.canvas.nativeCanvas.drawText(
                shells[idx],
                c.x,
                tl.y + sz.height - 6f,
                makePaint(if (idx == 3) palette.emeraldText else palette.textPrimary, 13f, true),
            )
        }
    }
}

@Composable
private fun IupacAlkane2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val y = h * 0.48f
        val xs = listOf(0.14f, 0.30f, 0.46f, 0.62f, 0.78f).map { w * it }
        drawLine(palette.textPrimary, Offset(xs.first(), y), Offset(xs.last(), y), 4f)
        // Methyl branches at C2, C3, C4; ethyl below C4 to show 6-C parent
        drawLine(palette.accentDeep, Offset(xs[1], y), Offset(xs[1], y - 42f), 3.5f)
        drawLine(palette.accentDeep, Offset(xs[2], y), Offset(xs[2], y - 42f), 3.5f)
        drawLine(CoralRed, Offset(xs[3], y), Offset(xs[3], y + 40f), 3.5f)
        drawLine(CoralRed, Offset(xs[3], y + 40f), Offset(xs[4], y + 40f), 3.5f)

        val p = makePaint(palette.textPrimary, 17f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("CH₃", xs[0] - 18f, y + 6f, p)
            drawText("CH", xs[1], y + 22f, p)
            drawText("CH", xs[2], y + 22f, p)
            drawText("CH", xs[3] - 18f, y - 10f, p)
            drawText("CH₃", xs[4] + 22f, y + 6f, p)
            drawText("CH₃", xs[1], y - 48f, makePaint(palette.accentDeep, 17f, true))
            drawText("CH₃", xs[2], y - 48f, makePaint(palette.accentDeep, 17f, true))
            drawText("CH₂–CH₃", xs[3] + 38f, y + 62f, makePaint(CoralRed, 17f, true))
        }
    }
}

@Composable
private fun Triglyceride2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val bx = w * 0.20f
        val ys = listOf(h * 0.26f, h * 0.52f, h * 0.78f)
        drawLine(palette.textPrimary, Offset(bx, ys[0]), Offset(bx, ys[2]), 4f)
        val backbone = listOf("CH₂", "CH", "CH₂")
        val rGroups = listOf("– O – C(=O) – R₁", "– O – C(=O) – R₂", "– O – C(=O) – R₃")
        ys.forEachIndexed { idx, y ->
            drawCircle(palette.card, 14f, Offset(bx, y))
            drawContext.canvas.nativeCanvas.apply {
                drawText(backbone[idx], bx, y + 7f, makePaint(palette.accentDeep, 19f, true))
                drawText(rGroups[idx], w * 0.56f, y + 7f, makePaint(palette.textPrimary, 20f, true))
            }
        }
    }
}

@Composable
private fun RateGraphs2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        panels.forEachIndexed { idx, (tl, sz) ->
            val ox = tl.x + 28f
            val by = tl.y + sz.height - 14f
            val rx = tl.x + sz.width - 14f
            val ty = tl.y + 16f
            drawLine(palette.textSecondary, Offset(ox, ty), Offset(ox, by), 2f)
            drawLine(palette.textSecondary, Offset(ox, by), Offset(rx, by), 2f)
            val path = Path()
            when (idx) {
                0 -> { path.moveTo(ox, by); path.lineTo(rx, ty) } // A linear up
                1 -> { // B increasing plateau
                    path.moveTo(ox, by)
                    path.quadraticTo((ox + rx) / 2f, ty, rx, ty + 6f)
                }
                2 -> { path.moveTo(ox, (ty + by) / 2f); path.lineTo(rx, (ty + by) / 2f) } // C flat
                else -> { // D exponential decay of reactant!
                    path.moveTo(ox, ty + 4f)
                    path.quadraticTo(ox + (rx - ox) * 0.35f, by - 4f, rx, by - 2f)
                }
            }
            drawPath(path, if (idx == 3) palette.emeraldText else palette.accentDeep, style = Stroke(3f, cap = StrokeCap.Round))
        }
    }
}

@Composable
private fun HybridizationSchemes2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val panels = drawQuadPanels(palette)
        val desc = listOf(
            "sp³: [↑↓][↑][↑][ ]",
            "sp³: [↑↓][↑↓][↑][↑] ✓",
            "sp²: [↑↓][↑][↑]",
            "sp²: [↑↓][↑↓][↑]",
        )
        panels.forEachIndexed { idx, (tl, sz) ->
            drawContext.canvas.nativeCanvas.drawText(
                desc[idx],
                tl.x + sz.width * 0.54f,
                tl.y + sz.height * 0.58f,
                makePaint(if (idx == 1) palette.emeraldText else palette.textPrimary, 16f, true),
            )
        }
    }
}

@Composable
private fun DnaReplication2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // Parent helix C on left
        for (i in 0..24) {
            val y = h * 0.18f + i * (h * 0.64f / 24f)
            val xOff = 12f * sin(i * 0.45f)
            drawCircle(palette.accentDeep, 3.2f, Offset(w * 0.22f + xOff, y))
            drawCircle(palette.accentDeep, 3.2f, Offset(w * 0.22f - xOff, y))
        }
        drawVectorArrow(palette.textSecondary, Offset(w * 0.32f, h * 0.50f), Offset(w * 0.48f, h * 0.30f), 3f, 10f)
        drawVectorArrow(palette.textSecondary, Offset(w * 0.32f, h * 0.50f), Offset(w * 0.48f, h * 0.70f), 3f, 10f)
        // Daughter A (top) & B (bottom): one old dark + one new coral strand
        listOf(h * 0.28f, h * 0.72f).forEachIndexed { idx, cy ->
            drawLine(palette.accentDeep, Offset(w * 0.54f, cy - 8f), Offset(w * 0.84f, cy - 8f), 4f)
            drawLine(CoralRed, Offset(w * 0.54f, cy + 8f), Offset(w * 0.84f, cy + 8f), 4f)
            drawContext.canvas.nativeCanvas.drawText(
                if (idx == 0) "Daughter A" else "Daughter B",
                w * 0.70f,
                if (idx == 0) cy - 22f else cy + 30f,
                makePaint(palette.emeraldText, 18f, true),
            )
        }
        drawContext.canvas.nativeCanvas.drawText("Parent C", w * 0.22f, h * 0.92f, makePaint(palette.accentDeep, 19f, true))
    }
}

@Composable
private fun EnergyPyramid2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val tiers = listOf(
            Triple(0.18f, 0.32f, "Tertiary (0.1%)"),
            Triple(0.32f, 0.48f, "Secondary (1%)"),
            Triple(0.48f, 0.66f, "Primary (10%)"),
            Triple(0.66f, 0.86f, "Producers (100%)"),
        )
        tiers.forEachIndexed { idx, (yTopRatio, yBotRatio, text) ->
            val yTop = h * yTopRatio
            val yBot = h * yBotRatio
            val halfTop = w * (0.04f + idx * 0.07f)
            val halfBot = w * (0.04f + (idx + 1) * 0.07f)
            val cx = w * 0.45f
            val path = Path().apply {
                moveTo(cx - halfTop, yTop); lineTo(cx + halfTop, yTop)
                lineTo(cx + halfBot, yBot); lineTo(cx - halfBot, yBot); close()
            }
            drawPath(path, palette.accentPrimary.copy(alpha = 0.18f + idx * 0.14f))
            drawPath(path, palette.accentDeep, style = Stroke(2.5f))
            drawVectorArrow(CoralRed, Offset(cx + (halfTop + halfBot) / 2f, (yTop + yBot) / 2f), Offset(cx + halfBot + 34f, (yTop + yBot) / 2f - 6f), 2.5f, 8f)
            drawContext.canvas.nativeCanvas.drawText(text, cx + halfBot + 96f, (yTop + yBot) / 2f + 6f, makePaint(palette.textPrimary, 16f, true))
        }
        drawContext.canvas.nativeCanvas.drawText("Heat Lost (~90%/step)", w * 0.80f, h * 0.13f, makePaint(CoralRed, 16f, true))
    }
}

@Composable
private fun CelluloseStructure2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 4f))
        listOf(h * 0.30f, h * 0.70f).forEach { cy ->
            for (k in 0..3) {
                val cx = w * 0.20f + k * w * 0.20f
                val p = Path()
                for (i in 0..5) {
                    val a = Math.toRadians(60.0 * i)
                    val x = cx + 22f * cos(a).toFloat()
                    val y = cy + 18f * sin(a).toFloat()
                    if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
                }
                p.close()
                drawPath(p, palette.accentDeep, style = Stroke(2.8f))
                if (k < 3) drawLine(CoralRed, Offset(cx + 22f, cy), Offset(cx + w * 0.20f - 22f, cy), 3f)
            }
        }
        // Inter-chain H-bonds
        for (k in 0..3) {
            val cx = w * 0.20f + k * w * 0.20f
            drawLine(palette.emeraldText, Offset(cx, h * 0.39f), Offset(cx, h * 0.61f), 2.5f, pathEffect = dash)
        }
        drawContext.canvas.nativeCanvas.drawText("β-1,4 glycosidic chains + H-bonds", w * 0.50f, h * 0.92f, makePaint(palette.emeraldText, 17f, true))
    }
}

@Composable
private fun BellJarLungs2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.50f
        // Jar
        val jar = Path().apply {
            moveTo(cx - 24f, h * 0.14f)
            lineTo(cx - 24f, h * 0.26f)
            lineTo(cx - 88f, h * 0.40f)
            lineTo(cx - 88f, h * 0.78f)
            lineTo(cx + 88f, h * 0.78f)
            lineTo(cx + 88f, h * 0.40f)
            lineTo(cx + 24f, h * 0.26f)
            lineTo(cx + 24f, h * 0.14f)
        }
        drawPath(jar, palette.textSecondary, style = Stroke(3.5f))
        // Y-tube
        drawLine(palette.accentDeep, Offset(cx, h * 0.10f), Offset(cx, h * 0.42f), 5f)
        drawLine(palette.accentDeep, Offset(cx, h * 0.42f), Offset(cx - 32f, h * 0.52f), 4f)
        drawLine(palette.accentDeep, Offset(cx, h * 0.42f), Offset(cx + 32f, h * 0.52f), 4f)
        // Balloon lungs
        drawOval(CoralRed.copy(alpha = 0.40f), Offset(cx - 56f, h * 0.48f), Size(40f, 52f))
        drawOval(CoralRed, Offset(cx - 56f, h * 0.48f), Size(40f, 52f), style = Stroke(2.8f))
        drawOval(CoralRed.copy(alpha = 0.40f), Offset(cx + 16f, h * 0.48f), Size(40f, 52f))
        drawOval(CoralRed, Offset(cx + 16f, h * 0.48f), Size(40f, 52f), style = Stroke(2.8f))
        // Rubber diaphragm pushed upward
        val sheet = Path().apply {
            moveTo(cx - 88f, h * 0.78f)
            quadraticTo(cx, h * 0.68f, cx + 88f, h * 0.78f)
        }
        drawPath(sheet, palette.emeraldText, style = Stroke(5f))

        drawContext.canvas.nativeCanvas.apply {
            drawText("Y-tube", cx + 60f, h * 0.20f, makePaint(palette.accentDeep, 17f, true))
            drawText("Balloons (Lungs)", cx + 128f, h * 0.56f, makePaint(CoralRed, 16f, true))
            drawText("Rubber sheet", cx, h * 0.92f, makePaint(palette.emeraldText, 17f, true))
        }
    }
}

@Composable
private fun DoubleCirculation2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.50f
        drawRoundRect(palette.glassMint, Offset(cx - 52f, h * 0.08f), Size(104f, 34f), androidx.compose.ui.geometry.CornerRadius(12f, 12f))
        drawRoundRect(CoralRed.copy(alpha = 0.20f), Offset(cx - 46f, h * 0.38f), Size(92f, 44f), androidx.compose.ui.geometry.CornerRadius(14f, 14f))
        drawRoundRect(palette.accentPrimary.copy(alpha = 0.20f), Offset(cx - 60f, h * 0.76f), Size(120f, 34f), androidx.compose.ui.geometry.CornerRadius(12f, 12f))

        drawVectorArrow(CoralRed, Offset(cx - 24f, h * 0.62f), Offset(cx - 24f, h * 0.75f), 3.5f, 10f)
        drawVectorArrow(palette.accentDeep, Offset(cx + 24f, h * 0.75f), Offset(cx + 24f, h * 0.62f), 3.5f, 10f)
        drawVectorArrow(CoralRed, Offset(cx - 24f, h * 0.25f), Offset(cx - 24f, h * 0.37f), 3.5f, 10f)
        drawVectorArrow(palette.accentDeep, Offset(cx + 24f, h * 0.37f), Offset(cx + 24f, h * 0.25f), 3.5f, 10f)

        val p = makePaint(palette.textPrimary, 17f, true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("Lungs", cx, h * 0.19f, p)
            drawText("Heart", cx, h * 0.51f, p)
            drawText("Body Tissues", cx, h * 0.87f, p)
            drawText("1 (Aorta)", cx - 72f, h * 0.70f, makePaint(CoralRed, 16f, true))
            drawText("2 (Vena cava)", cx + 82f, h * 0.70f, makePaint(palette.accentDeep, 16f, true))
            drawText("3 (Pulm. vein)", cx - 78f, h * 0.32f, makePaint(CoralRed, 16f, true))
            drawText("4 (Pulm. art.)", cx + 82f, h * 0.32f, makePaint(palette.accentDeep, 16f, true))
        }
    }
}

@Composable
private fun CatalaseGraph2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val ox = w * 0.16f
        val rx = w * 0.90f
        val by = h * 0.80f
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(rx, by), 3f, 9f)
        drawVectorArrow(palette.textSecondary, Offset(ox, by), Offset(ox, h * 0.12f), 3f, 9f)

        val curve = Path().apply {
            moveTo(ox, by)
            cubicTo(ox + (rx - ox) * 0.35f, h * 0.26f, ox + (rx - ox) * 0.65f, h * 0.22f, rx, h * 0.22f)
        }
        drawPath(curve, palette.accentDeep, style = Stroke(4f, cap = StrokeCap.Round))
        listOf("0.1", "0.2", "0.3", "0.4", "0.5", "0.6").forEachIndexed { idx, lbl ->
            val x = ox + (idx + 1) * ((rx - ox) / 6.5f)
            drawContext.canvas.nativeCanvas.drawText(lbl, x, by + 22f, makePaint(palette.textSecondary, 16f, true))
        }
        drawContext.canvas.nativeCanvas.apply {
            drawText("Rate", ox - 24f, h * 0.20f, makePaint(palette.textPrimary, 17f, true))
            drawText("[Substrate] %", w * 0.56f, h * 0.96f, makePaint(palette.textPrimary, 16f, true))
        }
    }
}

@Composable
private fun WaterCycle2015(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // Sea on left, land/mountain on right
        drawRect(palette.accentPrimary.copy(alpha = 0.25f), Offset(w * 0.06f, h * 0.70f), Size(w * 0.38f, h * 0.20f))
        val mtn = Path().apply {
            moveTo(w * 0.44f, h * 0.90f); lineTo(w * 0.66f, h * 0.48f); lineTo(w * 0.94f, h * 0.90f); close()
        }
        drawPath(mtn, palette.emeraldText.copy(alpha = 0.25f))
        // Cloud top
        drawOval(palette.textSecondary.copy(alpha = 0.22f), Offset(w * 0.36f, h * 0.12f), Size(w * 0.34f, h * 0.20f))
        // Arrows A, B, C, D
        drawVectorArrow(palette.accentDeep, Offset(w * 0.22f, h * 0.68f), Offset(w * 0.34f, h * 0.34f), 3.5f, 10f)
        drawVectorArrow(palette.emeraldText, Offset(w * 0.54f, h * 0.68f), Offset(w * 0.52f, h * 0.34f), 3.5f, 10f)
        drawVectorArrow(CoralRed, Offset(w * 0.68f, h * 0.30f), Offset(w * 0.78f, h * 0.58f), 3.5f, 10f)

        drawContext.canvas.nativeCanvas.apply {
            drawText("Sea", w * 0.22f, h * 0.84f, makePaint(palette.accentDeep, 17f, true))
            drawText("A: Evap.", w * 0.18f, h * 0.50f, makePaint(palette.accentDeep, 16f, true))
            drawText("B: Transp.", w * 0.44f, h * 0.54f, makePaint(palette.emeraldText, 16f, true))
            drawText("C: Cond.", w * 0.52f, h * 0.24f, makePaint(palette.textPrimary, 16f, true))
            drawText("D: Precip.", w * 0.84f, h * 0.44f, makePaint(CoralRed, 16f, true))
        }
    }
}
