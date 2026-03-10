package be.business.androidessentials.intents

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

/**
 * Intent examples.
 *
 * Intents are Android's message objects for starting activities, services, and
 * broadcast receivers or for asking the system to perform an action.
 *
 * Two common categories:
 * - explicit intent: names the exact component in your app
 * - implicit intent: describes an action and lets Android resolve a handler
 */
class NewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
}

class PreviousActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    /**
     * Explicit intent example.
     *
     * Use this when navigation stays inside your app and you know the target
     * component at compile time.
     */
    fun explicitIntent() {
        val intent = Intent(this, NewActivity::class.java).apply {
            putExtra("source", "PreviousActivity")
        }
        startActivity(intent)
    }

    /**
     * Implicit intent example.
     *
     * Here the app asks Android to open a web page. The system chooses the best
     * activity that can handle `ACTION_VIEW` for the given URI.
     */
    fun implicitIntent() {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = "https://www.google.com".toUri()
        }
        startActivity(intent)
    }
}
