package com.ust.datapersistency.bluetooth.chat.data

import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build


class BleStateChangeReceiver (
    private val onBleStateChanged: (isBleStateChanged: Boolean, BluetoothDevice) -> Unit
) : BroadcastReceiver(){
    override fun onReceive(context: Context?, intent: Intent?) {

        val device = if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            intent?.getParcelableExtra(
                BluetoothDevice.EXTRA_DEVICE,
                BluetoothDevice::class.java
            )
        } else {
            intent?.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
        }
        when (intent?.action) {
            BluetoothDevice.ACTION_ACL_CONNECTED -> {
                onBleStateChanged(true, device?:return)
            }
            BluetoothDevice.ACTION_ACL_DISCONNECTED -> {
                onBleStateChanged(false, device!!)
            }
            BluetoothDevice.ACTION_ACL_DISCONNECT_REQUESTED -> {
                onBleStateChanged(false, device?:return)
            }
            else -> {}
        }
    }
}