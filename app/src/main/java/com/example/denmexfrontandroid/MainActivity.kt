package com.example.denmexfrontandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.denmexfrontandroid.ui.theme.DenmexFrontAndroidTheme
import com.example.denmexfrontandroid.ui.LoginRegisterScreen
//esta clase Hereda de ComponentActivity, lo que
// permite ser una pantalla en Android
class MainActivity : ComponentActivity() {
    //el oncreate solo se va a ejecutar cuando la app inicie
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setconset, vamos a dibujar la interfaz usando jetpack compose
        setContent {
            DenmexFrontAndroidTheme {
                //surface el contenedor que ocupa la pantalla y
                // definimos el color
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF4F6F9) // Fondo gris claro como
                // en mi anterior
                // frontend web
                ) {
                    // Aquí llamamos a la pantalla principal de la app
                    LoginRegisterScreen()
                    // LoginRegisterScreen
                // q contiene el diseño de login y registro
                    //mas tarde se creará
                }
            }
        }
    }
}
