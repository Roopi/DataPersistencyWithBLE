package com.ust.datapersistency.bluetooth.chat.data


import android.bluetooth.BluetoothDevice
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDeviceDomain

fun BluetoothDevice.toBluetoothDeviceDomain() : BluetoothDeviceDomain {
    return BluetoothDeviceDomain(
        deviceName = name,
        deviceID = address
    )
}