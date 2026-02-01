package org.example.project
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun App() {
    // ESTADOS PARA LOS DATOS
    var nombre by remember { mutableStateOf("") }
    var matricula by remember { mutableStateOf("") }
    var asignatura by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }

    // ESTADO PARA EL MENSAJE FINAL
    var mensajeFinal by remember { mutableStateOf("") }

    // LÓGICA DE VALIDACIÓN INDIVIDUAL (Esto responde a la importancia de evidenciar el tipo de dato)
    val nombreError = nombre.isNotEmpty() && nombre.any { it.isDigit() } // Error si tiene números
    val matriculaError = matricula.isNotEmpty() && matricula.toLongOrNull() == null // Error si no es número
    val horaError = hora.isNotEmpty() && !hora.matches(Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")) // Valida formato HH:MM
    val fechaError = fecha.isNotEmpty() && !fecha.matches(Regex("^\\d{2}/\\d{2}/\\d{4}$")) // Valida DD/MM/AAAA

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Esto hara que baje el texto y no lo tape la camara
        Spacer(modifier = Modifier.height(60.dp))
        Text(
            text = "Validación de Datos Académicos",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                // --- CAMPO NOMBRE ---
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre (Solo letras)") },
                    isError = nombreError,
                    supportingText = { if (nombreError) Text("No debe incluir números") },
                    modifier = Modifier.fillMaxWidth()
                )

                // --- CAMPO MATRÍCULA ---
                OutlinedTextField(
                    value = matricula,
                    onValueChange = { matricula = it },
                    label = { Text("Matrícula (Solo números)") },
                    isError = matriculaError,
                    supportingText = { if (matriculaError) Text("Debe ser un dato numérico") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                // --- CAMPO ASIGNATURA ---
                OutlinedTextField(
                    value = asignatura,
                    onValueChange = { asignatura = it },
                    label = { Text("Asignatura") },
                    modifier = Modifier.fillMaxWidth()
                )

                // --- CAMPO HORA ---
                OutlinedTextField(
                    value = hora,
                    onValueChange = { hora = it },
                    label = { Text("Hora (Formato 24hrs HH:MM)") },
                    placeholder = { Text("Ej: 14:30") },
                    isError = horaError,
                    supportingText = { if (horaError) Text("Formato de hora inválido") },
                    modifier = Modifier.fillMaxWidth()
                )

                // --- CAMPO FECHA ---
                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha de entrega (DD/MM/AAAA)") },
                    placeholder = { Text("Ej: 15/12/2023") },
                    isError = fechaError,
                    supportingText = { if (fechaError) Text("Use el formato DD/MM/AAAA") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                // BOTÓN DE VALIDACIÓN
                Button(
                    onClick = {
                        val todoCorrecto = nombre.isNotBlank() && matricula.isNotBlank() &&
                                asignatura.isNotBlank() && hora.isNotBlank() &&
                                fecha.isNotBlank() && !nombreError &&
                                !matriculaError && !horaError && !fechaError

                        if (todoCorrecto) {
                            mensajeFinal = "✅ Información validada lista para enviar"
                        } else {
                            mensajeFinal = "⚠️ Por favor, revisa que los campos sean correctos y estén llenos"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Verificar Información")
                }
            }
        }

        // FEEDBACK FINAL
        if (mensajeFinal.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = mensajeFinal,
                color = if (mensajeFinal.startsWith("✅")) Color(0xFF1B5E20) else Color.Red,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}