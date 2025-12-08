package com.ust.datapersistency.bluetooth.chat.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDeviceController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class BluetoothDeviceViewModel
@Inject constructor(private val bluetoothDeviceController: BluetoothDeviceController): ViewModel() {

    private var _state = MutableStateFlow(BluetoothUiState())
    val state = combine(
        bluetoothDeviceController.scannedDevice,
        bluetoothDeviceController.pairedDevice,
        _state
    ){
        scannedDevices, pairedDevices, state ->
        state.copy(scannedDevices, pairedDevices)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), _state.value)





    fun startDiscovery(){
        bluetoothDeviceController.startDiscovery()
    }

    fun stopDiscovery(){
        bluetoothDeviceController.stopDiscovery()
    }
}