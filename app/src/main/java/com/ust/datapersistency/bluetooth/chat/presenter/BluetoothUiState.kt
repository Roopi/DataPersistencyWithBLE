package com.ust.datapersistency.bluetooth.chat.presenter

import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDevice

data class BluetoothUiState (val pairedDevices: List<BluetoothDevice> = emptyList(),
                              val scannedDevices: List<BluetoothDevice> = emptyList()) {
}