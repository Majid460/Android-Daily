package be.business.androidessentials.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import be.business.androidessentials.broadcast.Actions.BATTERY_LOW
import be.business.androidessentials.broadcast.Actions.CUSTOM_BROADCAST

/**
 * Manifest-declared receiver used to demonstrate system and app broadcasts.
 *
 * Notes:
 * - `BATTERY_LOW` is a system broadcast delivered by Android.
 * - `CUSTOM_BROADCAST` is a custom action sent explicitly from this app.
 * - Logging is used instead of `println` because receivers are easiest to
 *   verify through Logcat.
 */
class BroadCastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        Log.d("BroadCastReceiver", "Received action=${intent?.action}")
        when (intent?.action) {
            BATTERY_LOW -> {
                Log.d("BroadCastReceiver", "Battery is low")
            }

            CUSTOM_BROADCAST -> {
                val data = intent.getStringExtra("data")
                Log.d("BroadCastReceiver", "Action=${intent.action}, Data=$data")
            }
        }
    }
}

object Actions {
    const val BATTERY_LOW = "android.intent.action.BATTERY_LOW"
    const val CUSTOM_BROADCAST = "be.business.ACTION_CUSTOM_BROADCAST"
}
