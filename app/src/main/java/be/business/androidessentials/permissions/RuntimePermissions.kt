package be.business.androidessentials.permissions

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

/*
* Runtime Permissions
*
* Android divides permissions into normal and dangerous permissions.
* Dangerous permissions must be requested at runtime.
*
* Examples:
* - camera
* - contacts
* - notifications on modern Android
* - fine location
*
* Basic flow:
* 1. Check whether the permission is already granted.
* 2. If not granted, request it from the user.
* 3. Handle allow and deny result.
* 4. If denied, explain gracefully and keep the app usable where possible.
*
* Beginner explanation:
* - The app cannot just assume it has access to private user data.
* - It must ask at runtime and react properly if the user says no.
* */
object RuntimePermissions {
    val notificationPermission = Manifest.permission.POST_NOTIFICATIONS
    val contactsPermission = Manifest.permission.READ_CONTACTS
    val cameraPermission = Manifest.permission.CAMERA

    fun isGranted(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }
}

/*
* Example usage:
*
* if (RuntimePermissions.isGranted(context, RuntimePermissions.cameraPermission)) {
*     openCamera()
* } else {
*     launcher.launch(RuntimePermissions.cameraPermission)
* }
*
* Important:
* - Do not request permissions too early without user context.
* - Ask when the user triggers a feature that clearly needs that permission.
* */
