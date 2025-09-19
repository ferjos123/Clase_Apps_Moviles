package com.example.semana5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.semana5.ViewModel.FutbolistaViewModel
import com.example.semana5.ui.theme.Semana5Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Semana5Theme {
                App()
            }
        }
    }
}

@Composable
fun App(vm: FutbolistaViewModel = viewModel()) {
    var currentScreen by remember { mutableStateOf("lista") }

    when (currentScreen) {
        "lista" -> ListaFutbolistasScreen(
            onNavigateToRegistro = { currentScreen = "registro" },
            vm = vm
        )
        "registro" -> RegistroFutbolistaScreen(
            onBackToLista = { currentScreen = "lista" },
            vm = vm
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaFutbolistasScreen(onNavigateToRegistro: () -> Unit, vm: FutbolistaViewModel) {
    // usamos initial para evitar problemas de inicialización
    val futbolistas by vm.futbolistas.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToRegistro) {
                Text("+")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Lista de Futbolistas", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn {
                items(futbolistas) { f ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Nombre: ${f.nombre}")
                            Text("Edad: ${f.edad}")
                            Text("Equipo: ${f.equipo}")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroFutbolistaScreen(onBackToLista: () -> Unit, vm: FutbolistaViewModel) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var equipo by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Registrar Futbolista", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(value = edad, onValueChange = { edad = it }, label = { Text("Edad") })
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(value = equipo, onValueChange = { equipo = it }, label = { Text("Equipo") })
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val edadInt = edad.toIntOrNull() ?: 0
                    if (nombre.isNotBlank() && edadInt > 0 && equipo.isNotBlank()) {
                        vm.agregarFutbolista(nombre, edadInt, equipo) {
                            // opcional: limpiar campos
                            nombre = ""
                            edad = ""
                            equipo = ""
                            onBackToLista()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}
