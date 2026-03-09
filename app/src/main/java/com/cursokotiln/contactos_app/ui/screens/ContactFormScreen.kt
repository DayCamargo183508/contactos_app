package com.cursokotiln.contactos_app.ui.screens

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.cursokotiln.contactos_app.R
import com.cursokotiln.contactos_app.data.Contact
import com.cursokotiln.contactos_app.viewmodel.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactFormScreen(
    contactId: Int?,
    viewModel: ContactViewModel,
    onBackClick: () -> Unit,
    onSaveFinish: () -> Unit
) {
    val isEdit = contactId != null

    val existingContactState = produceState<Contact?>(initialValue = null, key1 = contactId) {
        value = if (contactId != null) viewModel.getContactById(contactId) else null
    }

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }

    var nameErrorMessage by remember { mutableStateOf("") }
    var phoneErrorMessage by remember { mutableStateOf("") }
    var emailErrorMessage by remember { mutableStateOf("") }

    LaunchedEffect(existingContactState.value) {
        existingContactState.value?.let { contact ->
            name = contact.name
            phone = contact.phone
            email = contact.email
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (isEdit) "Editar Contacto" else "Nuevo Contacto",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF5A5FAE),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF4EEF3)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Image(
                painter = painterResource(id = R.drawable.contact_placeholder),
                contentDescription = "Foto",
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = name,
                onValueChange = {
                    if (it.length <= 50) {
                        name = it
                    }
                    nameError = false
                    nameErrorMessage = ""
                },
                label = { Text("Nombre") },
                leadingIcon = {
                    Icon(Icons.Default.Person, contentDescription = null)
                },
                isError = nameError,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                supportingText = {
                    Text(
                        text = if (nameError) nameErrorMessage else "${name.length}/50"
                    )
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = {
                    val filtered = it.filter { char -> char.isDigit() }.take(10)
                    phone = filtered
                    phoneError = false
                    phoneErrorMessage = ""
                },
                label = { Text("Teléfono") },
                leadingIcon = {
                    Icon(Icons.Default.Phone, contentDescription = null)
                },
                isError = phoneError,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                supportingText = {
                    Text(
                        text = if (phoneError) phoneErrorMessage else "${phone.length}/10"
                    )
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = false
                    emailErrorMessage = ""
                },
                label = { Text("Correo") },
                leadingIcon = {
                    Icon(Icons.Default.Email, contentDescription = null)
                },
                isError = emailError,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                supportingText = {
                    if (emailError) {
                        Text(text = emailErrorMessage)
                    }
                }
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    val cleanName = name.trim()
                    val cleanPhone = phone.trim()
                    val cleanEmail = email.trim()

                    nameError = false
                    phoneError = false
                    emailError = false

                    nameErrorMessage = ""
                    phoneErrorMessage = ""
                    emailErrorMessage = ""

                    if (cleanName.isEmpty()) {
                        nameError = true
                        nameErrorMessage = "El nombre es obligatorio"
                    } else if (cleanName.length > 50) {
                        nameError = true
                        nameErrorMessage = "El nombre no puede exceder 50 caracteres"
                    }

                    if (cleanPhone.isEmpty()) {
                        phoneError = true
                        phoneErrorMessage = "El teléfono es obligatorio"
                    } else if (!cleanPhone.all { it.isDigit() }) {
                        phoneError = true
                        phoneErrorMessage = "El teléfono solo debe contener números"
                    } else if (cleanPhone.length != 10) {
                        phoneError = true
                        phoneErrorMessage = "El teléfono debe tener exactamente 10 dígitos"
                    }

                    if (cleanEmail.isEmpty()) {
                        emailError = true
                        emailErrorMessage = "El correo es obligatorio"
                    } else if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
                        emailError = true
                        emailErrorMessage = "Ingresa un correo válido"
                    }

                    if (!nameError && !phoneError && !emailError) {
                        val contact = Contact(
                            id = contactId ?: 0,
                            name = cleanName,
                            phone = cleanPhone,
                            email = cleanEmail
                        )

                        viewModel.saveContact(contact) {
                            onSaveFinish()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5A5FAE)
                )
            ) {
                Text(
                    text = if (isEdit) "Actualizar" else "Guardar",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}