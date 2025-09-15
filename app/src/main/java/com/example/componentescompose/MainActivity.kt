package com.example.componentescompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ComponentsDemo()
            }
        }
    }
}

@Composable
fun ComponentsDemo() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // CONTENEDORES
        item { SectionTitle("CONTENEDORES") }
        item { LazyColumnDemo() }
        item { LazyRowDemo() }
        item { GridDemo() }
        item { SurfaceDemo() }
        item { CardDemo() }

        // CONTROLES
        item { SectionTitle("CONTROLES") }
        item { ButtonDemo() }
        item { CheckboxDemo() }
        item { RadioButtonDemo() }
        item { SliderDemo() }
        item { SwitchDemo() }
        item { TextFieldDemo() }
        item { IconDemo() }
        item { ProgressDemo() }
        item { DividerDemo() }
        item { AlertDialogDemo() }
        item { SnackbarDemo() }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun LazyColumnDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("LazyColumn", fontWeight = FontWeight.Bold)
            Text("Lista vertical con scroll")
            LazyColumn(modifier = Modifier.height(80.dp)) {
                items(5) { Text("Item $it", modifier = Modifier.padding(4.dp)) }
            }
        }
    }
}

@Composable
fun LazyRowDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("LazyRow", fontWeight = FontWeight.Bold)
            Text("Lista horizontal con scroll")
            LazyRow {
                items(5) {
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .background(MaterialTheme.colorScheme.primary)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$it", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun GridDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("LazyVerticalGrid", fontWeight = FontWeight.Bold)
            Text("Cuadrícula con columnas")
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(80.dp)
            ) {
                items(6) {
                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .background(MaterialTheme.colorScheme.secondary)
                            .aspectRatio(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$it", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun SurfaceDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Surface", fontWeight = FontWeight.Bold)
            Text("Superficie con elevación")
            Surface(
                modifier = Modifier.fillMaxWidth().height(40.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                shadowElevation = 4.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Surface con sombra")
                }
            }
        }
    }
}

@Composable
fun CardDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Card", fontWeight = FontWeight.Bold)
            Text("Tarjeta Material Design")
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text(
                    "Contenido de la Card",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

// === CONTROLES ===
@Composable
fun ButtonDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Buttons", fontWeight = FontWeight.Bold)
            Text("Botones y FloatingActionButton")
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = {}) { Text("Button") }
                OutlinedButton(onClick = {}) { Text("Outlined") }
                FloatingActionButton(onClick = {}) {
                    Icon(Icons.Default.Add, "Add")
                }
            }
        }
    }
}

@Composable
fun CheckboxDemo() {
    var checked by remember { mutableStateOf(false) }
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Checkbox", fontWeight = FontWeight.Bold)
                Text("Selección múltiple")
            }
            Checkbox(checked = checked, onCheckedChange = { checked = it })
        }
    }
}

@Composable
fun RadioButtonDemo() {
    var selected by remember { mutableStateOf("A") }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("RadioButton", fontWeight = FontWeight.Bold)
            Text("Selección única")
            Row {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selected == "A",
                        onClick = { selected = "A" }
                    )
                    Text("Opción A")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selected == "B",
                        onClick = { selected = "B" }
                    )
                    Text("Opción B")
                }
            }
        }
    }
}

@Composable
fun SliderDemo() {
    var value by remember { mutableStateOf(50f) }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Slider", fontWeight = FontWeight.Bold)
            Text("Valor: ${value.toInt()}")
            Slider(
                value = value,
                onValueChange = { value = it },
                valueRange = 0f..100f
            )
        }
    }
}

@Composable
fun SwitchDemo() {
    var checked by remember { mutableStateOf(false) }
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Switch", fontWeight = FontWeight.Bold)
                Text("Interruptor on/off")
            }
            Switch(checked = checked, onCheckedChange = { checked = it })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldDemo() {
    var text by remember { mutableStateOf("") }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("OutlinedTextField", fontWeight = FontWeight.Bold)
            Text("Campo de texto")
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Escribe aquí") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun IconDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Icons", fontWeight = FontWeight.Bold)
            Text("Iconos Material")
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Home, "Home")
                Icon(Icons.Default.Favorite, "Favorite", tint = Color.Red)
                Icon(Icons.Default.Settings, "Settings")
                Icon(Icons.Default.Search, "Search")
            }
        }
    }
}

@Composable
fun ProgressDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Progress", fontWeight = FontWeight.Bold)
            Text("Indicadores de progreso")
            LinearProgressIndicator(
                progress = 0.7f,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            CircularProgressIndicator(progress = 0.7f)
        }
    }
}

@Composable
fun DividerDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Divider", fontWeight = FontWeight.Bold)
            Text("Línea separadora")
            Text("Elemento superior")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Elemento inferior")
        }
    }
}

@Composable
fun AlertDialogDemo() {
    var showDialog by remember { mutableStateOf(false) }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("AlertDialog", fontWeight = FontWeight.Bold)
            Text("Diálogo de alerta")
            Button(onClick = { showDialog = true }) {
                Text("Mostrar Dialog")
            }
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Título") },
                    text = { Text("Mensaje del diálogo") },
                    confirmButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("OK")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun SnackbarDemo() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Snackbar", fontWeight = FontWeight.Bold)
            Text("Mensaje temporal")
            Snackbar {
                Text("Mensaje de ejemplo")
            }
        }
    }
}