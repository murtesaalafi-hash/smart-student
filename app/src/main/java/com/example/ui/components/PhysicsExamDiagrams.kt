package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

/**
 * Custom Canvas physics figures for diagram-based questions in EE Physics 2017.
 */
@Composable
fun PhysicsExamDiagramCard(
    diagramId: String,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val caption = when (diagramId) {
        "q37_conical_pendulum" -> "Figure: Conical Pendulum (angle θ to vertical, radius r, center O)"
        "q40_vt_graph" -> "Figure: Velocity-Time Graph (0 s to 14 s)"
        "q48_moment_of_inertia" -> "Figure: Point Masses m₄..m₁ on Massless Rod along x-axis"
        "q59_rectifier_circuit" -> "Figure: Half-Wave AC Rectifier with Diode & Load Resistor R_L"
        "m_sat_q45_rect" -> "Figure: Four Rectangles of Area = 4 with Given Side Widths"
        "m_phys_q04_vectors" -> "Figure: Four Vector Triangle Diagrams (A, B, and C)"
        "m_phys_q08_atwood" -> "Figure: Atwood Machine (M = 9 kg, m = 6 kg, Frictionless Pulley)"
        "m_phys_q15_vt_graph" -> "Figure: Piecewise Velocity-Time Graph (0–10 s, 10–50 s, 50–t s)"
        "m_phys_q19_box" -> "Figure: Rectangular Block (Weight 600 N, Dimensions 3 m × 2 m × 4 m)"
        "m_phys_q24_tank" -> "Figure: Cylindrical Water Tank with Side Holes A, B, and C"
        "m_phys_q27_friction" -> "Figure: Free-Body Diagram of 2 kg Block Moving at Constant Velocity"
        "m_phys_q33_tension" -> "Figure: 5 kg Block Suspended in Equilibrium by Strings T₁ and T₂ (53°)"
        "m_phys_q41_two_blocks" -> "Figure: Connected Blocks M₂ (8 kg) and M₁ (4 kg) Pulled by 36 N"
        else -> entranceDiagramCaption(diagramId) ?: entranceSocDiagramCaption(diagramId) ?: entrance2016DiagramCaption(diagramId) ?: entrance2017DiagramCaption(diagramId) ?: return
    }
    val diagramHeight = if (diagramId.startsWith("e2014_") || diagramId.startsWith("e2015_") || diagramId.startsWith("e2016_") || diagramId.startsWith("e2017_")) 196.dp else 170.dp

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = palette.glassMint.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, palette.softBorder),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = caption,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = palette.emeraldText,
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(diagramHeight)
                    .background(palette.card, RoundedCornerShape(8.dp))
                    .padding(8.dp),
            ) {
                when (diagramId) {
                    "q37_conical_pendulum" -> ConicalPendulumDiagram(palette)
                    "q40_vt_graph" -> VelocityTimeGraphDiagram(palette)
                    "q48_moment_of_inertia" -> MomentOfInertiaRodDiagram(palette)
                    "q59_rectifier_circuit" -> AcRectifierCircuitDiagram(palette)
                    "m_sat_q45_rect" -> SatRectanglesDiagram(palette)
                    "m_phys_q04_vectors" -> ModelVectorTrianglesDiagram(palette)
                    "m_phys_q08_atwood" -> ModelAtwoodMachineDiagram(palette)
                    "m_phys_q15_vt_graph" -> ModelVtTrapezoidDiagram(palette)
                    "m_phys_q19_box" -> ModelRectangularBoxDiagram(palette)
                    "m_phys_q24_tank" -> ModelWaterTankDiagram(palette)
                    "m_phys_q27_friction" -> ModelFrictionBlockDiagram(palette)
                    "m_phys_q33_tension" -> ModelTensionStringsDiagram(palette)
                    "m_phys_q41_two_blocks" -> ModelTwoBlocksDiagram(palette)
                    else -> {
                        when {
                            diagramId.startsWith("e2017_") -> RenderEntrance2017Diagram(diagramId, palette)
                            diagramId.startsWith("e2016_") -> RenderEntrance2016Diagram(diagramId, palette)
                            diagramId.contains("_soc_") -> RenderEntranceSocDiagram(diagramId, palette)
                            else -> RenderEntranceNatDiagram(diagramId, palette)
                        }
                    }
                }
            }
        }
    }
}

