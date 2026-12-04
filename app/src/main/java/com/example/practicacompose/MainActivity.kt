package com.example.practicacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Nombre que aparece en la pantalla de perfil
const val NOMBRE_ESTUDIANTE = "Emilio Espino"

// Ampliación opcional: tema propio con colores personalizados
private val TemaPractica = lightColorScheme(
    primary = Color(0xFF0D6EFD),
    secondary = Color(0xFF6F42C1),
    primaryContainer = Color(0xFFDCE8FF)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = TemaPractica) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppPractica()
                }
            }
        }
    }
}

// Ampliación opcional: Scaffold con TopAppBar y dos pestañas
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPractica() {
    var pestana by remember { mutableStateOf(0) }
    val titulos = listOf("Perfil", "Pasos 2-7", "Materias")
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Práctica Compose") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TabRow(selectedTabIndex = pestana) {
                titulos.forEachIndexed { i, t ->
                    Tab(selected = pestana == i, onClick = { pestana = i }, text = { Text(t) })
                }
            }
            when (pestana) {
                0 -> PantallaPerfil()
                1 -> PantallaPasos()
                else -> ListaMaterias()
            }
        }
    }
}

// ---------------- Paso 2 ----------------
@Composable
fun Saludo(nombre: String) {
    Text(text = "Hola, $nombre")
}

@Preview(showBackground = true)
@Composable
fun SaludoPreview() {
    MaterialTheme {
        Saludo("Android")
    }
}

// ---------------- Paso 3 ----------------
// Actividad: se cambió el tamaño, el color y se agregó fontStyle = FontStyle.Italic
@Composable
fun TextoEstilizado() {
    Text(
        text = "Mi primera app con Compose",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        color = Color(0xFF6F42C1)
    )
}

// ---------------- Paso 4 ----------------
@Composable
fun Distribucion(espaciado: Arrangement.Vertical = Arrangement.spacedBy(8.dp)) {
    Column(
        modifier = Modifier.fillMaxWidth().height(220.dp).padding(16.dp)
            .background(Color(0xFFF1F3F5)),
        verticalArrangement = espaciado,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1")
        Text("Elemento 2")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("A")
            Text("B")
            Text("C")
        }
        Box(contentAlignment = Alignment.Center) {
            Text("Fondo", fontSize = 40.sp, color = Color.LightGray)
            Text("Frente")
        }
    }
}

// ---------------- Paso 5 ----------------
@Composable
fun ConModifier() {
    Text(
        text = "Texto con fondo",
        modifier = Modifier
            .padding(16.dp)
            .background(Color.LightGray)
            .padding(12.dp)
    )
}

// Actividad: orden invertido (background primero, luego los dos padding)
@Composable
fun ConModifierInvertido() {
    Text(
        text = "Texto con fondo (orden invertido)",
        modifier = Modifier
            .background(Color.LightGray)
            .padding(12.dp)
            .padding(16.dp)
    )
}

// ---------------- Paso 6 ----------------
// Actividad: segundo botón que reinicia el contador a 0
@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Has pulsado $cuenta veces", fontSize = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { cuenta++ }) {
                Text("Pulsar")
            }
            OutlinedButton(onClick = { cuenta = 0 }) {
                Text("Reiniciar")
            }
        }
    }
}

// ---------------- Paso 7 ----------------
// Actividad: el saludo solo se muestra si el campo no está vacío
@Composable
fun FormularioNombre(etiqueta: String = "Escribe tu nombre", prefijo: String = "Hola, ") {
    var nombre by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text(etiqueta) },
            modifier = Modifier.fillMaxWidth()
        )
        if (nombre.isNotBlank()) {
            Text("$prefijo$nombre", modifier = Modifier.padding(top = 8.dp))
        }
    }
}

// ---------------- Paso 8 ----------------
@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.perfil),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
    )
}

// ---------------- Paso 9 ----------------
@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(descripcion)
        }
    }
}

// ---------------- Paso 10 ----------------
// Actividad: se agregaron cinco materias más (10 en total) para que la lista se desplace
val materias = listOf(
    "Programación", "Bases de datos", "Redes", "Matemáticas", "Inglés",
    "Desarrollo móvil", "Sistemas operativos", "Estructura de datos",
    "Ingeniería de software", "Inteligencia artificial"
)

@Composable
fun ListaMaterias(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(materias) { materia ->
            TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
        }
    }
}

// ---------------- Pantalla con los pasos 2 a 7 ----------------
@Composable
fun PantallaPasos() {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Paso 2 · Saludo", fontWeight = FontWeight.Bold)
        Saludo("Android")
        HorizontalDivider()
        Text("Paso 3 · Text con estilo", fontWeight = FontWeight.Bold)
        TextoEstilizado()
        HorizontalDivider()
        Text("Paso 4 · spacedBy(8.dp)", fontWeight = FontWeight.Bold)
        Distribucion()
        Text("Paso 4 · SpaceEvenly", fontWeight = FontWeight.Bold)
        Distribucion(Arrangement.SpaceEvenly)
        HorizontalDivider()
        Text("Paso 5 · Orden de Modifier", fontWeight = FontWeight.Bold)
        ConModifier()
        ConModifierInvertido()
        HorizontalDivider()
        Text("Paso 6 · Contador", fontWeight = FontWeight.Bold)
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Contador() }
        HorizontalDivider()
        Text("Paso 7 · TextField", fontWeight = FontWeight.Bold)
        FormularioNombre()
        Spacer(Modifier.height(24.dp))
    }
}

// ---------------- Reto final: pantalla de perfil ----------------
@Composable
fun BotonMeGusta() {
    var meGusta by remember { mutableStateOf(0) }
    Button(onClick = { meGusta++ }) {
        Text("👍 Me gusta ($meGusta)")
    }
}

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FotoPerfil()
        Text(
            NOMBRE_ESTUDIANTE,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 8.dp)
        )
        FormularioNombre(etiqueta = "Escribe un comentario o estado", prefijo = "Estado: ")
        BotonMeGusta()
        Text(
            "Mis materias",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        )
        // weight(1f) le da a la LazyColumn una altura finita (evita el error de altura infinita)
        ListaMaterias(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaPerfilPreview() {
    MaterialTheme(colorScheme = TemaPractica) {
        PantallaPerfil()
    }
}

@Preview(showBackground = true)
@Composable
fun PasosPreview() {
    MaterialTheme(colorScheme = TemaPractica) {
        PantallaPasos()
    }
}
