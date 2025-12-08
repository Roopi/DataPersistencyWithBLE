package com.ust.datapersistency.bluetooth.chat.presenter.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ust.datapersistency.bluetooth.chat.domain.BluetoothDevice
import com.ust.datapersistency.bluetooth.chat.presenter.BluetoothUiState

@Composable
fun DeviceScreen(state: BluetoothUiState,
                 onStratScan : () -> Unit,
                 onStopScan : () -> Unit) {

    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        ) {
        BluetoothDeviceList(
            paredDevices = state.pairedDevices,
            scannedDevices = state.scannedDevices,
            onclick =  {},
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround) {
            Button(onClick = onStratScan) {
                Text(text = "Start Scan")
            }
            Button(onClick = onStopScan) {
                Text(text = "Stop Scan")
            }
        }
    }

}

@Composable
fun BluetoothDeviceList( paredDevices : List<BluetoothDevice> ,
                         scannedDevices : List<BluetoothDevice>,
                         onclick : (BluetoothDevice) -> Unit,
                         modifier : Modifier = Modifier
){
    LazyColumn(modifier = modifier) {
        item {
            Text(text="Paired Devices",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }
        items (paredDevices) { it ->
            Text(
                text = it.deviceName ?: "No name",
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp)
                    .clickable(onClick = { onclick(it) }),

                )
        }

            item { Text(text = "Scanned Devices",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,)
            }
        items(scannedDevices) { it ->
            Text(
                text = it.deviceName ?: "No name",
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp)
                    .clickable(onClick = { onclick(it) }),

                )

        }

    }

}