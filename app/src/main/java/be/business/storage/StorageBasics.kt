package be.business.storage

import android.os.Environment
import android.provider.MediaStore

/*
* Android Storage Basics
*
* Android storage has changed significantly over the years.
* Modern Android prefers safer and more scoped access instead of broad file access.
*
* Main options:
* 1. App-specific storage
*    - Files belong to your app.
*    - Other apps cannot freely read them.
*
* 2. MediaStore
*    - Best for shared media such as images, videos, and downloads.
*    - Common modern approach for public user-visible files.
*
* 3. SAF (Storage Access Framework)
*    - Lets the user choose documents or folders using a system picker.
*
* Beginner explanation:
* - Do not think of Android like a desktop file system.
* - Your app should usually use app-specific storage or MediaStore.
* */
object StorageBasics {
    val downloadsCollection = MediaStore.Downloads.EXTERNAL_CONTENT_URI
    val downloadsRelativePath = Environment.DIRECTORY_DOWNLOADS
}

/*
* Example MediaStore save shape:
*
* val values = ContentValues().apply {
*     put(MediaStore.MediaColumns.DISPLAY_NAME, "photo.png")
*     put(MediaStore.MediaColumns.MIME_TYPE, "image/png")
*     put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
* }
*
* val uri = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
*
* This is similar to how the DownloadService in this app writes files.
* */
