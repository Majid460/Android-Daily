package be.business

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import be.business.androidessentials.activities.HomeActivity
import be.business.androidessentials.broadcast.Actions
import be.business.androidessentials.broadcast.BroadCastReceiver
import be.business.ui.theme.AndroidPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidPracticeTheme {
                AppShell(
                    onOpenPracticeLab = { navigateToHome(this) }
                )
            }
        }
    }
}

fun navigateToHome(context: Context) {
    val intent = Intent(context, HomeActivity::class.java).apply {
        putExtra("Name", "Practice Lab")
    }
    context.startActivity(intent)
}

fun sendBroadCast(context: Context) {
    val intent = Intent(context, BroadCastReceiver::class.java).apply {
        action = Actions.CUSTOM_BROADCAST
        putExtra("data", "Custom event from the main app shell")
    }
    context.sendBroadcast(intent)
}
