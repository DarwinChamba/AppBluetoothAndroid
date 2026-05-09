package app.kotlin.appbluetooth.ui.viewmodel

import android.bluetooth.BluetoothDevice
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.kotlin.appbluetooth.BluetoothController
import app.kotlin.appbluetooth.util.BluetoothState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BluetoothViewModel : ViewModel() {
    val bluetoothController = BluetoothController()

    private val _listDevices = MutableStateFlow<List<BluetoothDevice>>(listOf())
    val listDivices: StateFlow<List<BluetoothDevice>> get() = _listDevices

    private val _connet = MutableStateFlow<BluetoothState>(BluetoothState.Idle)
    val connect: StateFlow<BluetoothState> get() = _connet

    init {
        obtenerDispositivos()
    }

    fun obtenerDispositivos() {
        _listDevices.value = bluetoothController.obtenerDispositivos()?.toList() ?: emptyList()

    }

    fun connectDevice(name: String) {
        viewModelScope.launch {
            bluetoothController.connect(name) {
                _connet.value = it
            }
        }

    }

    fun reset(){
        _connet.value = BluetoothState.Idle
    }
    fun sendData(message: String){
        bluetoothController.sendData(message)
    }
}