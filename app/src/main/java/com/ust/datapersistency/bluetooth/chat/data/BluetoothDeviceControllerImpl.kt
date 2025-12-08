package com.ust.datapersistency.bluetooth.chat.data

import android.Manifest
import android.bluetooth.BluetoothAdapter

import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.content.IntentFilter
import android.content.pm.PackageManager
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDevice
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDeviceController
import com.ust.datapersistency.bluetooth.chat.domain.ConnectionResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.UUID
import kotlin.apply

class BluetoothDeviceControllerImpl(
    private val context: Context
) : BluetoothDeviceController {

    private val bluetoothManager : BluetoothManager by lazy {
        context.getSystemService(BluetoothManager::class.java)
    }

    private val bluetoothAdapter : BluetoothAdapter by lazy {
        bluetoothManager.adapter
    }

    private var _pairedDevice = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    override val pairedDevice: StateFlow<List<BluetoothDevice>>
        get() = _pairedDevice.asStateFlow()
    private var _scannedDevice = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    override val scannedDevice: StateFlow<List<BluetoothDevice>>
        get() = _scannedDevice.asStateFlow<List<BluetoothDevice>>()


    private var _connectedDevice = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    override val conneteDecice: StateFlow<List<BluetoothDevice>>
        get() = _connectedDevice.asStateFlow()

    private val _error = MutableSharedFlow<String>()
    val error: SharedFlow<String>
        get() = _error.asSharedFlow()

    private val _isConnected = MutableStateFlow<Boolean>(false)
    override val isConnected: StateFlow<Boolean>
        get() = _isConnected.asStateFlow()


    private var currentServerSocket : BluetoothServerSocket? = null
    private var currentClientSocket : BluetoothSocket? = null

    private val bluetoothDeviceFoundReceiver = BluetoothDeviceFoundReceiver{ device ->
        _scannedDevice.update { devices ->
            val newdevice = device.toBluetoothDeviceDomain()
            if (newdevice in devices) devices else devices + newdevice
        }
    }

    val bleStateChangeReceiver = BleStateChangeReceiver { isStateChanged, device ->
        if(bluetoothAdapter?.bondedDevices?.contains(device) == true){
            _isConnected.update {
                isStateChanged
            }
        } else{
            CoroutineScope(Dispatchers.IO).launch{
                _error.emit("Device not found")
            }
        }
    }

    init {
        updatePairedDevice()
        context.registerReceiver(bleStateChangeReceiver, IntentFilter().apply {
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
            addAction(android.bluetooth.BluetoothDevice.ACTION_ACL_CONNECTED)
            addAction(android.bluetooth.BluetoothDevice.ACTION_ACL_DISCONNECTED)
        })
    }

    private fun updatePairedDevice() {
        if (!hasPermission(Manifest.permission.BLUETOOTH_CONNECT)){
            return
        }
        bluetoothAdapter
            ?.bondedDevices
            ?.map { btDevices -> btDevices.toBluetoothDeviceDomain() }
            ?.also { devices ->
                _pairedDevice.update { devices }
            }
    }

    override fun startDiscovery() {

        if(!hasPermission(Manifest.permission.BLUETOOTH_SCAN)){
            return
        }

        context.registerReceiver(
             bluetoothDeviceFoundReceiver
            , IntentFilter(android.bluetooth.BluetoothDevice.ACTION_FOUND)
        )

        updatePairedDevice()
        bluetoothAdapter?.startDiscovery()
    }
    override fun stopDiscovery() {
        if(!hasPermission(Manifest.permission.BLUETOOTH_SCAN)){
            return
        }
        bluetoothAdapter?.cancelDiscovery()
    }

    override fun connect(device: BluetoothDevice) : Flow<ConnectionResult>{
        return flow {
            if (!hasPermission(Manifest.permission.BLUETOOTH_CONNECT)){
                throw SecurityException("No Bluetooth Connect permission")
            }

        }

    }

    override fun update() {
        if (!hasPermission(Manifest.permission.BLUETOOTH_CONNECT)){
            return
        }
        bluetoothAdapter
            ?.bondedDevices
            ?.map { btDevices -> btDevices.toBluetoothDeviceDomain() }
            ?.also { devices ->
            _pairedDevice.update { devices }
        }

    }
    override fun startBluetoothServer() : Flow<ConnectionResult> {
        return flow {
            if (!hasPermission("android.permission.BLUETOOTH_CONNECT")) {
                throw SecurityException("No Bluetooth Connect permission")
            }
            currentServerSocket = bluetoothAdapter?.listenUsingRfcommWithServiceRecord(
                "chat_service",
                UUID.fromString(SERVICE_UUID)
            )
            var shouldLoop = true
            while (shouldLoop) {
                val socket = try {
                    currentServerSocket?.accept()
                } catch (e: IOException) {
                    shouldLoop = false
                    null
                }
                emit(ConnectionResult.ConnectionEstablished)
                currentClientSocket?.let {
                    currentClientSocket = it
                    currentClientSocket?.close()
                }
            }
        }.onCompletion {
            closeConnection()
        }.flowOn(Dispatchers.IO)
    }

    override fun release() {
        context.unregisterReceiver(bluetoothDeviceFoundReceiver)
        context.unregisterReceiver(bleStateChangeReceiver)
        closeConnection()
    }

    fun closeConnection(){

    }

    private fun hasPermission(permission : String) : Boolean {
        return (context.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED)
    }

    companion object DeviceServiceUUID{
        const val SERVICE_UUID = "27b7d1da-08c7-4505-a6d1-2459987e5e2d"
    }
}