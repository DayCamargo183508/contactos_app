package com.cursokotiln.contactos_app.viewmodel


import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cursokotiln.contactos_app.data.Contact
import com.cursokotiln.contactos_app.repository.ContactRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ContactViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ContactRepository(application)

    var contacts by mutableStateOf<List<Contact>>(emptyList())
        private set

    init {
        loadContacts()
    }

    fun loadContacts() {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getAllContacts()
            withContext(Dispatchers.Main) {
                contacts = result
            }
        }
    }

    suspend fun getContactById(id: Int): Contact? {
        return withContext(Dispatchers.IO) {
            repository.getContactById(id)
        }
    }

    fun saveContact(contact: Contact, onFinish: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            if (contact.id == 0) {
                repository.insertContact(contact)
            } else {
                repository.updateContact(contact)
            }

            val updatedList = repository.getAllContacts()

            withContext(Dispatchers.Main) {
                contacts = updatedList
                onFinish()
            }
        }
    }

    fun deleteContact(id: Int, onFinish: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteContact(id)
            val updatedList = repository.getAllContacts()

            withContext(Dispatchers.Main) {
                contacts = updatedList
                onFinish()
            }
        }
    }
}