private fun makeTextPaint(color: Color, textSizePx: Float, bold: Boolean = false): android.graphics.Paint =
    android.graphics.Paint().apply {
        this.color = color.toArgb()
        this.textSize = textSizePx
        isAntiAlias = true
        isFakeBoldText = bold
        textAlign = android.graphics.Paint.Align.CENTER
    }

@Composable
private fun ConicalPendulumDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val topCenter = Offset(w * 0.5f, h * 0.12f)
        val orbitCenter = Offset(w * 0.5f, h * 0.72f)
        val bob = Offset(w * 0.74f, h * 0.72f)
        val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))

        // Ceiling bar
        drawLine(
            color = palette.textSecondary,
            start = Offset(w * 0.34f, topCenter.y),
            end = Offset(w * 0.66f, topCenter.y),
            strokeWidth = 5f,
            cap = StrokeCap.Round,
        )
        // Vertical dashed axis
        drawLine(
            color = palette.textMuted,
            start = topCenter,
            end = orbitCenter,
            strokeWidth = 3f,
            pathEffect = dash,
        )
        // Horizontal orbit ellipse
        drawOval(
            color = palette.accentPrimary.copy(alpha = 0.55f),
            topLeft = Offset(w * 0.24f, h * 0.60f),
            size = Size(w * 0.52f, h * 0.24f),
            style = Stroke(width = 3.2f, pathEffect = dash),
        )
        // Radius r line from O to bob
        drawLine(
            color = palette.emeraldText,
            start = orbitCenter,
            end = bob,
            strokeWidth = 3.5f,
        )
        // String from pivot to bob
        drawLine(
            color = palette.textPrimary,
            start = topCenter,
            end = bob,
            strokeWidth = 4.2f,
        )
        // Angle arc for theta
        drawArc(
            color = GoldAccent,
            startAngle = 68f,
            sweepAngle = 22f,
            useCenter = false,
            topLeft = Offset(topCenter.x - 42f, topCenter.y - 42f),
            size = Size(84f, 84f),
            style = Stroke(width = 3.2f),
        )
        // Tension arrow T along string upward
        val midString = Offset((topCenter.x + bob.x) / 2f, (topCenter.y + bob.y) / 2f)
        drawLine(
            color = palette.accentDeep,
            start = bob,
            end = midString,
            strokeWidth = 4.5f,
        )
        // Center dot O and mass bob m
        drawCircle(color = palette.textPrimary, radius = 5.5f, center = orbitCenter)
        drawCircle(color = palette.accentPrimary, radius = 14f, center = bob)

        val labelPaint = makeTextPaint(palette.textPrimary, 26f, bold = true)
        val accentPaint = makeTextPaint(palette.emeraldText, 24f, bold = true)
        drawContext.canvas.nativeCanvas.apply {
            drawText("θ", topCenter.x + 22f, topCenter.y + 56f, makeTextPaint(GoldAccent, 26f, true))
            drawText("T", midString.x + 28f, midString.y - 6f, accentPaint)
            drawText("O", orbitCenter.x - 18f, orbitCenter.y + 8f, labelPaint)
            drawText("r", (orbitCenter.x + bob.x) / 2f, orbitCenter.y - 10f, accentPaint)
            drawText("m", bob.x + 24f, bob.y + 8f, labelPaint)
        }
    }
}

