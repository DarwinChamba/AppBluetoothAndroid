package app.kotlin.appbluetooth.util

import android.bluetooth.BluetoothDevice

sealed class BluetoothState {
    object Idle: BluetoothState()
    object Loding: BluetoothState()
    data class Success(val data: BluetoothDevice): BluetoothState()
    data class Error(val message: String): BluetoothState()
}