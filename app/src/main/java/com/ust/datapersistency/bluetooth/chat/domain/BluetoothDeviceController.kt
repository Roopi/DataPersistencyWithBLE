package com.ust.datapersistency.bluetooth.chat.domain


import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface BluetoothDeviceController {
    val pairedDevice : StateFlow<List<BluetoothDevice>>
    val scannedDevice : StateFlow<List<BluetoothDevice>>

    val conneteDecice: StateFlow<List<BluetoothDevice>>

    fun startDiscovery()
    fun stopDiscovery()

    fun connect(device: BluetoothDevice): Flow<ConnectionResult>

    fun update()
    fun release()
    val isConnected: StateFlow<Boolean>
        get()

    fun startBluetoothServer() : Flow<ConnectionResult>
}