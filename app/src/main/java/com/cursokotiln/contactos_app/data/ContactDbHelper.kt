package com.cursokotiln.contactos_app.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ContactDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "contacts_db"
        private const val DATABASE_VERSION = 1

        const val TABLE_CONTACTS = "contacts"
        const val COLUMN_ID = "id"
        const val COLUMN_NAME = "name"
        const val COLUMN_PHONE = "phone"
        const val COLUMN_EMAIL = "email"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_CONTACTS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NAME TEXT NOT NULL,
                $COLUMN_PHONE TEXT NOT NULL,
                $COLUMN_EMAIL TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createTable)

        db.execSQL("INSERT INTO $TABLE_CONTACTS ($COLUMN_NAME, $COLUMN_PHONE, $COLUMN_EMAIL) VALUES ('Gera Pro Clash Royale', '7711111111', 'geraldinpro@gmail.com')")
        db.execSQL("INSERT INTO $TABLE_CONTACTS ($COLUMN_NAME, $COLUMN_PHONE, $COLUMN_EMAIL) VALUES ('Edwina Maggio', '7712222222', 'jbari.anderson@example.org')")
        db.execSQL("INSERT INTO $TABLE_CONTACTS ($COLUMN_NAME, $COLUMN_PHONE, $COLUMN_EMAIL) VALUES ('Evelyn Cronin I', '7713333333', 'hauk.liza@example.org')")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CONTACTS")
        onCreate(db)
    }

    fun getAllContacts(): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_CONTACTS,
            null,
            null,
            null,
            null,
            null,
            "$COLUMN_NAME COLLATE NOCASE ASC"
        )

        with(cursor) {
            while (moveToNext()) {
                contacts.add(
                    Contact(
                        id = getInt(getColumnIndexOrThrow(COLUMN_ID)),
                        name = getString(getColumnIndexOrThrow(COLUMN_NAME)),
                        phone = getString(getColumnIndexOrThrow(COLUMN_PHONE)),
                        email = getString(getColumnIndexOrThrow(COLUMN_EMAIL))
                    )
                )
            }
        }

        cursor.close()
        db.close()
        return contacts
    }

    fun getContactById(id: Int): Contact? {
        val db = readableDatabase

        val cursor = db.query(
            TABLE_CONTACTS,
            null,
            "$COLUMN_ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )

        var contact: Contact? = null

        if (cursor.moveToFirst()) {
            contact = Contact(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                phone = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL))
            )
        }

        cursor.close()
        db.close()
        return contact
    }

    fun insertContact(contact: Contact): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAME, contact.name)
            put(COLUMN_PHONE, contact.phone)
            put(COLUMN_EMAIL, contact.email)
        }

        val result = db.insert(TABLE_CONTACTS, null, values)
        db.close()
        return result
    }

    fun updateContact(contact: Contact): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAME, contact.name)
            put(COLUMN_PHONE, contact.phone)
            put(COLUMN_EMAIL, contact.email)
        }

        val result = db.update(
            TABLE_CONTACTS,
            values,
            "$COLUMN_ID = ?",
            arrayOf(contact.id.toString())
        )
        db.close()
        return result
    }

    fun deleteContact(id: Int): Int {
        val db = writableDatabase
        val result = db.delete(
            TABLE_CONTACTS,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        db.close()
        return result
    }
}