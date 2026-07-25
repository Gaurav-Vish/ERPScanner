package com.erp.scanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.erp.scanner.data.BatteryCore

@Composable
fun DetailScreen(core: BatteryCore, onScanAnother: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Serial: ${core.serialNumber}")
        Text(text = "Type: ${core.type}")
        Text(text = "Location: ${core.currentLocation} / ${core.sublocation}")
        Text(text = "Status: ${core.status}")
        Button(onClick = onScanAnother, modifier = Modifier.padding(top = 24.dp)) {
            Text("Scan Another")
        }
    }
}

@Composable
fun NotFoundScreen(serial: String, onScanAnother: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "No record found for \"$serial\"")
        Button(onClick = onScanAnother, modifier = Modifier.padding(top = 24.dp)) {
            Text("Scan Another")
        }
    }
}