@Composable
private fun VelocityTimeGraphDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val originX = w * 0.14f
        val endX = w * 0.94f
        val yZero = h * 0.64f
        val yTop = h * 0.16f // v = 12 m/s
        val yBottom = h * 0.88f // v = -6 m/s

        fun xAt(t: Float): Float = originX + (t / 14f) * (endX - originX)

        // Axes
        drawLine(palette.textSecondary, Offset(originX, h * 0.08f), Offset(originX, h * 0.93f), strokeWidth = 3f)
        drawLine(palette.textSecondary, Offset(originX, yZero), Offset(endX, yZero), strokeWidth = 3f)

        // Shaded negative area (0..2s) and positive trapezoid (2..14s)
        val negPath = Path().apply {
            moveTo(xAt(0f), yBottom)
            lineTo(xAt(2f), yZero)
            lineTo(xAt(0f), yZero)
            close()
        }
        drawPath(negPath, color = CoralRed.copy(alpha = 0.22f))

        val posPath = Path().apply {
            moveTo(xAt(2f), yZero)
            lineTo(xAt(6f), yTop)
            lineTo(xAt(10f), yTop)
            lineTo(xAt(14f), yZero)
            close()
        }
        drawPath(posPath, color = palette.accentPrimary.copy(alpha = 0.22f))

        // Graph polyline
        val lineColor = palette.accentDeep
        drawLine(lineColor, Offset(xAt(0f), yBottom), Offset(xAt(2f), yZero), strokeWidth = 4.5f)
        drawLine(lineColor, Offset(xAt(2f), yZero), Offset(xAt(6f), yTop), strokeWidth = 4.5f)
        drawLine(lineColor, Offset(xAt(6f), yTop), Offset(xAt(10f), yTop), strokeWidth = 4.5f)
        drawLine(lineColor, Offset(xAt(10f), yTop), Offset(xAt(14f), yZero), strokeWidth = 4.5f)

        val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
        drawLine(palette.textMuted, Offset(xAt(6f), yZero), Offset(xAt(6f), yTop), strokeWidth = 2f, pathEffect = dash)
        drawLine(palette.textMuted, Offset(xAt(10f), yZero), Offset(xAt(10f), yTop), strokeWidth = 2f, pathEffect = dash)

        val axisPaint = makeTextPaint(palette.textPrimary, 21f, bold = true)
        val mutedPaint = makeTextPaint(palette.textSecondary, 19f, bold = false)
        drawContext.canvas.nativeCanvas.apply {
            drawText("v(m/s)", originX + 12f, h * 0.12f, axisPaint)
            drawText("12", originX - 24f, yTop + 6f, axisPaint)
            drawText("-6", originX - 24f, yBottom + 4f, makeTextPaint(CoralRed, 20f, true))
            listOf(2, 6, 10, 14).forEach { t ->
                drawText("${t}s", xAt(t.toFloat()), yZero + 26f, mutedPaint)
            }
        }
    }
}

@Composable
private fun MomentOfInertiaRodDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val yRod = h * 0.55f
        val xMin = -5f
        val xMax = 6f
        fun xAt(xMeters: Float): Float = w * 0.08f + ((xMeters - xMin) / (xMax - xMin)) * (w * 0.84f)

        // y-axis through x = 0
        val xZero = xAt(0f)
        drawLine(
            color = CoralRed.copy(alpha = 0.75f),
            start = Offset(xZero, h * 0.10f),
            end = Offset(xZero, h * 0.90f),
            strokeWidth = 3f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)),
        )
        // Massless rod along x-axis
        drawLine(
            color = palette.textPrimary,
            start = Offset(xAt(-4.4f), yRod),
            end = Offset(xAt(5.4f), yRod),
            strokeWidth = 6f,
            cap = StrokeCap.Round,
        )

        val masses = listOf(
            Triple(-4f, "m₄=5kg", "-4m"),
            Triple(0f, "m₃=3kg", "0m"),
            Triple(2f, "m₂=1kg", "2m"),
            Triple(5f, "m₁=4kg", "5m"),
        )
        val labelPaint = makeTextPaint(palette.textPrimary, 20f, bold = true)
        val posPaint = makeTextPaint(palette.emeraldText, 19f, bold = true)
        masses.forEach { (xm, mLabel, posLabel) ->
            val cx = xAt(xm)
            drawCircle(color = palette.accentPrimary, radius = 12f, center = Offset(cx, yRod))
            drawContext.canvas.nativeCanvas.apply {
                drawText(mLabel, cx, yRod - 22f, labelPaint)
                drawText(posLabel, cx, yRod + 32f, posPaint)
            }
        }
        drawContext.canvas.nativeCanvas.drawText(
            "y-axis",
            xZero + 38f,
            h * 0.18f,
            makeTextPaint(CoralRed, 20f, true),
        )
    }
}

