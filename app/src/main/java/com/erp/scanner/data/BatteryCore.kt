package com.erp.scanner.data

/**
 * Mirrors the shape you'd expect back from the ERP system's
 * "look up battery core / pallet by serial number" endpoint.
 */
data class BatteryCore(
    val serialNumber: String,
    val type: String,
    val currentLocation: String,
    val sublocation: String,
    val status: String
)
