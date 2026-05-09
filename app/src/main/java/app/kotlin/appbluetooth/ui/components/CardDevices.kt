package app.kotlin.appbluetooth.ui.components

import android.R.attr.onClick
import android.bluetooth.BluetoothDevice
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import app.kotlin.appbluetooth.util.BluetoothState


@Composable
fun CardDevices(bluetooth: BluetoothDevice,selected:()->Unit){
    Card(
        modifier = Modifier.fillMaxWidth().padding(20.dp).clickable{selected()},
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
            Text(bluetooth.name)
            Text(bluetooth.address)
        }
    }
}

@Composable
fun CurrentDevice(bluetooth: BluetoothDevice?,mostrar:()->Unit,ocultar:()->Unit){
    Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
        if(bluetooth != null){
            Card(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                    Text(bluetooth.name)
                    Text(bluetooth.address)
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)
        ) {
            Button(onClick = mostrar,
                modifier = Modifier.padding(6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = Color.White
                )
                ) {
                Text("Mostrar Lista", fontWeight = FontWeight.SemiBold)
            }

            OutlinedButton(onClick = ocultar,
                modifier = Modifier.padding(6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface,

                )
            ) {
                Text("Ocultar Lista", fontWeight = FontWeight.SemiBold)
            }
        }
    }

}

@Composable
fun DialogInfo(bluetooth: BluetoothState,reset:()->Unit){
    if(bluetooth is BluetoothState.Idle) return
    Dialog (onDismissRequest = {
        if(bluetooth !is BluetoothState.Loding) reset()
    } ){
        Surface(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when(val data=bluetooth){
                    is BluetoothState.Error -> {
                        Text("Error")
                        Text(data.message)
                        Button(onClick = reset,
                            modifier = Modifier.padding(6.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error,
                                contentColor = Color.White
                            )
                        ) {
                            Text("Aceptar", fontWeight = FontWeight.SemiBold)
                        }
                    }
                    BluetoothState.Idle -> {}
                    BluetoothState.Loding -> {
                        CircularProgressIndicator(color = Color.Blue)
                        Text("Connectando")
                        Text("Espere por favor...")
                    }
                    is BluetoothState.Success -> {
                        Text("Connectado")
                        Button(onClick = reset,
                            modifier = Modifier.padding(6.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error,
                                contentColor = Color.White
                            )
                        ) {
                            Text("Aceptar", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}