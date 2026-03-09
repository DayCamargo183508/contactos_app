package com.cursokotiln.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.cursokotiln.contactos_app.navigation.AppNavigation
import com.cursokotiln.contactos_app.ui.theme.Contactos_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Contactos_appTheme {
                AppNavigation()
            }
        }
    }
}