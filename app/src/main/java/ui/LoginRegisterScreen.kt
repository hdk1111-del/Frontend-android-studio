package com.example.denmexfrontandroid.ui
// Importaciones necesarias para Jetpack
//y algunos estilos
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginRegisterScreen() {
    var regUser by remember { mutableStateOf("") }
    var regPass by remember { mutableStateOf("") }
    var loginUser by remember { mutableStateOf("") }
    var loginPass by remember { mutableStateOf("") }
    // Columna que organiza todos los elementos uno deba*j0 del otr
    Column(
        modifier = Modifier
            .fillMaxSize()//ocupa toda la pantalla
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,//contenido central vertical
        horizontalAlignment = Alignment.CenterHorizontally//contenido central horizontal
    ) {
        // Título como el frontend pasado
        Text(
            text = "Bienvenido a Denmex",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Registro",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        // Registro
        OutlinedTextField(
            value = regUser,
            onValueChange = { regUser = it }, // guarda lo que escribe el usuario
            placeholder = { Text("Usuario") },
            modifier = Modifier.fillMaxWidth()
        )
        // Campo de texto para contraseña, el del registro
        OutlinedTextField(
            value = regPass,
            onValueChange = { regPass = it },
            placeholder = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            //para ocultar los caracteres
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { /* Aquí luego conectaríamos con el backend */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
            shape = RoundedCornerShape(6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Registrarse", color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Login
        Text(
            text = "Login",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        OutlinedTextField(
            value = loginUser,
            onValueChange = { loginUser = it },
            placeholder = { Text("Usuario") }, //misma logica de mi registro
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = loginPass,
            onValueChange = { loginPass = it },
            placeholder = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        //boton del login
        Button(
            onClick = { /* Aquí luego conectaríamos con el backend */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
            shape = RoundedCornerShape(6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Iniciar Sesión", color = Color.White)
        }
    }
}
