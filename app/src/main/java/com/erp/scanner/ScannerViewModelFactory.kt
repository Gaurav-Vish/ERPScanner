package com.erp.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.erp.scanner.data.CoreRepository
import com.erp.scanner.viewmodel.ScannerViewModel

class ScannerViewModelFactory(
    private val repository: CoreRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ScannerViewModel(repository) as T
    }
}
