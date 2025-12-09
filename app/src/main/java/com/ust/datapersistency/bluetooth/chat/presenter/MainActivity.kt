package com.ust.datapersistency.bluetooth.chat.presenter

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ust.datapersistency.bluetooth.chat.presenter.component.DeviceScreen
import com.ust.datapersistency.ui.theme.BleChatTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import java.math.BigInteger
import kotlin.coroutines.CoroutineContext

class MainActivity : ComponentActivity() {


    private val bluetoothManager by lazy {
        application.getSystemService(BluetoothManager::class.java)
    }

    private val bleAdapter by lazy {
        bluetoothManager?.adapter
    }

    private val isBleEnabled : Boolean
        get() = bleAdapter?.isEnabled == true

    val sampleTextViewModel: SampleTextViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val enableBleLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){}
        val permissionLauncher = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { perm ->
            val canEnableBle =
                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S){
                perm[android.Manifest.permission.BLUETOOTH_CONNECT] == true
                } else true
            if(canEnableBle && !isBleEnabled){
                enableBleLauncher.launch(Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE))
            }

        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S){
            permissionLauncher.launch(
                arrayOf(
                    android.Manifest.permission.BLUETOOTH_SCAN,
                    android.Manifest.permission.BLUETOOTH_CONNECT,
            )
            )
        }

        enableEdgeToEdge()
        /*setContent {
            BleChatTheme {
               val viewModel : BluetoothDeviceViewModel by viewModels()
               val state by viewModel.state.collectAsState(BluetoothUiState())
               Surface(color = MaterialTheme.colorScheme.background) {
                   DeviceScreen(state = state,
                       onStratScan = viewModel::startDiscovery,
                       onStopScan = viewModel::stopDiscovery)
               }

           }
        }*/

        setContent {
            CoroutineScope(lifecycle as CoroutineContext).launch {
                SampleExampleOutput()
            }
        }
    }

    private suspend fun SampleExampleOutput() {

        fun fibonacci(): Flow<BigInteger> = flow {
            var x = BigInteger.ZERO
            var y = BigInteger.ONE
            while (true) {
                emit(x)
                x = y.also {
                    y += x
                }
            }
        }
        fibonacci().take(100).collect { println(it) }
    }
}

@Composable
fun SampleText(textValue: String, viewModel: SampleTextViewModel, ) {
    Column(modifier = Modifier.padding(start = 16.dp, top = 40.dp, )) {
       // var textValue by rememberSaveable { mutableStateOf("") }
        Text(
            text = "Text entered is $textValue !",
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 20.dp)
        )
        TextField(value = textValue,
            onValueChange = { viewModel.updateText(newText = it  ) },
            label = { Text(text = "TextValue") },
            modifier = Modifier.padding(10.dp)
        )
    }
}

class SampleTextViewModel: ViewModel(){
    private val  _textValue = MutableLiveData<String>("")
    val textValue: LiveData<String> = _textValue

    fun updateText(newText: String){
        _textValue.value = newText
    }
}

@Composable
fun SampleTextView(viewModel: SampleTextViewModel){
    val textValue by viewModel.textValue.observeAsState("")
    SampleText(textValue, viewModel)

}


class Person(val firstName: String = "Roopa", val lastName: String = "Bai", var age:Int){
    var nickName: String? = null
    var nickNameFisrtname: String? = null
    var nickNameLastName: String? = null
    constructor() : this("","",0){
        print("secondary constructor")
    }
    init {
        print("primary constructor")
        check(age >= 1)
            this.age = age
    }
}

/**
 * beofore Kotlin Coroutines which technique was most robust
 * to achive parralle execution.
* use runBlocking and launch permutation and all the other combination o
 *
 *
 * 3. Parallel Launch: Task 1 and Task 2 are launched one after the other without waiting. mean?
 * wait and yield 
 * */