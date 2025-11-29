package com.ust.datapersistency

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainActivity : AppCompatActivity() {

    val sampleTextViewModel: SampleTextViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val person= Person()
            val person1= Person(firstName = "Divya",age =2)
            val person2= Person(firstName = "Divya", lastName = "shetty",2)
            val person3= Person()
            SampleTextView(sampleTextViewModel)
        }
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

    init {
        print("primary constructor")
        check(age >= 1)
            nickNameFisrtname  = firstName
    }
    constructor() : this("","",2){
        print("secondary constructor")
    }
}