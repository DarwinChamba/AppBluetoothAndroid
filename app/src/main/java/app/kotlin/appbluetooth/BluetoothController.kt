package app.kotlin.appbluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.system.Os.socket
import android.util.Log.e
import app.kotlin.appbluetooth.util.BluetoothState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.io.IOException
import java.util.UUID

class BluetoothController {
    val bluetoothAdapter = BluetoothAdapter.getDefaultAdapter()
    var socket: BluetoothSocket? = null

    @SuppressLint("MissingPermission")
    fun obtenerDispositivos(): Set<BluetoothDevice>? {
        return bluetoothAdapter?.bondedDevices
    }

    @SuppressLint("MissingPermission")
    suspend fun connect(name: String, bluetooth: (BluetoothState) -> Unit) {

        try {
            bluetooth(BluetoothState.Loding)
            val bluetothDevive = bluetoothAdapter?.bondedDevices?.firstOrNull {
                it.name == name
            } ?: run {
                bluetooth(BluetoothState.Error("Dispositivo no encontrado"))
                return
            }
            val uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
            socket?.close()
            socket = bluetothDevive.createRfcommSocketToServiceRecord(uuid)

            withContext(Dispatchers.IO) {
                withTimeout(10_000L) {
                    socket?.connect()
                }
            }

            bluetooth(BluetoothState.Success(bluetothDevive))
        } catch (e: TimeoutCancellationException) {
            socket = null
            bluetooth(BluetoothState.Error("Tiempo agotado. Verifica que el dispositivo esté encendido y cerca"))
        } catch (e: IOException) {
            socket = null
            val mensaje = when {
                e.message?.contains("Connection refused") == true -> "Dispositivo rechazó la conexión"
                e.message?.contains("Host is down") == true -> "Dispositivo apagado o fuera de rango"
                e.message?.contains("read failed") == true -> "El dispositivo no responde"
                else -> "Error de conexión: ${e.message}"
            }
            bluetooth(BluetoothState.Error(mensaje))
        } catch (e: SecurityException) {
            bluetooth(BluetoothState.Error("Permiso Bluetooth denegado"))
        }
    }

    fun sendData(message: String) {
        try {
            socket?.outputStream?.write((message + "\n").toByteArray())
            socket?.outputStream?.flush()
        } catch (e: Exception) {
            socket = null
            e.printStackTrace()
            println(e.message.toString())
        }
    }
}
