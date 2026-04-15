package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppPrincipal()
        }
    }
}

@Composable
fun AppPrincipal() {
    var pantalla by remember { mutableStateOf(1) }

    if (pantalla == 1) {
        Pantalla1 { pantalla = 2 }
    } else {
        Pantalla2 { pantalla = 1 }
    }
}

@Composable
fun Pantalla1(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF5AD7F9),
                        Color(0xFF2366D1),
                        Color(0xFF1647AF)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("El Salvador", color = Color.White, fontSize = 28.sp)
                Text("25°C", color = Color.White, fontSize = 64.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(40.dp))

                Icon(
                    Icons.Default.WbSunny,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.size(120.dp)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CardClima()
                Spacer(modifier = Modifier.height(40.dp))
                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.width(180.dp).height(50.dp)
                ) {
                    Text("ACTUALIZAR", color = Color(0xFF1647AF), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun CardClima() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Dato("HUM", "65%")
            Dato("VIENTO", "12 km/h")
            Dato("LLUVIA", "10%")
        }
    }
}

@Composable
fun Dato(titulo: String, valor: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(titulo, color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
        Text(valor, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
fun Pantalla2(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFB15BFF),
                        Color(0xFFE452F7),
                        Color(0xFF2362FF)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text("El Salvador", color = Color.White, fontSize = 24.sp)
            Text("25°C", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.Bold)
            Text("Soleado", color = Color.White.copy(alpha = 0.8f))

            Spacer(modifier = Modifier.height(24.dp))

            // PRONOSTICO POR HORAS
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("PRONÓSTICO POR HORAS", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Hora("Ahora", "25°", Icons.Default.WbSunny)
                    Hora("14:00", "26°", Icons.Default.WbSunny)
                    Hora("16:00", "24°", Icons.Default.Cloud)
                    Hora("18:00", "22°", Icons.Default.WbCloudy)
                    Hora("20:00", "20°", Icons.Default.NightsStay)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            CardDetalle()

            Spacer(modifier = Modifier.height(24.dp))

            // PRONOSTICO SEMANAL
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("PRONÓSTICO SEMANAL", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Dia("Lun", "28° / 22°", Icons.Default.WbSunny)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                        Dia("Mar", "27° / 21°", Icons.Default.Cloud)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                        Dia("Mié", "26° / 20°", Icons.Default.WaterDrop)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                        Dia("Jue", "25° / 19°", Icons.Default.Cloud)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                        Dia("Vie", "24° / 18°", Icons.Default.WaterDrop)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("VOLVER", color = Color(0xFF2362FF), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun Hora(hora: String, temp: String, icono: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(hora, color = Color.White, fontSize = 12.sp)
        Icon(icono, contentDescription = null, tint = Color.Yellow, modifier = Modifier.size(32.dp).padding(vertical = 4.dp))
        Text(temp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CardDetalle() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("DETALLES", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DetalleItem("Humedad", "65%", Alignment.Start)
                DetalleItem("Viento", "12 km/h", Alignment.End)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DetalleItem("Presión", "1012 hPa", Alignment.Start)
                DetalleItem("UV", "5", Alignment.End)
            }
        }
    }
}

@Composable
fun DetalleItem(label: String, value: String, horizontalAlignment: Alignment.Horizontal = Alignment.Start) {
    Column(horizontalAlignment = horizontalAlignment) {
        Text(label, color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun Dia(dia: String, temp: String, icono: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(dia, color = Color.White, modifier = Modifier.width(40.dp))
        Icon(icono, contentDescription = null, tint = Color.Yellow)
        Text(temp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}
