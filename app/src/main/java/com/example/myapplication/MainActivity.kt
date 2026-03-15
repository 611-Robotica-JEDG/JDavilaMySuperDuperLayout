package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    val elementos = listOf("Hamburguesa", "Pizza", "Tacos", "Sushi", "Ensalada")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White))
    {
        // Encabezado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Cyan)
                .padding(vertical = 25.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Encabezado",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black)
        }

        // cajitas
        Row(modifier = Modifier.fillMaxWidth()) {
            // Caja 1 (Amarilla)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color.Yellow)
                    .padding(vertical = 110.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Caja 1", fontSize = 20.sp, color = Color.Black)
                    Button(
                        onClick = { },
                        modifier = Modifier.padding(top = 12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                    ) {
                        Text("Acción")
                    }}
            }
            // Caja 2 (Verde)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color.Green)
                    .padding(vertical = 110.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Caja 2", fontSize = 20.sp, color = Color.Black)
                    Button(
                        onClick = { },
                        modifier = Modifier.padding(top = 12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                    ) {
                        Text("Acción")
                    } }
            }
        }

        // Lista Elementos titulo
        Text(
            text = "Lista de Elementos",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(16.dp),


            fontSize = 20.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black)


        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(285.dp)
                .background(Color.LightGray)
        ) {
            items(elementos) { menu ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                        .background(Color.Gray, RoundedCornerShape(20.dp))
                        .padding(16.dp)
                ) {
                    Text(
                        text = "≡  $menu",

                        fontSize = 18.sp,
                        color = Color.Black
                    )
                }
            }
        }

        // PIE DE PÁGINA
        Box(
            modifier = Modifier
                .fillMaxWidth()

                .background(Color.Magenta)
                .padding(vertical = 30.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Pie de página",
                fontSize = 24.sp,

                fontWeight = FontWeight.Bold,

                color = Color.Black
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting()
    }
}
