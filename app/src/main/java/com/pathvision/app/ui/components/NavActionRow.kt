package com.pathvision.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NavActionRow(
    onRecalculateClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = onRecalculateClick,
            modifier = Modifier.weight(1f)
        ) {
            Text("Recalculate")
        }
        OutlinedButton(
            onClick = onProfileClick,
            modifier = Modifier.weight(1f)
        ) {
            Text("Profile")
        }
    }
}