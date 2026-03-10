package be.business.androidessentials.services

import android.app.Service
import android.content.Intent
import android.os.BatteryManager
import android.os.Handler
import android.os.IBinder
import be.business.androidessentials.broadcast.Actions.CUSTOM_BROADCAST
import be.business.androidessentials.broadcast.BroadCastReceiver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Polls the battery level and exposes it as a `StateFlow`.
 *
 * The service demonstrates two concepts:
 * - owning a long-lived coroutine scope inside a `Service`
 * - pushing values to the rest of the app through `BatteryRepository`
 *
 * When the level falls below 20%, the service sends an explicit custom
 * broadcast so the receiver example can observe the event reliably.
 */
class BatteryService : Service() {
    private lateinit var handler: Handler
    private val checkInterval = 5000L
    private var isRunning = false
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        super.onCreate()
        handler = Handler(mainLooper)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        isRunning = true
        startCheckingBattery()
        return START_STICKY
    }

    private fun startCheckingBattery() {
        serviceScope.launch {
            while (isRunning) {
                val bm = getSystemService(BATTERY_SERVICE) as BatteryManager
                val batteryLevel = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)

                BatteryRepository.updateBatteryLevel(batteryLevel)

                if (batteryLevel <= 20) {
                    val alertIntent = Intent(this@BatteryService, BroadCastReceiver::class.java).apply {
                        action = CUSTOM_BROADCAST
                        putExtra("data", "Battery low: $batteryLevel%")
                    }
                    sendBroadcast(alertIntent)
                }

                delay(checkInterval)
            }
        }

    }

    override fun onDestroy() {
        isRunning = false
        handler.removeCallbacksAndMessages(null)
        serviceScope.cancel()
        super.onDestroy()
    }
}

/**
 * Shared in-memory state for the battery examples.
 */
object BatteryRepository {
    private val _batteryLevel = MutableStateFlow(-1)
    val batteryLevel = _batteryLevel.asStateFlow()

    fun updateBatteryLevel(level: Int) {
        _batteryLevel.value = level
    }
}
