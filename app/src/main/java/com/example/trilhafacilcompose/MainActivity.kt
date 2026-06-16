package com.example.trilhafacilcompose // O nome do seu pacote vai aqui
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
// Imports do Compose
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrilhaFacilApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrilhaFacilApp() {
    var nomeTrilha by remember { mutableStateOf("") }
    var tituloApp by remember { mutableStateOf("Bem-vindo ao Trilha Fácil") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0FDF4))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = android.R.drawable.ic_menu_compass),
            contentDescription = "Ícone de Bússola",
            tint = Color(0xFF166534),
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = tituloApp,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF166534)
        )
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = nomeTrilha,
            onValueChange = { novoTexto -> nomeTrilha = novoTexto },
            label = { Text("Nome da sua próxima trilha...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.9f)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                if (nomeTrilha.isBlank()) {
                    Toast.makeText(
                        context, "Por favor, digite uma trilha!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    tituloApp = "Próxima aventura: $nomeTrilha!"
                    Toast.makeText(
                        context, "Trilha '$nomeTrilha' planejada!",
                        Toast.LENGTH_LONG
                    ).show()
                    nomeTrilha = ""
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF166534))
        ) {
            Text("Planejar Trilha", color = Color.White)
        }
    }
}