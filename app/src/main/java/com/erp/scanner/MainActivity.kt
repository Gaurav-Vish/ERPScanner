package com.erp.scanner

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.erp.scanner.data.HardcodedCoreRepository
import com.erp.scanner.ui.DetailScreen
import com.erp.scanner.ui.NotFoundScreen
import com.erp.scanner.ui.ScannerScreen
import com.erp.scanner.viewmodel.ScanUiState
import com.erp.scanner.viewmodel.ScannerViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    AppRoot()
                }
            }
        }
    }
}

@Composable
private fun AppRoot() {
    var hasCameraPermission by remember {
        mutableStateOf(false)
    }

    val context = androidx.compose.ui.platform.LocalContext.current
    hasCameraPermission = ContextCompat.checkSelfPermission(
        context, Manifest.permission.CAMERA
    ) == PackageManager.PERMISSION_GRANTED

    val permissionLauncher = androidx.compose.runtime.remember { mutableStateOf(false) }
    val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    if (!hasCameraPermission) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Camera permission is needed to scan barcodes.")
            Button(
                onClick = { launcher.launch(Manifest.permission.CAMERA) },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("Grant Camera Permission")
            }
        }
        return
    }

    // Repository is hardcoded today; this is the single line that changes
    // when swapping in a real Retrofit + MSAL-backed implementation.
    val repository = remember { HardcodedCoreRepository() }
    val viewModel: ScannerViewModel = viewModel(factory = ScannerViewModelFactory(repository))

    val state by viewModel.uiState.collectAsState()

    when (val current = state) {
        is ScanUiState.Scanning -> ScannerScreen(onScanned = viewModel::onBarcodeScanned)
        is ScanUiState.Loading -> Text("Looking up...", modifier = Modifier.padding(24.dp))
        is ScanUiState.Found -> DetailScreen(core = current.core, onScanAnother = viewModel::resetToScanning)
        is ScanUiState.NotFound -> NotFoundScreen(serial = current.serial, onScanAnother = viewModel::resetToScanning)
    }
}
