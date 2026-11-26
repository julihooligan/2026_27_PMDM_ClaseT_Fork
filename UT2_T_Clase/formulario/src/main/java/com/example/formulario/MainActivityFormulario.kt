package com.example.formulario


import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.registerForAllProfilingResults
import com.example.formulario.ui.theme.ProyectoClaseTTheme
import org.intellij.lang.annotations.Pattern
import org.w3c.dom.Text

class MainActivityFormulario : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaRegistro()
        }
    }
} // Fin de la clase MainActivityFormulario

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PantallaRegistroPreview(){
    PantallaRegistro()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioRegistro(modifier : Modifier = Modifier) {

    var mensaje by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var acepta by remember { mutableStateOf(false) }
    val opciones = listOf("Presencial", "Online", "Mixta")
    var modalidad by remember { mutableStateOf(opciones[0]) }

    var nombreError = nombre.isBlank()
    var intentoEnvio by remember { mutableStateOf(false) }
    var emailError = !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    var errorPassword = password.length < 6
    var edadError = edad.toIntOrNull() == null || edad.toInt() <16 || edad.toInt() >99
    // Para enviar correctamente nombre, email y contraseña deben ser validos y hay que aceptar los terminos.
    var formularioValido = !nombreError && !edadError && !emailError && !errorPassword && acepta
    // Para comprobar que se cumplen todos los campos cuando el usuario se registre.
    var registroCorrecto by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize()

    ) {
        Image(
            painter = painterResource(R.drawable.imagenpepe),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.25f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Registro", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre *") },
                isError = intentoEnvio && nombreError,
                supportingText = {
                    if (nombreError && intentoEnvio) Text("Nombre obligatorio")
                    else Text("* Obligatorio")
                },
                placeholder = { Text("Introduce tu nombre...") },
                // Impedimos los saltos de linea
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                // Valor actual del campo
                value = apellidos,
                // Actualizamos el estado cuando cambia el texto (evento)
                onValueChange = { apellidos = it },
                label = { Text("Apellidos") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                // Valor actual del campo
                value = edad,
                // Actualizamos el estado cuando cambia el texto (evento)
                onValueChange = { edad = it },
                label = { Text("Edad *") },
                placeholder = { Text("Introduce tu edad")},
                isError = intentoEnvio && edadError,
                supportingText = {
                    if (edadError && intentoEnvio) Text("La edad debe ser min. de 16 a un max. de 99 años.")
                    else Text("* Obligatorio")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                // Valor actual del campo
                value = telefono,
                // Actualizamos el estado cuando cambia el texto (evento)
                onValueChange = { telefono = it },
                label = { Text("Telefono") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )

            OutlinedTextField(
                // Valor actual del campo
                value = email,
                // Actualizamos el estado cuando cambia el texto (evento)
                onValueChange = { email = it },
                label = { Text("Correo electrónico *") },
                placeholder = { Text("Introduce tu nombre...") },
                isError = intentoEnvio && emailError,
                supportingText = {
                    if (emailError && intentoEnvio) Text("El email no es correcto o no existe.")
                    else Text("* Obligatorio")
                },
                // Impedimos los saltos de linea
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(     // Para poder cambiar el tipo de teclado
                    keyboardType = KeyboardType.Email, //Esto hace que tengamos teclado para emails //tenemos decimal y number que son iguales.
                    imeAction = ImeAction.Next
                )
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                isError = errorPassword && intentoEnvio,
                supportingText = {
                    if (errorPassword && intentoEnvio) Text("La contraseña debe contener mínimo 6 caracteres.")
                    else Text("* Obligatorio")
                },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                )
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = acepta,
                    onCheckedChange = { acepta = it })
                Text("Acepto los términos *.")
            }

            if (intentoEnvio && !acepta){
                Text("Debes aceptar los terminos y condiciones. ", color = MaterialTheme.colorScheme.error)
            }

            Text("Modalidad: ")
            for (opcion in opciones) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = opcion == modalidad,
                        onClick = { modalidad = opcion })
                    Text(opcion)
                }
            }

            Text("Modalidad elegida: $modalidad")

            var curso by remember { mutableStateOf("") }
            var expandido by remember { mutableStateOf(false) }

            val cursos = listOf("1º DAM", "2º DAM")

            ExposedDropdownMenuBox(
                expanded = expandido,
                onExpandedChange = { expandido = it }
            ) {
                OutlinedTextField(
                    value = curso,
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Curso") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                    },
                    modifier = Modifier
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false }
                ) {
                    for (opcion in cursos) {
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                curso = opcion
                                expandido = false
                            }
                        )
                    }
                }
            }

            // Al pulsar, se habilita la presentacion de errores y se evalua formularioValido.
            Button(onClick = {
                intentoEnvio = true
                registroCorrecto = formularioValido
            },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrarse")
            }
            if (registroCorrecto) Text("Registro correcto")

//            if (formularioValido && intentoEnvio) Text("Registro correcto.")
//            Button(onClick = { mensaje = "Julian" }, modifier = Modifier.fillMaxWidth()) {
//                Text("Reiniciar")
//            }


            Text(mensaje)
        }
    }
}

@Composable
private fun PantallaRegistro() {
    ProyectoClaseTTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            FormularioRegistro(modifier = Modifier.padding(innerPadding))
        }
    }
}