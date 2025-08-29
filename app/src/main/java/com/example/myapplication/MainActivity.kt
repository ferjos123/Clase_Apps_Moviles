package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.lazy.items


val transaccionesDemo = listOf(
    Transaccion("Papá rellena", "29/08/2025 10:30", -15.0, Tipo.GASTO),
    Transaccion("Devolución de deuda", "29/08/2025 15:45", 50.0, Tipo.INGRESO),
    Transaccion("Almuerzo", "28/08/2025 13:00", -20.0, Tipo.GASTO),
    Transaccion("Salario", "28/08/2025 08:00", 1200.0, Tipo.INGRESO)
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {


            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListaTransacciones(
                        transacciones = transaccionesDemo,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ListaTransacciones(
    transacciones: List<Transaccion>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(8.dp)
    ) {
        items(transacciones) { transaccion ->
            TransaccionCard(transaccion)
        }
    }
}


@Composable
fun TransaccionCard(transaccion: Transaccion) {
    val colorMonto = if (transaccion.tipo == Tipo.INGRESO) Color(0xFF2E7D32) else Color(0xFFC62828)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = transaccion.titulo, style = MaterialTheme.typography.titleMedium)
                Text(text = transaccion.fecha, style = MaterialTheme.typography.bodySmall)
            }
            Text(
                text = "${if (transaccion.monto > 0) "+" else ""}${transaccion.monto} S/.",
                color = colorMonto,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewLista() {
    ListaTransacciones(transaccionesDemo)
}
