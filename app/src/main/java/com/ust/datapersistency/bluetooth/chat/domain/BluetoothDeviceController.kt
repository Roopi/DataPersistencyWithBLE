package com.ust.datapersistency.bluetooth.chat.domain

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

interface BluetoothDeviceController {
    val pairedDevice : StateFlow<List<BluetoothDevice>>
    val scannedDevice : StateFlow<List<BluetoothDevice>>

    fun startDiscovery()
    fun stopDiscovery()

    fun update()
    fun release()
}