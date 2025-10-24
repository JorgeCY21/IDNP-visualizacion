package com.example.idnp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Curso(
    val id: Int,
    val codigo: String,
    val nombre: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CursoApp()
        }
    }
}

@Composable
fun CursoApp() {
    val context = LocalContext.current

    var idText by remember { mutableStateOf(TextFieldValue("")) }
    var nuevoNombre by remember { mutableStateOf(TextFieldValue("")) }
    var mostrarLista by remember { mutableStateOf(true) }

    val cursos = remember {
        mutableStateListOf(
            Curso(1, "SIS101", "Fundamentos de Programación"),
            Curso(2, "SIS202", "Estructura de Datos y Algoritmos"),
            Curso(3, "SIS303", "Ingeniería de Software"),
            Curso(4, "SIS404", "Arquitectura de Computadoras")
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFFF5F7FB)),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF5F7FB)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Campo ID
            OutlinedTextField(
                value = idText,
                onValueChange = { idText = it },
                label = { Text("Id del curso") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )

            // Campo nuevo nombre
            OutlinedTextField(
                value = nuevoNombre,
                onValueChange = { nuevoNombre = it },
                label = { Text("Nuevo nombre del curso") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )

            // Botón Modificar
            Button(
                onClick = {
                    val id = idText.text.toIntOrNull()
                    if (id == null) {
                        Toast.makeText(context, "ID inválido", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    val index = cursos.indexOfFirst { it.id == id }
                    if (index != -1) {
                        val nuevoCurso = cursos[index].copy(nombre = nuevoNombre.text)
                        cursos[index] = nuevoCurso
                        Toast.makeText(context, "Curso modificado", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "No existe curso con ese ID", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .padding(top = 8.dp)
                    .align(Alignment.Start),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5))
            ) {
                Text("Modificar", color = Color.White)
            }

            // Botón Ver / Ocultar lista
            Button(
                onClick = { mostrarLista = !mostrarLista },
                modifier = Modifier
                    .padding(top = 8.dp)
                    .align(Alignment.Start),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5))
            ) {
                Text(if (mostrarLista) "Ocultar Lista" else "Ver Lista", color = Color.White)
            }

            // Lista de cursos
            if (mostrarLista) {
                Spacer(modifier = Modifier.height(12.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {
                    items(cursos) { curso ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                                .background(Color.Red)
                                .padding(8.dp)
                        ) {
                            Text(
                                text = "Item -> ${curso.id} | ${curso.codigo} | ${curso.nombre}",
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
