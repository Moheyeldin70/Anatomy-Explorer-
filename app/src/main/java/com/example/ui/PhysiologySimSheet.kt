package com.example.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.LearningCurriculum
import com.example.model.PhysiologySimType
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhysiologySimSheet(
    activeSim: PhysiologySimType,
    bpm: Int,
    onSelectSim: (PhysiologySimType) -> Unit,
    onBpmChanged: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    val spec = remember(activeSim) {
        LearningCurriculum.simulations.first { it.type == activeSim }
    }
    var rate by remember(activeSim) {
        mutableFloatStateOf(if (activeSim == PhysiologySimType.CARDIAC_CYCLE) bpm.toFloat() else spec.defaultRate)
    }
    var playing by remember { mutableStateOf(true) }
    var phase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(playing, rate, activeSim) {
        while (playing) {
            delay(32L)
            val speedFactor = when (activeSim) {
                PhysiologySimType.CARDIAC_CYCLE -> rate / 60f
                PhysiologySimType.LUNG_VENTILATION -> rate / 32f
                PhysiologySimType.DIGESTIVE_PERISTALSIS -> rate / 5f
                PhysiologySimType.RENAL_FILTRATION -> rate / 110f
                PhysiologySimType.NEURAL_CONDUCTION -> rate / 45f
                PhysiologySimType.MUSCLE_CONTRACTION -> rate / 24f
            }
            phase = (phase + 0.032f * speedFactor) % 10f
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.MonitorHeart,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Physiological Simulations",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                LearningCurriculum.simulations.forEach { sim ->
                    FilterChip(
                        selected = sim.type == activeSim,
                        onClick = { onSelectSim(sim.type) },
                        label = { Text(sim.title.substringBefore(" ")) },
                        modifier = Modifier.testTag("sim_chip_${sim.type.name.lowercase()}")
                    )
                }
            }

            Column {
                Text(spec.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    spec.latinSubtitle,
                    style = MaterialTheme.typography.labelMedium.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    spec.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Live Waveform Canvas
            val waveColor = when (activeSim) {
                PhysiologySimType.CARDIAC_CYCLE -> Color(0xFFF43F5E)
                PhysiologySimType.LUNG_VENTILATION -> Color(0xFF2DD4BF)
                PhysiologySimType.DIGESTIVE_PERISTALSIS -> Color(0xFF34D399)
                PhysiologySimType.RENAL_FILTRATION -> Color(0xFF38BDF8)
                PhysiologySimType.NEURAL_CONDUCTION -> Color(0xFFFBBF24)
                PhysiologySimType.MUSCLE_CONTRACTION -> Color(0xFFA78BFA)
            }
            val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                    .padding(10.dp)
            ) {
                val w = size.width
                val h = size.height
                val midY = h * 0.55f

                // Grid lines
                for (i in 1..3) {
                    val y = h * i / 4f
                    drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
                }

                val path = Path()
                val steps = 160
                for (i in 0..steps) {
                    val frac = i.toFloat() / steps
                    val t = (frac * 2.2f + phase) % 1f
                    val yNorm = sampleWaveform(activeSim, t, rate)
                    val px = frac * w
                    val py = (midY - yNorm * (h * 0.38f)).coerceIn(8f, h - 8f)
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                drawPath(path, color = waveColor, style = Stroke(width = 4f, cap = StrokeCap.Round))
            }

            // Derived Grounded Metrics
            val (m1, m2) = computeMetrics(activeSim, rate)
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                MetricBox(spec.primaryMetricLabel, m1, Modifier.weight(1f))
                MetricBox(spec.secondaryMetricLabel, m2, Modifier.weight(1f))
            }

            // Rate Slider + Play/Pause
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(
                    onClick = { playing = !playing },
                    modifier = Modifier.size(48.dp).testTag("sim_play_pause")
                ) {
                    Icon(
                        imageVector = if (playing) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (playing) "Pause simulation" else "Play simulation",
                        tint = waveColor
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "${spec.controlLabel}: ${rate.toInt()} ${spec.unit}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Slider(
                        value = rate,
                        onValueChange = {
                            rate = it
                            if (activeSim == PhysiologySimType.CARDIAC_CYCLE) {
                                onBpmChanged(it.toInt())
                            }
                        },
                        valueRange = spec.minRate..spec.maxRate,
                        modifier = Modifier.testTag("sim_rate_slider")
                    )
                }
            }

            Text(
                text = "Note: ${spec.clinicalNote}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MetricBox(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(2.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

private fun sampleWaveform(type: PhysiologySimType, t: Float, rate: Float): Float = when (type) {
    PhysiologySimType.CARDIAC_CYCLE -> {
        val p = 0.22f * exp(-((t - 0.16f) / 0.035f).pow(2))
        val q = -0.25f * exp(-((t - 0.28f) / 0.012f).pow(2))
        val r = 1.0f * exp(-((t - 0.305f) / 0.013f).pow(2))
        val s = -0.34f * exp(-((t - 0.33f) / 0.013f).pow(2))
        val tw = 0.36f * exp(-((t - 0.56f) / 0.06f).pow(2))
        p + q + r + s + tw
    }
    PhysiologySimType.LUNG_VENTILATION -> sin(t * 2f * PI).toFloat() * 0.85f
    PhysiologySimType.DIGESTIVE_PERISTALSIS -> (0.5f * sin(t * 2f * PI) + 0.35f * sin(t * 4f * PI)).toFloat()
    PhysiologySimType.RENAL_FILTRATION -> {
        val auto = ((rate - 50f) / 90f).coerceIn(0f, 1f)
        0.2f + 0.45f * auto + 0.15f * sin(t * 4f * PI).toFloat()
    }
    PhysiologySimType.NEURAL_CONDUCTION -> {
        val depol = 1.15f * exp(-((t - 0.26f) / 0.045f).pow(2))
        val hyper = -0.45f * exp(-((t - 0.40f) / 0.07f).pow(2))
        depol + hyper - 0.2f
    }
    PhysiologySimType.MUSCLE_CONTRACTION -> {
        val fusion = ((rate - 5f) / 55f).coerceIn(0f, 1f)
        val ripple = (1f - fusion) * 0.32f * sin(t * 10f * PI).toFloat()
        0.15f + 0.65f * fusion + ripple
    }
}

private fun computeMetrics(type: PhysiologySimType, rate: Float): Pair<String, String> = when (type) {
    PhysiologySimType.CARDIAC_CYCLE -> {
        val co = (rate * 70f) / 1000f
        val sys = (108 + (rate - 60f) * 0.28f).toInt().coerceIn(95, 165)
        val dia = (70 + (rate - 60f) * 0.14f).toInt().coerceIn(60, 105)
        String.format("%.1f L/min", co) to "$sys/$dia mmHg"
    }
    PhysiologySimType.LUNG_VENTILATION -> {
        val mv = (rate * 500f) / 1000f
        val dp = if (rate > 20f) "−6 / +4 cmH₂O" else "−4 / +2 cmH₂O"
        String.format("%.1f L/min", mv) to dp
    }
    PhysiologySimType.DIGESTIVE_PERISTALSIS -> {
        String.format("%.1f cm/s", 1.2f + rate * 0.45f) to if (rate >= 4f) "Active Propulsion" else "Slow Mixing"
    }
    PhysiologySimType.RENAL_FILTRATION -> {
        val gfr = when {
            rate < 70f -> (60f + (rate - 50f) * 2.2f).toInt()
            rate > 125f -> (124f + (rate - 125f) * 0.8f).toInt()
            else -> (112f + (rate - 70f) * 0.2f).toInt()
        }
        val nfp = (gfr / 10f).toInt()
        "$gfr mL/min" to "~$nfp mmHg"
    }
    PhysiologySimType.NEURAL_CONDUCTION -> {
        "+35 mV" to if (rate > 70f) "Rapid Burst" else "Normal Firing"
    }
    PhysiologySimType.MUSCLE_CONTRACTION -> {
        val force = ((rate / 60f) * 100f).toInt().coerceIn(8, 100)
        val angle = (165 - force * 0.9f).toInt()
        "$force% MVC" to "${angle}° flexion"
    }
}
