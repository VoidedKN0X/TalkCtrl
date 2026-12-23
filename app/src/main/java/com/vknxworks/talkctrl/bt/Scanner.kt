package com.vknxworks.talkctrl.bt

import android.annotation.SuppressLint
import android.bluetooth.BluetoothManager
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.os.SystemClock
import com.vknxworks.talkctrl.BuildConfig
import com.vknxworks.talkctrl.protocol.Caip
import java.io.File
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FoundUnit(val address: String, val name: String?, val paired: Boolean, val cardo: Boolean, val rssi: Int?)

/**
 * Finds units: phones paired with a Cardo unit already know it (the address prefix tells it's Cardo), and a
 * BLE scan (BLUETOOTH_SCAN with neverForLocation, no location) adds units nearby.
 */
@SuppressLint("MissingPermission") // Called only after BLUETOOTH_SCAN / BLUETOOTH_CONNECT were granted; SecurityException is caught.
class Scanner(private val context: Context) {
    private val adapter = context.getSystemService(BluetoothManager::class.java)?.adapter
    private val _found = MutableStateFlow<List<FoundUnit>>(emptyList())
    val found: StateFlow<List<FoundUnit>> = _found.asStateFlow()
    private val _scanning = MutableStateFlow(false)
    val scanning: StateFlow<Boolean> = _scanning.asStateFlow()

    val bluetoothOn get() = pretend || adapter?.isEnabled == true

    /**
     * For tests, never in a release: no Bluetooth is used at all. The search only writes down when it starts and
     * stops (cache/search.txt) and finds one made-up unit.
     */
    var pretend = false
        set(value) {
            field = value && BuildConfig.BUILD_TYPE != "release"
        }

    private fun say(what: String) {
        if (BuildConfig.BUILD_TYPE != "release") File(context.cacheDir, "search.txt").appendText("$what ${SystemClock.elapsedRealtime()}\n")
    }

    private val callback = object : ScanCallback() {
        override fun onScanResult(callbackType: Int, result: ScanResult) = add(result)
        override fun onBatchScanResults(results: MutableList<ScanResult>) = results.forEach { add(it) }
        override fun onScanFailed(errorCode: Int) {
            _scanning.value = false
        }
    }

    private fun add(r: ScanResult) {
        val address = r.device.address ?: return
        val name = try {
            r.scanRecord?.deviceName ?: r.device.name
        } catch (_: SecurityException) {
            null
        }
        val uuids = r.scanRecord?.serviceUuids.orEmpty().map { it.uuid }
        val cardo = Caip.isCardoAddress(address) || Caip.SERVICE in uuids || Caip.SERVICE_BLE_ONLY in uuids
        if (name == null && !cardo) return
        _found.update { list ->
            val old = list.firstOrNull { it.address == address }
            val item = FoundUnit(address, name ?: old?.name, old?.paired ?: false, cardo || old?.cardo == true, r.rssi)
            (list.filterNot { it.address == address } + item).sorted()
        }
    }

    private fun List<FoundUnit>.sorted() = sortedWith(compareByDescending<FoundUnit> { it.cardo }.thenByDescending { it.paired }.thenBy { it.name ?: "~" })

    fun start() {
        if (pretend) {
            _found.value = listOf(FoundUnit("00:00:5E:00:53:01", "Example unit", paired = false, cardo = true, rssi = -60))
            _scanning.value = true
            say("started")
            return
        }
        val paired = try {
            adapter?.bondedDevices.orEmpty().map {
                FoundUnit(it.address, it.name, paired = true, cardo = Caip.isCardoAddress(it.address), rssi = null)
            }
        } catch (_: SecurityException) {
            emptyList()
        }
        _found.value = paired.sorted()
        val scanner = adapter?.bluetoothLeScanner ?: return
        try {
            scanner.startScan(null, ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build(), callback)
            _scanning.value = true
        } catch (_: SecurityException) {
        } catch (_: IllegalStateException) {
        }
    }

    fun stop() {
        if (pretend) {
            _scanning.value = false
            say("stopped")
            return
        }
        try {
            adapter?.bluetoothLeScanner?.stopScan(callback)
        } catch (_: SecurityException) {
        } catch (_: IllegalStateException) {
        }
        _scanning.value = false
    }
}
