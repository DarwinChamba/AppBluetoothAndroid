package app.kotlin.appbluetooth.ui.screen

import android.bluetooth.BluetoothDevice
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import app.kotlin.appbluetooth.ui.components.CardDevices
import app.kotlin.appbluetooth.ui.components.CurrentDevice
import app.kotlin.appbluetooth.ui.components.DialogInfo
import app.kotlin.appbluetooth.ui.viewmodel.BluetoothViewModel
import app.kotlin.appbluetooth.util.BluetoothState

@Composable
fun App(bluetoothViewModel: BluetoothViewModel = viewModel()){

    val list by bluetoothViewModel.listDivices.collectAsState()
    var currentDevice by rememberSaveable { mutableStateOf<BluetoothDevice?>(null) }
    var showList by rememberSaveable {mutableStateOf(false) }
    val connect by bluetoothViewModel.connect.collectAsState()

    (connect as? BluetoothState.Success)?.data?.let {
        currentDevice = it
    }


  DialogInfo(connect) { bluetoothViewModel.reset()}
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(vertical = 40.dp)) {

        CurrentDevice(currentDevice, mostrar = {showList = true}, ocultar = {showList =false})


        if(showList){
            LazyColumn {
                items(list){
                    CardDevices(it){
                        bluetoothViewModel.connectDevice(it.name)
                        showList = false
                    }
                }
            }
        }

    if(currentDevice != null){
        Row(modifier = Modifier.fillMaxWidth().padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)) {
            Button(onClick = {bluetoothViewModel.sendData("1")},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )
            ) {
                Text("Encender Led")

            }
            Button(onClick = {bluetoothViewModel.sendData("0")},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Apagar Led")

            }
        }
    }

    }

}