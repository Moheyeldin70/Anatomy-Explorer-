package com.example.ui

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AnatomyCatalog
import com.example.model.AnatomyStructure
import com.example.viewmodel.AnatomyUiState
import com.example.viewmodel.AnatomyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompareSheet(
    state: AnatomyUiState,
    viewModel: AnatomyViewModel,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val structA = state.selectedStructure ?: AnatomyCatalog.allStructures.first()
    val structB = state.compareStructureB?.takeIf { it.id != structA.id }
        ?: AnatomyCatalog.allStructures.first { it.id != structA.id }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.CompareArrows, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Side-by-Side Anatomy Comparison",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "Pick second structure to compare against ${structA.name.english}:",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
            ) {
                AnatomyCatalog.allStructures.filter { it.id != structA.id }.take(18).forEach { candidate ->
                    FilterChip(
                        selected = candidate.id == structB.id,
                        onClick = { viewModel.setCompareStructureB(candidate.id) },
                        label = { Text(candidate.name.english) }
                    )
                }
            }

            // Header columns
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CompareHeaderBox(structA, Modifier.weight(1f))
                CompareHeaderBox(structB, Modifier.weight(1f))
            }

            CompareRow("Arabic", structA.name.arabic, structB.name.arabic)
            CompareRow("System", structA.system.id.replaceFirstChar { it.uppercase() }, structB.system.id.replaceFirstChar { it.uppercase() })
            CompareRow("Region", structA.region.id.replace('_', ' '), structB.region.id.replace('_', ' '))
            CompareRow("Location", structA.location.ifBlank { "—" }, structB.location.ifBlank { "—" })
            CompareRow("Blood Supply", structA.bloodSupply.ifBlank { "—" }, structB.bloodSupply.ifBlank { "—" })
            CompareRow("Innervation", structA.nerveSupply.ifBlank { "—" }, structB.nerveSupply.ifBlank { "—" })
            CompareRow("Clinical Note", structA.clinicalFact, structB.clinicalFact)

            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = { viewModel.askAiCompare(structA, structB) },
                modifier = Modifier.fillMaxWidth().testTag("compare_ask_ai_button")
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ask AI Tutor 2.0 to Compare")
            }
        }
    }
}

@Composable
private fun CompareHeaderBox(s: AnatomyStructure, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = s.name.english,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = s.name.latin,
                style = MaterialTheme.typography.labelSmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun CompareRow(label: String, left: String, right: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(left, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
            Text(right, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
        }
    }
}
