package com.ust.datapersistency.bluetooth.chat.data

import android.Manifest
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDevice
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDeviceController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BluetoothDeviceControllerImpl : BluetoothDeviceController {

    private var _pairedDevice = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    override val pairedDevice: StateFlow<List<BluetoothDevice>>
        get() = _pairedDevice.asStateFlow()
    private var _scannedDevice = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    override val scannedDevice: StateFlow<List<BluetoothDevice>>
        get() = _scannedDevice.asStateFlow<List<BluetoothDevice>>()


    init {
        updatePairedDevice()
    }

    private fun updatePairedDevice() {
        TODO("Not yet implemented")
    }

    override fun startDiscovery() {
        _pairedDevice.value = emptyList()
        _scannedDevice.value = emptyList()

        if(!hasPermission(Manifest.permission.BLUETOOTH_SCAN)){
            return
        }

    }
    override fun stopDiscovery() {
        TODO("Not yet implemented")
    }

    override fun update() {
        TODO("Not yet implemented")
    }

    override fun release() {
        TODO("Not yet implemented")
    }
}