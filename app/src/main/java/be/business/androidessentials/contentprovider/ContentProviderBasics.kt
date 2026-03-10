package be.business.androidessentials.contentprovider

import android.content.ContentResolver
import android.provider.ContactsContract

/*
* Content Providers
*
* A content provider is an Android component that exposes structured data through URIs.
* It is often used when data must be shared:
* - between apps
* - between processes
* - with Android system components
*
* Real examples in Android:
* - Contacts
* - MediaStore
* - Documents
*
* Important terms:
* 1. Authority
*    - Unique name of the provider.
*    - Example: `contacts`, `media`, or your own app authority.
*
* 2. URI
*    - Tells Android which provider and which collection/item is requested.
*    - Example: `content://com.example.provider/users`
*
* 3. ContentResolver
*    - The API used by clients to talk to a provider.
*
* Common operations:
* - query()
* - insert()
* - update()
* - delete()
*
* Beginner explanation:
* - A content provider is like a front desk for data.
* - The app asking for data does not directly touch the database or internal file.
* - It asks the front desk through a URI and the provider decides what is allowed.
* */
object ContentProviderBasics {

    /*
    * Example of reading contacts through ContentResolver.
    *
    * Note:
    * - This is only an example helper.
    * - Real usage also requires runtime permission handling for contacts.
    * */
    fun contactNameProjection(): Array<String> {
        return arrayOf(ContactsContract.Contacts.DISPLAY_NAME_PRIMARY)
    }

    fun contactContentUri() = ContactsContract.Contacts.CONTENT_URI
}

/*
* Example query shape:
*
* val cursor = contentResolver.query(
*     ContactsContract.Contacts.CONTENT_URI,
*     arrayOf(ContactsContract.Contacts.DISPLAY_NAME_PRIMARY),
*     null,
*     null,
*     null
* )
*
* if (cursor != null) {
*     while (cursor.moveToNext()) {
*         val name = cursor.getString(0)
*         Log.d("Provider", "Contact: $name")
*     }
*     cursor.close()
* }
* */
fun providerQueryTemplate(resolver: ContentResolver) =
    resolver.query(
        ContentProviderBasics.contactContentUri(),
        ContentProviderBasics.contactNameProjection(),
        null,
        null,
        null
    )
