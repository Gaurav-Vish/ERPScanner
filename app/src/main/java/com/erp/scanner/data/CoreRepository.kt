package com.erp.scanner.data

/**
 * Abstraction over "however we get a BatteryCore for a serial number."
 *
 * Today: HardcodedCoreRepository, no network, no auth, zero cost.
 * Later: RemoteCoreRepository backed by Retrofit, calling the real
 * ERP API endpoint, with an MSAL bearer token attached by an
 * OkHttp interceptor. The ViewModel and UI never need to change.
 */
interface CoreRepository {
    suspend fun lookup(serialNumber: String): BatteryCore?
}

class HardcodedCoreRepository : CoreRepository {

    private val fakeInventory = mapOf(
        "BC-10234" to BatteryCore(
            serialNumber = "BC-10234",
            type = "Battery Core",
            currentLocation = "Warehouse A",
            sublocation = "Bin 14",
            status = "In Stock"
        ),
        "PLT-88291" to BatteryCore(
            serialNumber = "PLT-88291",
            type = "Pallet",
            currentLocation = "Warehouse B",
            sublocation = "Dock 3",
            status = "Pending Receiving"
        ),
        "BC-55501" to BatteryCore(
            serialNumber = "BC-55501",
            type = "Battery Core",
            currentLocation = "Warehouse A",
            sublocation = "Bin 02",
            status = "Reserved for Transfer"
        )
    )

    override suspend fun lookup(serialNumber: String): BatteryCore? {
        return fakeInventory[serialNumber.trim().uppercase()]
    }
}

/*
 * Sketch of the real version — not built yet, shown here to demonstrate
 * the intended seam. Would live in its own file once the ERP API and
 * MSAL token acquisition are wired up:
 *
 * class RemoteCoreRepository(private val api: ErpApiService) : CoreRepository {
 *     override suspend fun lookup(serialNumber: String): BatteryCore? {
 *         return api.getCoreBySerial(serialNumber)
 *     }
 * }
 *
 * interface ErpApiService {
 *     @GET("cores/{serial}")
 *     suspend fun getCoreBySerial(@Path("serial") serial: String): BatteryCore
 * }
 */
