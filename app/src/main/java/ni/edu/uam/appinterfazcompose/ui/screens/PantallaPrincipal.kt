package ni.edu.uam.appinterfazcompose.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ni.edu.uam.appinterfazcompose.R

@Composable
fun PantallaPrincipal() {

    var nombre by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("Escribe tu nombre ") }
    var error by remember { mutableStateOf(false) }

    val esValido = nombre.length >= 3

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Bienvenido 💙",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )


        Spacer(modifier = Modifier.height(20.dp))

        // CARD MODERNA
        Card(
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // IMAGEN
                Image(
                    painter = painterResource(id = R.drawable.imagen),
                    contentDescription = "Imagen",
                    modifier = Modifier.size(140.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                // MENSAJE
                Text(
                    text = mensaje,
                    fontSize = 18.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(16.dp))

                // INPUT CON VALIDACIÓN
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        error = nombre.length < 3
                    },
                    label = { Text("Tu nombre") },
                    isError = error,
                    supportingText = {
                        if (error) {
                            Text("Mínimo 3 caracteres ⚠")
                        } else {
                            Text("${nombre.length}/20 caracteres")
                        }
                    },
                    trailingIcon = {
                        if (nombre.isNotEmpty()) {
                            IconButton(onClick = { nombre = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Limpiar")
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        keyboardType = KeyboardType.Text
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                // BOTÓN PRINCIPAL
                Button(
                    onClick = {
                        mensaje = "Hola, $nombre, ¡Bienvenido!"
                    },
                    enabled = esValido,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Saludar")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // BOTÓN LIMPIAR
                OutlinedButton(
                    onClick = {
                        nombre = ""
                        mensaje = "Escribe tu nombre "
                        error = false
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Limpiar")
                }
            }
        }
    }
}