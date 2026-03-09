package com.cursokotiln.contactos_app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cursokotiln.contactos_app.R
import com.cursokotiln.contactos_app.data.Contact
import com.cursokotiln.contactos_app.viewmodel.ContactViewModel

@Composable
fun ContactDetailScreen(
    contactId: Int,
    viewModel: ContactViewModel,
    onBackClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteFinish: () -> Unit
) {
    val contactState = produceState<Contact?>(initialValue = null, key1 = contactId) {
        value = viewModel.getContactById(contactId)
    }

    val contact = contactState.value ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4EEF3))
    ) {
        Box {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF5A5FAE))
                    .padding(top = 20.dp, start = 16.dp, end = 16.dp, bottom = 36.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        CircleIconButton(
                            icon = Icons.Default.ArrowBack,
                            contentDescription = "Regresar",
                            onClick = onBackClick
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            CircleIconButton(
                                icon = Icons.Default.Edit,
                                contentDescription = "Editar",
                                onClick = { onEditClick(contact.id) }
                            )

                            CircleIconButton(
                                icon = Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                iconTint = Color(0xFF7A2D2D),
                                onClick = {
                                    viewModel.deleteContact(contact.id) {
                                        onDeleteFinish()
                                    }
                                }
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.contact_placeholder),
                            contentDescription = "Foto del contacto",
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = contact.name,
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                            
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = 47.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                ContactActionButton(
                    icon = Icons.Default.Phone,
                    label = "Llamar"
                )

                ContactActionButton(
                    icon = Icons.Default.Email,
                    label = "Correo"
                )
            }
        }

        Spacer(modifier = Modifier.height(56.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F3F7))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = null,
                        tint = Color(0xFF5A5FAE)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Correo Electrónico",
                            color = Color(0xFF666666),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = contact.email,
                            color = Color(0xFF2C2C2C)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color(0xFFD9D3DC)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = null,
                        tint = Color(0xFF5A5FAE)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Teléfono",
                            color = Color(0xFF666666),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = contact.phone,
                            color = Color(0xFF2C2C2C)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CircleIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    iconTint: Color = Color(0xFF5A5FAE)
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color(0xFFEAE7F6),
        shadowElevation = 6.dp,
        tonalElevation = 2.dp,
        modifier = Modifier.size(42.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint
            )
        }
    }
}

@Composable
fun ContactActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            onClick = { },
            shape = CircleShape,
            color = Color(0xFFEAE7F6),
            shadowElevation = 6.dp,
            tonalElevation = 2.dp,
            modifier = Modifier.size(54.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color(0xFF5A5FAE)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            color = Color(0xFFB4B0BB),
            style = MaterialTheme.typography.bodySmall
        )
    }
}