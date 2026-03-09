package com.cursokotiln.contactos_app.repository

import android.content.Context
import com.cursokotiln.contactos_app.data.Contact
import com.cursokotiln.contactos_app.data.ContactDbHelper

class ContactRepository(context: Context) {

    private val dbHelper = ContactDbHelper(context)

    fun getAllContacts(): List<Contact> = dbHelper.getAllContacts()

    fun getContactById(id: Int): Contact? = dbHelper.getContactById(id)

    fun insertContact(contact: Contact): Long = dbHelper.insertContact(contact)

    fun updateContact(contact: Contact): Int = dbHelper.updateContact(contact)

    fun deleteContact(id: Int): Int = dbHelper.deleteContact(id)
}