package com.erp.scanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erp.scanner.data.BatteryCore
import com.erp.scanner.data.CoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface ScanUiState {
    data object Scanning : ScanUiState
    data object Loading : ScanUiState
    data class Found(val core: BatteryCore) : ScanUiState
    data class NotFound(val serial: String) : ScanUiState
}

class ScannerViewModel(
    private val repository: CoreRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ScanUiState>(ScanUiState.Scanning)
    val uiState: StateFlow<ScanUiState> = _uiState

    private var lastHandled: String? = null

    fun onBarcodeScanned(serial: String) {
        // Debounce repeat detections of the same code from consecutive camera frames
        if (serial == lastHandled) return
        lastHandled = serial

        _uiState.value = ScanUiState.Loading
        viewModelScope.launch {
            val result = repository.lookup(serial)
            _uiState.value = if (result != null) {
                ScanUiState.Found(result)
            } else {
                ScanUiState.NotFound(serial)
            }
        }
    }

    fun resetToScanning() {
        lastHandled = null
        _uiState.value = ScanUiState.Scanning
    }
}