@Composable
private fun AcRectifierCircuitDiagram(palette: SmartStudentPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val leftX = w * 0.16f
        val rightX = w * 0.80f
        val topY = h * 0.25f
        val botY = h * 0.76f
        val acCenter = Offset(leftX, (topY + botY) / 2f)

        val wireColor = palette.textPrimary
        // Top branch left->right
        drawLine(wireColor, Offset(leftX, topY), Offset(rightX, topY), strokeWidth = 3.5f)
        // Left vertical split around AC circle
        drawLine(wireColor, Offset(leftX, topY), Offset(leftX, acCenter.y - 22f), strokeWidth = 3.5f)
        drawLine(wireColor, Offset(leftX, acCenter.y + 22f), Offset(leftX, botY), strokeWidth = 3.5f)
        // Right vertical with Load Resistor R_L box
        drawLine(wireColor, Offset(rightX, topY), Offset(rightX, acCenter.y - 24f), strokeWidth = 3.5f)
        drawLine(wireColor, Offset(rightX, acCenter.y + 24f), Offset(rightX, botY), strokeWidth = 3.5f)
        drawRect(
            color = palette.accentPrimary.copy(alpha = 0.18f),
            topLeft = Offset(rightX - 16f, acCenter.y - 24f),
            size = Size(32f, 48f),
        )
        drawRect(
            color = palette.accentDeep,
            topLeft = Offset(rightX - 16f, acCenter.y - 24f),
            size = Size(32f, 48f),
            style = Stroke(width = 3f),
        )

        // Lower branch with Diode pointing RIGHT toward R_L
        val dMidX = (leftX + rightX) / 2f
        drawLine(wireColor, Offset(leftX, botY), Offset(dMidX - 16f, botY), strokeWidth = 3.5f)
        drawLine(wireColor, Offset(dMidX + 16f, botY), Offset(rightX, botY), strokeWidth = 3.5f)
        val tri = Path().apply {
            moveTo(dMidX - 14f, botY - 14f)
            lineTo(dMidX - 14f, botY + 14f)
            lineTo(dMidX + 14f, botY)
            close()
        }
        drawPath(tri, color = palette.accentPrimary)
        drawLine(wireColor, Offset(dMidX + 14f, botY - 14f), Offset(dMidX + 14f, botY + 14f), strokeWidth = 4f)

        // AC source circle
        drawCircle(color = palette.card, radius = 22f, center = acCenter)
        drawCircle(color = palette.accentDeep, radius = 22f, center = acCenter, style = Stroke(width = 3.5f))

        drawContext.canvas.nativeCanvas.apply {
            drawText("~", acCenter.x, acCenter.y + 9f, makeTextPaint(palette.accentDeep, 30f, true))
            drawText("AC", acCenter.x - 36f, acCenter.y + 7f, makeTextPaint(palette.textSecondary, 20f, true))
            drawText("a (+)", leftX + 26f, topY - 10f, makeTextPaint(CoralRed, 20f, true))
            drawText("b (-)", leftX + 26f, botY + 26f, makeTextPaint(palette.emeraldText, 20f, true))
            drawText("R_L", rightX + 34f, acCenter.y + 7f, makeTextPaint(palette.textPrimary, 22f, true))
            drawText("Diode →", dMidX, botY - 22f, makeTextPaint(palette.emeraldText, 19f, true))
        }
    }
}
