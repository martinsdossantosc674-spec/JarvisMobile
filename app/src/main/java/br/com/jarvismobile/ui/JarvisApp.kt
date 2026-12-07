package br.com.jarvismobile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun JarvisApp() {
    var listening by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF07111F)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF102B48), Color(0xFF07111F), Color(0xFF030812))
                        )
                    )
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "J.A.R.V.I.S.",
                    color = Color(0xFF8BD8FF),
                    fontSize = 14.sp,
                    letterSpacing = 5.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "Seu assistente pessoal",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(36.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF10243A))
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("STATUS DO SISTEMA", color = Color(0xFF8BD8FF), fontSize = 11.sp)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            if (listening) "Escuta manual ativada" else "Aguardando comando",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Protótipo inicial • IA ainda não conectada",
                            color = Color(0xFF9DB2C8),
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(Modifier.height(28.dp))
                Button(
                    onClick = { listening = !listening },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Icon(Icons.Default.Mic, contentDescription = null)
                    Text(
                        if (listening) "  Parar escuta manual" else "  Iniciar escuta manual",
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { listening = false },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Icon(Icons.Default.PowerSettingsNew, contentDescription = null)
                    Text("  Desativar")
                }
                Spacer(Modifier.height(28.dp))
                Text(
                    "A ativação por palavra-chave será adicionada numa etapa própria, " +
                        "com indicador visível e controle para desligar.",
                    color = Color(0xFF9DB2C8),
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
